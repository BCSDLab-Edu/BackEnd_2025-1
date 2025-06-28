package com.example.bcsd.member.util;

import com.example.bcsd.member.model.Member;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class MemberUtil {
    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();;

    public static String Pass2Hash(String password) {
        return passwordEncoder.encode(password);
    }

    public static boolean ComparePassword(String password, Member member) {
        if (passwordEncoder.matches(password, member.getPassword())) {
            return true;
        } else {
            return false;
        }
    }
}