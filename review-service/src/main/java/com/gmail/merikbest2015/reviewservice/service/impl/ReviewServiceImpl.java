package com.gmail.merikbest2015.reviewservice.service.impl;

import com.gmail.merikbest2015.reviewservice.domain.Review;
import com.gmail.merikbest2015.reviewservice.repository.ReviewRepository;
import com.gmail.merikbest2015.reviewservice.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    @Override
    public List<Review> getReviewsByPerfumeId(Long perfumeId) {
        return reviewRepository.findByPerfumeIdOrderByDateDesc(perfumeId);
    }

    @Override
    @Transactional
    public Review addReviewToPerfume(Review review, Long perfumeId) {
        review.setPerfumeId(perfumeId);
        return reviewRepository.save(review);
    }

    @Override
    public Double calculateAverageRating(Long perfumeId) {
        List<Review> reviews = reviewRepository.findByPerfumeIdOrderByDateDesc(perfumeId);
        if (reviews.isEmpty()) {
            return 0.0;
        }
        double totalRating = reviews.stream().mapToInt(Review::getRating).sum();
        return totalRating / reviews.size();
    }

    @Override
    public Map<Long, Long> getReviewCountsByPerfumeIds(List<Long> perfumeIds) {
        Map<Long, Long> result = new HashMap<>();
        if (perfumeIds == null || perfumeIds.isEmpty()) {
            return result;
        }
        List<Object[]> counts = reviewRepository.countByPerfumeIds(perfumeIds);
        for (Object[] row : counts) {
            Long perfumeId = (Long) row[0];
            Long count = (Long) row[1];
            result.put(perfumeId, count);
        }
        return result;
    }

    @Override
    public long getReviewCountByPerfumeId(Long perfumeId) {
        return reviewRepository.countByPerfumeId(perfumeId);
    }
}
