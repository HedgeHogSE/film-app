package ru.ezhak.api_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewView {

    private Long reviewId;
    private Long movieId;
    private String movieTitle;
    private String genre;
    private Integer rating;
    private String comment;
}
