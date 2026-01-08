package com.gmail.merikbest2015.reviewservice.service;

import com.gmail.merikbest2015.reviewservice.domain.Review;

import java.util.List;
import java.util.Map;

public interface ReviewService {
    List<Review> getReviewsByPerfumeId(Long perfumeId);
    Review addReviewToPerfume(Review review, Long perfumeId);
    Double calculateAverageRating(Long perfumeId);
    Map<Long, Long> getReviewCountsByPerfumeIds(List<Long> perfumeIds);
    long getReviewCountByPerfumeId(Long perfumeId);
}
