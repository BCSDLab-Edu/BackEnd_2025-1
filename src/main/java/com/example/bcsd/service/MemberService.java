package com.example.bcsd.service;

import com.example.bcsd.domain.Member;
import com.example.bcsd.dto.MemberRequestDto;
import com.example.bcsd.dto.MemberResponseDto;
import com.example.bcsd.exception.NotFoundException;
import com.example.bcsd.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Transactional
    public void create(MemberRequestDto dto) {
        Member member = new Member(null, dto.getName(), dto.getEmail(), dto.getPassword());
        memberRepository.save(member);
    }

    @Transactional(readOnly = true)
    public List<MemberResponseDto> getAll() {
        return memberRepository.findAll().stream()
                .map(m -> new MemberResponseDto(m.getId(), m.getName(), m.getEmail()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public MemberResponseDto getById(Long id) {
        Member m = memberRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("회원을 찾을 수 없습니다."));
        return new MemberResponseDto(m.getId(), m.getName(), m.getEmail());
    }

    @Transactional
    public void update(Long id, MemberRequestDto dto) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("회원을 찾을 수 없습니다."));
        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        member.setPassword(dto.getPassword());
    }

    @Transactional
    public void delete(Long id) {
        memberRepository.deleteById(id);
    }
}
