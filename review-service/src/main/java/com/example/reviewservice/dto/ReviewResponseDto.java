package com.example.reviewservice.dto;

import com.example.reviewservice.domain.Review;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponseDto {
    private Long id;
    private String storeName;
    private Integer rating;
    private String content;

    private Long memberId;
    private String nickname;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 작성자 정보 없는 Review Entity로 변환
    public static ReviewResponseDto from(Review review) {
        return ReviewResponseDto.builder()
                .id(review.getId())
                .storeName(review.getStoreName())
                .rating(review.getRating())
                .content(review.getContent())

                .memberId(review.getMemberId())
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .build();
    }

    // 작성자 정보 있는 Review + Member Entity로 변환
    public static ReviewResponseDto from(Review review, MemberDto member) {
        return ReviewResponseDto.builder()
                .id(review.getId())
                .storeName(review.getStoreName())
                .rating(review.getRating())
                .content(review.getContent())

                .memberId(review.getMemberId())
                .nickname(member.getNickname())
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .build();
    }
}
