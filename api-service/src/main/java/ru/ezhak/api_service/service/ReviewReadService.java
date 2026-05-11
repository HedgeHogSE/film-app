package ru.ezhak.api_service.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.ezhak.api_service.client.DataClient;
import ru.ezhak.api_service.dto.MovieReviewCountReport;
import ru.ezhak.api_service.dto.MovieWithoutReviewReport;
import ru.ezhak.api_service.dto.ReviewView;
import ru.ezhak.api_service.dto.TopRatedMovieReport;

@Service
@RequiredArgsConstructor
public class ReviewReadService {

    private final DataClient dataClient;

    public List<ReviewView> searchReviewsByMovieTitle(String title) {
        return dataClient.searchReviewsByMovieTitle(title);
    }

    public List<TopRatedMovieReport> getTopRatedMovies() {
        return dataClient.getTopRatedMovies();
    }

    public List<MovieReviewCountReport> getReviewCountByMovie() {
        return dataClient.getReviewCountByMovie();
    }

    public List<MovieWithoutReviewReport> getMoviesWithoutReviews() {
        return dataClient.getMoviesWithoutReviews();
    }
}
