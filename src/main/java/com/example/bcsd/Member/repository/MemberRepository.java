package com.example.bcsd.member.repository;

import com.example.bcsd.member.model.Member;
import com.example.bcsd.member.util.MemberUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.repository.Repository;

public interface MemberRepository extends Repository<Member, Integer> {
    Member save(Member member);

    Member findById(Long id);

    Optional<Member> findByEmail(String email);

    boolean existsById(Long id);

    List<Member> findAll();
    void deleteById(Long id);
}
