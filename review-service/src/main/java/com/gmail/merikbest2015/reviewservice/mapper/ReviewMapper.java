package com.gmail.merikbest2015.reviewservice.mapper;

import com.gmail.merikbest2015.reviewservice.domain.Review;
import com.gmail.merikbest2015.reviewservice.dto.ReviewRequest;
import com.gmail.merikbest2015.reviewservice.dto.ReviewResponse;
import com.gmail.merikbest2015.reviewservice.exception.InputFieldException;
import com.gmail.merikbest2015.reviewservice.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class ReviewMapper {

    private final CommonMapper commonMapper;
    private final ReviewService reviewService;

    public List<ReviewResponse> getReviewsByPerfumeId(Long perfumeId) {
        return commonMapper.convertToResponseList(reviewService.getReviewsByPerfumeId(perfumeId), ReviewResponse.class);
    }

    public ReviewResponse addReviewToPerfume(ReviewRequest reviewRequest, Long perfumeId, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            throw new InputFieldException(bindingResult);
        }
        Review review = commonMapper.convertToEntity(reviewRequest, Review.class);
        return commonMapper.convertToResponse(reviewService.addReviewToPerfume(review, perfumeId), ReviewResponse.class);
    }

    public Double calculateAverageRating(Long perfumeId) {
        return reviewService.calculateAverageRating(perfumeId);
    }

    public Map<Long, Long> getReviewCountsByPerfumeIds(List<Long> perfumeIds) {
        return reviewService.getReviewCountsByPerfumeIds(perfumeIds);
    }

    public long getReviewCountByPerfumeId(Long perfumeId) {
        return reviewService.getReviewCountByPerfumeId(perfumeId);
    }
}
