package ru.ezhak.data_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReviewView {

    private Long reviewId;
    private Long movieId;
    private String movieTitle;
    private String genre;
    private Integer rating;
    private String comment;
}
