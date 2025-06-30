package com.example.bcsd.controller;

import com.example.bcsd.Jwt;
import com.example.bcsd.domain.Member;
import com.example.bcsd.dto.MemberRequestDto;
import com.example.bcsd.repository.MemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final MemberRepository memberRepository;
    private final Jwt jwtUtil;

    public AuthController(MemberRepository memberRepository, Jwt jwtUtil) {
        this.memberRepository = memberRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody MemberRequestDto dto) {
        Member member = memberRepository.findAll().stream()
                .filter(m -> m.getEmail().equals(dto.getEmail()) && m.getPassword().equals(dto.getPassword()))
                .findFirst()
                .orElse(null);
        if (member == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("이메일 또는 비밀번호가 잘못되었습니다.");
        }

        String token = jwtUtil.generateToken(member.getEmail());
        return ResponseEntity.ok(token);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody MemberRequestDto dto) {
        Member newMember = new Member(null, dto.getName(), dto.getEmail(), dto.getPassword());
        memberRepository.save(newMember);
        return ResponseEntity.status(HttpStatus.CREATED).body("회원가입이 완료되었습니다.");
    }
}
