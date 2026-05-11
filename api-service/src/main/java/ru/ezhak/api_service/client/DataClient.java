package ru.ezhak.api_service.client;

import java.util.Arrays;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import ru.ezhak.api_service.circuitbreaker.CircuitBreaker;
import ru.ezhak.api_service.dto.MovieReviewCountReport;
import ru.ezhak.api_service.dto.MovieWithoutReviewReport;
import ru.ezhak.api_service.dto.ReviewView;
import ru.ezhak.api_service.dto.TopRatedMovieReport;

@Component
@RequiredArgsConstructor
public class DataClient {

    private final CircuitBreaker circuitBreaker = new CircuitBreaker(5, 5000, 1);

    private final RestTemplate restTemplate;

    @Value("${clients.data-service.url}")
    private String dataServiceUrl;

    public List<ReviewView> searchReviewsByMovieTitle(String title) {
        return circuitBreaker.execute(() -> {
            String url = UriComponentsBuilder.fromUriString(dataServiceUrl)
                    .path("/internal/search")
                    .queryParam("title", title)
                    .toUriString();
            ReviewView[] response = restTemplate.getForObject(url, ReviewView[].class);
            return response == null ? List.of() : Arrays.asList(response);
        });
    }

    public List<TopRatedMovieReport> getTopRatedMovies() {
        return circuitBreaker.execute(() -> {
            String url = dataServiceUrl + "/internal/reports/top-rated";
            ResponseEntity<List<TopRatedMovieReport>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, new ParameterizedTypeReference<>() {});
            return response.getBody();
        });
    }

    public List<MovieReviewCountReport> getReviewCountByMovie() {
        return circuitBreaker.execute(() -> {
            String url = dataServiceUrl + "/internal/reports/review-count";
            ResponseEntity<List<MovieReviewCountReport>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, new ParameterizedTypeReference<>() {});
            return response.getBody();
        });
    }

    public List<MovieWithoutReviewReport> getMoviesWithoutReviews() {
        return circuitBreaker.execute(() -> {
            String url = dataServiceUrl + "/internal/reports/no-reviews";
            ResponseEntity<List<MovieWithoutReviewReport>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, new ParameterizedTypeReference<>() {});
            return response.getBody();
        });
    }
}
