package com.example.reviewservice.controller;

import com.example.reviewservice.domain.Review;
import com.example.reviewservice.dto.ReviewRequestDto;
import com.example.reviewservice.dto.ReviewResponseDto;
import com.example.reviewservice.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reviews")
public class ReviewController {
    private final ReviewService reviewService;

    // 리뷰 목록 조회
    @GetMapping
    public ResponseEntity<List<ReviewResponseDto>> getReviews() {
        List<ReviewResponseDto> review = reviewService.getReviews();
        return ResponseEntity.ok(review);
    }

    // 리뷰 작성
    @PostMapping
    public ResponseEntity<ReviewResponseDto> createReview(@RequestBody ReviewRequestDto request) {
        ReviewResponseDto saved = reviewService.createReview(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // id로 리뷰 조회
    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponseDto> getReview(@PathVariable Long id) {
        ReviewResponseDto review = reviewService.getReview(id);
        return ResponseEntity.ok(review);
    }

    // 리뷰 수정
    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponseDto> updateReview(@PathVariable Long id, @RequestBody ReviewRequestDto request) {
        ReviewResponseDto updated = reviewService.updateReview(id, request);
        return ResponseEntity.ok(updated);
    }

    // 리뷰 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }
}
