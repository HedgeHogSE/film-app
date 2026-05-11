package ru.ezhak.api_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TopRatedMovieReport {

    private Long movieId;
    private String title;
    private Double averageRating;
    private Long reviewsCount;
}
