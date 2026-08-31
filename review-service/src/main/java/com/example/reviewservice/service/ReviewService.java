package com.example.reviewservice.service;

import com.example.reviewservice.client.MemberServiceClient;
import com.example.reviewservice.domain.Review;
import com.example.reviewservice.dto.MemberDto;
import com.example.reviewservice.dto.ReviewRequestDto;
import com.example.reviewservice.dto.ReviewResponseDto;
import com.example.reviewservice.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final MemberServiceClient memberServiceClient;

    // 리뷰 목록
    @Transactional
    public List<ReviewResponseDto> getReviews() {
        List<Review> reviews = reviewRepository.findAll();
        return reviews.stream()
                .map(review -> {
                    // 각 리뷰마다 작성자 정보 조회
                    MemberDto member = memberServiceClient.getMember(review.getMemberId());
                    return ReviewResponseDto.from(review, member);
                })
                .collect(Collectors.toList());
    }

    // 리뷰 작성
    @Transactional
    public ReviewResponseDto createReview(ReviewRequestDto request) {
        Review review = Review.builder()
                .storeName(request.getStoreName())
                .rating(request.getRating())
                .content(request.getContent())
                .memberId(request.getMemberId())
                .build();

        Review saved = reviewRepository.save(review);

        // member-service에서 작성자 정보 가져오기
        MemberDto member = memberServiceClient.getMember(saved.getMemberId());
        return ReviewResponseDto.from(saved, member);
    }

    // id로 리뷰 조회
    @Transactional
    public ReviewResponseDto getReview(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("리뷰를 찾을 수 없습니다."));

        MemberDto member = memberServiceClient.getMember(review.getMemberId());

        return ReviewResponseDto.from(review, member);
    }

    // 리뷰 수정
    @Transactional
    public ReviewResponseDto updateReview(Long id, ReviewRequestDto request) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("리뷰를 찾을 수 없습니다."));

        review.update(
                request.getStoreName(),
                request.getRating(),
                request.getContent()
        );

        MemberDto member = memberServiceClient.getMember(review.getMemberId());

        return ReviewResponseDto.from(review, member);
    }

    // 리뷰 삭제
    @Transactional
    public void deleteReview(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("리뷰를 찾을 수 없습니다."));

        reviewRepository.delete(review);
    }
}
