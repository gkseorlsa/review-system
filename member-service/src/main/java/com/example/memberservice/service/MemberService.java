package com.example.memberservice.service;

import com.example.memberservice.domain.Member;
import com.example.memberservice.dto.MemberRequestDto;
import com.example.memberservice.dto.MemberResponseDto;
import com.example.memberservice.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {
    private final MemberRepository memberRepository;

    // 전체 멤버 조회
    @Transactional
    public List<MemberResponseDto> getMembers() {
        List<Member> members = memberRepository.findAll();
        return members.stream()
                .map(MemberResponseDto::from)
                .toList();
    }

    // 회원 가입
    @Transactional
    public MemberResponseDto createMember(MemberRequestDto request) {
        if (memberRepository.existsByNickname(request.getNickname())) {
            throw new IllegalArgumentException("이미 존재하는 닉네임입니다.");
        }

        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 존재하는 이메일입니다.");
        }

        Member member = Member.builder()
                .nickname(request.getNickname())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();

        Member saved = memberRepository.save(member);
        return MemberResponseDto.from(saved);
    }

    // id로 멤버 조회
    @Transactional
    public MemberResponseDto getMember(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("멤버를 찾을 수 없습니다."));

        return MemberResponseDto.from(member);
    }

    // nickname으로 멤버 조회
    @Transactional
    public MemberResponseDto getMemberByNickname(MemberRequestDto request) {
        Member member = memberRepository.findByNickname(request.getNickname())
                .orElseThrow(() -> new IllegalArgumentException("멤버를 찾을 수 없습니다."));

        return MemberResponseDto.from(member);
    }
}
