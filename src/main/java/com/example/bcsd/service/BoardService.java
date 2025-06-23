package com.example.bcsd.service;

import com.example.bcsd.domain.Board;
import com.example.bcsd.dto.BoardRequestDto;
import com.example.bcsd.dto.BoardResponseDto;
import com.example.bcsd.exception.NotFoundException;
import com.example.bcsd.repository.BoardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BoardService {
    private final BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    @Transactional
    public void create(BoardRequestDto dto) {
        boardRepository.save(new Board(null, dto.getName(), null));
    }

    @Transactional(readOnly = true)
    public List<BoardResponseDto> getAll() {
        return boardRepository.findAll().stream()
                .map(b -> new BoardResponseDto(b.getId(), b.getName()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public BoardResponseDto getById(Long id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("게시판을 찾을 수 없습니다."));
        return new BoardResponseDto(board.getId(), board.getName());
    }

    @Transactional
    public void update(Long id, BoardRequestDto dto) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("게시판을 찾을 수 없습니다."));
        board.setName(dto.getName());
    }

    @Transactional
    public void delete(Long id) {
        boardRepository.deleteById(id);
    }
}
