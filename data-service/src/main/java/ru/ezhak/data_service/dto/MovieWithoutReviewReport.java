package ru.ezhak.data_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MovieWithoutReviewReport {

    private Long movieId;
    private String title;
    private String genre;
}
