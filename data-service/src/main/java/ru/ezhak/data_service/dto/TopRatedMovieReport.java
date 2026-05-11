package ru.ezhak.data_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TopRatedMovieReport {

    private Long movieId;
    private String title;
    private Double averageRating;
    private Long reviewsCount;
}
