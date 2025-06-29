package com.example.bcsd.member.service;

import com.example.bcsd.auth.JwtGenerator;
import com.example.bcsd.exception.CustomException;
import com.example.bcsd.exception.ErrorCode;
import com.example.bcsd.member.dto.*;
import com.mysql.cj.log.Log;
import io.jsonwebtoken.Jwt;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bcsd.member.util.MemberUtil;
import com.example.bcsd.member.model.Member;
import com.example.bcsd.member.repository.MemberRepository;

import java.util.Optional;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final JwtGenerator jwtGenerator;

    public MemberService(MemberRepository memberRepository, JwtGenerator jwtGenerator) {
        this.memberRepository = memberRepository;
        this.jwtGenerator = jwtGenerator;
    }

    @Transactional
    public void Register(RegisterRequest request) {
        memberRepository.save(request.toMember());
    }

    @Transactional
    public LoginResponse Login(LoginRequest request) {
        Optional<Member> member = memberRepository.findByEmail(request.email());

        System.out.println(request.password() + MemberUtil.Pass2Hash(request.password()) + member.get().getPassword());
        if (MemberUtil.ComparePassword(request.password(), member.get())) {
            String refreshToken = jwtGenerator.createRefreshToken(member.get());
            String accessToken = jwtGenerator.createAccessToken(member.get());

            return new LoginResponse(refreshToken, accessToken);
        } else {
            throw new CustomException(ErrorCode.NOT_MATCH_PASSWORD);
        }
    }

    public Member GetMember(Long id) {
        return memberRepository.findById(id);
    }

    @Transactional
    public UpdateMemberResponse UpdateMember(Long id, UpdateMemberRequest request) {
        Member member = GetMember(id);
        if (request.name() != null) {
            member.updateName(request.name());
        }

        if (request.email() != null) {
            member.updateEmail(request.email());
        } else {
            member.updateEmail(null);
        }

        memberRepository.save(member);

        return UpdateMemberResponse.from(member);
    }

    @Transactional
    public void DeleteMember(Long id) {
        memberRepository.deleteById(id);
    }
}
