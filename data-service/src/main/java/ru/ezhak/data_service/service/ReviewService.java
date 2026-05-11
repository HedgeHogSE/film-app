package ru.ezhak.data_service.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ezhak.data_service.dto.MovieReviewCountReport;
import ru.ezhak.data_service.dto.MovieWithoutReviewReport;
import ru.ezhak.data_service.dto.ReviewEvent;
import ru.ezhak.data_service.dto.ReviewView;
import ru.ezhak.data_service.dto.TopRatedMovieReport;
import ru.ezhak.data_service.entity.Movie;
import ru.ezhak.data_service.entity.Review;
import ru.ezhak.data_service.repository.MovieRepository;
import ru.ezhak.data_service.repository.ReviewRepository;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final MovieRepository movieRepository;
    private final ReviewRepository reviewRepository;

    @Transactional
    public void saveFromEvent(ReviewEvent event) {
        Movie movie = movieRepository.findById(event.getMovieId())
                .orElseThrow(() -> new IllegalArgumentException("Movie not found: " + event.getMovieId()));

        Review review = Review.builder()
                .movie(movie)
                .rating(event.getRating())
                .comment(event.getComment())
                .build();

        reviewRepository.save(review);
    }

    @Transactional(readOnly = true)
    public List<ReviewView> searchByMovieTitle(String title) {
        return reviewRepository.searchByMovieTitle(title);
    }

    @Transactional(readOnly = true)
    public List<TopRatedMovieReport> topRatedMovies() {
        return reviewRepository.findTopRatedMovies(PageRequest.of(0, 10));
    }

    @Transactional(readOnly = true)
    public List<MovieReviewCountReport> reviewCountByMovie() {
        return reviewRepository.countReviewsByMovie();
    }

    @Transactional(readOnly = true)
    public List<MovieWithoutReviewReport> moviesWithoutReviews() {
        return reviewRepository.findMoviesWithoutReviews();
    }
}
