package ru.ezhak.api_service.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.ezhak.api_service.dto.ReviewView;
import ru.ezhak.api_service.service.ReviewReadService;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class GatewayController {

    private final ReviewReadService reviewReadService;

    @GetMapping("/search")
    public List<ReviewView> search(@RequestParam("title") String title) {
        return reviewReadService.searchReviewsByMovieTitle(title);
    }

    @GetMapping("/reports/{type}")
    public Object report(@PathVariable("type") String type) {
        return switch (type.toLowerCase()) {
            case "top-rated" -> reviewReadService.getTopRatedMovies();
            case "review-count" -> reviewReadService.getReviewCountByMovie();
            case "no-reviews" -> reviewReadService.getMoviesWithoutReviews();
            default -> throw new IllegalArgumentException("Unknown report type: " + type);
        };
    }
}
