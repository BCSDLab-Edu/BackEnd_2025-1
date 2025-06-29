package com.example.bcsd.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    NOT_FOUND_USER(HttpStatus.NOT_FOUND, "Could not find user"),
    NOT_MATCH_PASSWORD(HttpStatus.UNAUTHORIZED, "Password does not match"),
    EXPIRED_JWT(HttpStatus.BAD_REQUEST, "Expired JWT"),
    UNSUPPORTED_JWT(HttpStatus.BAD_REQUEST, "Unsupported JWT"),
    INVALID_JWT(HttpStatus.BAD_REQUEST, "Invalid JWT"),
    INVALID_REFRESH_TOKEN(HttpStatus.BAD_REQUEST, "Invalid refresh token"),;

    private final HttpStatus httpStatus;
    private final String message;
}
