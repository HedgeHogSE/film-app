package ru.ezhak.api_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.ezhak.api_service.dto.ReviewCreateRequest;
import ru.ezhak.api_service.service.ReviewPublisher;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewPublisher reviewPublisher;

    @PostMapping
    public ResponseEntity<Void> createReview(@Valid @RequestBody ReviewCreateRequest request) {
        reviewPublisher.publish(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}
