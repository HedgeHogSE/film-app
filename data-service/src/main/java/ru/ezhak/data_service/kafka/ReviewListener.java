package ru.ezhak.data_service.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import ru.ezhak.data_service.dto.ReviewEvent;
import ru.ezhak.data_service.service.ReviewService;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReviewListener {

    private final ReviewService reviewService;

    @KafkaListener(topics = "movie-reviews", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(ReviewEvent event) {
        try {
            reviewService.saveFromEvent(event);
        } catch (Exception ex) {
            log.error("Unable to save review event: {}", event, ex);
        }
    }


}
