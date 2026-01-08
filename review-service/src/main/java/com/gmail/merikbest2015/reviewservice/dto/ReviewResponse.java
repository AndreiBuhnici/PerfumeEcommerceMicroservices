package com.gmail.merikbest2015.reviewservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReviewResponse {
    private Long id;
    private String author;
    private String message;
    private Integer rating;
    private LocalDate date;
    private Long perfumeId;
}
