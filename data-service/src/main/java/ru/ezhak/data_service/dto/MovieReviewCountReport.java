package ru.ezhak.data_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MovieReviewCountReport {

    private Long movieId;
    private String title;
    private Long reviewsCount;
}
