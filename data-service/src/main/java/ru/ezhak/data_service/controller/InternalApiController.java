package ru.ezhak.data_service.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.ezhak.data_service.service.ReviewService;

@RestController
@RequestMapping("/internal")
@RequiredArgsConstructor
public class InternalApiController {

    private final ReviewService reviewService;

    @GetMapping("/search")
    public Object search(@RequestParam("title") String title) {
        return reviewService.searchByMovieTitle(title);
    }

    @GetMapping("/reports/{type}")
    public Object report(@PathVariable("type") String type) {
        return switch (type.toLowerCase()) {
            case "top-rated" -> reviewService.topRatedMovies();
            case "review-count" -> reviewService.reviewCountByMovie();
            case "no-reviews" -> reviewService.moviesWithoutReviews();
            default -> throw new IllegalArgumentException("Unknown report type: " + type);
        };
    }
}
