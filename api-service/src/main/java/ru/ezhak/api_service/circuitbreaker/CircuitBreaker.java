package ru.ezhak.api_service.circuitbreaker;

import java.util.function.Supplier;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CircuitBreaker {

    public enum State {
        CLOSED,
        OPEN,
        HALF_OPEN
    }

    private final int failureThreshold;
    private final long timeoutMs;
    private final int successThreshold;

    private final Object lock = new Object();

    private State state = State.CLOSED;
    private int consecutiveFailures;
    private int consecutiveSuccessesInHalfOpen;
    private long openedAt;

    public CircuitBreaker(int failureThreshold, long timeoutMs, int successThreshold) {
        this.failureThreshold = failureThreshold;
        this.timeoutMs = timeoutMs;
        this.successThreshold = successThreshold;
    }

    public <T> T execute(Supplier<T> supplier) {
        synchronized (lock) {
            if (state == State.OPEN) {
                long elapsed = System.currentTimeMillis() - openedAt;
                if (elapsed >= timeoutMs) {
                    transition(State.HALF_OPEN);
                    consecutiveSuccessesInHalfOpen = 0;
                } else {
                    throw new CircuitBreakerOpenException(
                            "Circuit breaker is OPEN. Retry after " + (timeoutMs - elapsed) + " ms");
                }
            }

            T result;
            try {
                result = supplier.get();
            } catch (RuntimeException first) {
                try {
                    result = supplier.get();
                } catch (RuntimeException second) {
                    onFailureAfterRetries();
                    throw second;
                }
            }

            onSuccessAfterCall();
            return result;
        }
    }

    private void onFailureAfterRetries() {
        if (state == State.HALF_OPEN) {
            transition(State.OPEN);
            openedAt = System.currentTimeMillis();
            return;
        }

        consecutiveFailures++;
        if (consecutiveFailures >= failureThreshold) {
            transition(State.OPEN);
            openedAt = System.currentTimeMillis();
        }
    }

    private void onSuccessAfterCall() {
        if (state == State.HALF_OPEN) {
            consecutiveSuccessesInHalfOpen++;
            if (consecutiveSuccessesInHalfOpen >= successThreshold) {
                transition(State.CLOSED);
                consecutiveFailures = 0;
                consecutiveSuccessesInHalfOpen = 0;
            }
            return;
        }

        if (state == State.CLOSED) {
            consecutiveFailures = 0;
        }
    }

    private void transition(State newState) {
        State previous = this.state;
        if (previous != newState) {
            this.state = newState;
            log.info("CircuitBreaker state transition: {} -> {}", previous, newState);
        }
    }
}
