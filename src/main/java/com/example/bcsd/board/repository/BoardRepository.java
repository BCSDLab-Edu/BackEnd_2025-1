package com.example.bcsd.board.repository;

import com.example.bcsd.board.model.Board;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.Repository;

import java.util.List;

public interface BoardRepository extends Repository<Board, Integer> {

    Board save(Board board);

    Board findById(Long id);

    boolean existsById(Long id);

    List<Board> findAll();

    void deleteById(Long id);
}
