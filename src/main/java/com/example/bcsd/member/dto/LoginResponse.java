package com.example.bcsd.member.dto;

public record LoginResponse(
        String accessToken,
        String refreshToken
) {

}