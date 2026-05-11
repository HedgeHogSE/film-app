package ru.ezhak.api_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.ezhak.api_service.dto.ReviewCreateRequest;

@Service
@RequiredArgsConstructor
public class ReviewPublisher {

    private final KafkaTemplate<String, ReviewCreateRequest> kafkaTemplate;

    public void publish(ReviewCreateRequest reviewCreateRequest) {
        kafkaTemplate.send("movie-reviews", String.valueOf(reviewCreateRequest.getMovieId()), reviewCreateRequest);
    }
}
