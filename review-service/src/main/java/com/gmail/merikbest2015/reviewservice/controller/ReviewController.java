package com.gmail.merikbest2015.reviewservice.controller;

import com.gmail.merikbest2015.reviewservice.dto.ReviewRequest;
import com.gmail.merikbest2015.reviewservice.dto.ReviewResponse;
import com.gmail.merikbest2015.reviewservice.mapper.ReviewMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

import static com.gmail.merikbest2015.reviewservice.constants.PathConstants.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(API_V1_REVIEW)
public class ReviewController {

    private final ReviewMapper reviewMapper;
    private final SimpMessagingTemplate messagingTemplate;

    @GetMapping(PERFUME_ID)
    public ResponseEntity<List<ReviewResponse>> getReviewsByPerfumeId(@PathVariable Long perfumeId) {
        return ResponseEntity.ok(reviewMapper.getReviewsByPerfumeId(perfumeId));
    }

    @PostMapping
    public ResponseEntity<ReviewResponse> addReviewToPerfume(@Valid @RequestBody ReviewRequest reviewRequest,
                                                             BindingResult bindingResult) {
        ReviewResponse review = reviewMapper.addReviewToPerfume(reviewRequest, reviewRequest.getPerfumeId(), bindingResult);
        messagingTemplate.convertAndSend("/topic/reviews/" + reviewRequest.getPerfumeId(), review);
        return ResponseEntity.ok(review);
    }

    // Internal endpoint for main backend to get average rating
    @GetMapping(INTERNAL + PERFUME_ID + "/rating")
    public ResponseEntity<Double> getAverageRating(@PathVariable Long perfumeId) {
        return ResponseEntity.ok(reviewMapper.calculateAverageRating(perfumeId));
    }

    // Internal endpoint for main backend to get review counts for multiple perfumes
    @PostMapping(INTERNAL + "/counts")
    public ResponseEntity<Map<Long, Long>> getReviewCounts(@RequestBody List<Long> perfumeIds) {
        return ResponseEntity.ok(reviewMapper.getReviewCountsByPerfumeIds(perfumeIds));
    }

    // Internal endpoint for main backend to get review count for a single perfume
    @GetMapping(INTERNAL + PERFUME_ID + "/count")
    public ResponseEntity<Long> getReviewCount(@PathVariable Long perfumeId) {
        return ResponseEntity.ok(reviewMapper.getReviewCountByPerfumeId(perfumeId));
    }
}
