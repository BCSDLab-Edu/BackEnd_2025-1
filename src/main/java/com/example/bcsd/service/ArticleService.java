package com.example.bcsd.service;

import com.example.bcsd.domain.Article;
import com.example.bcsd.domain.Board;
import com.example.bcsd.domain.Member;
import com.example.bcsd.dto.ArticleRequestDto;
import com.example.bcsd.dto.ArticleResponseDto;
import com.example.bcsd.exception.NotFoundException;
import com.example.bcsd.exception.InvalidReferenceException;
import com.example.bcsd.repository.ArticleRepository;
import com.example.bcsd.repository.BoardRepository;
import com.example.bcsd.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;
    private final BoardRepository boardRepository;
    private final MemberRepository memberRepository;

    public ArticleService(ArticleRepository articleRepository, BoardRepository boardRepository, MemberRepository memberRepository) {
        this.articleRepository = articleRepository;
        this.boardRepository = boardRepository;
        this.memberRepository = memberRepository;
    }

    @Transactional
    public Article addAndReturn(ArticleRequestDto dto) {
        Member author = memberRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new InvalidReferenceException("존재하지 않는 사용자입니다."));
        Board board = boardRepository.findById(dto.getBoardId())
                .orElseThrow(() -> new InvalidReferenceException("존재하지 않는 게시판입니다."));

        Article article = new Article(null, author, board, dto.getTitle(), dto.getContent(), LocalDateTime.now(), LocalDateTime.now());
        return articleRepository.save(article);
    }

    @Transactional(readOnly = true)
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Article getArticleById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("게시글을 찾을 수 없습니다."));
    }

    @Transactional
    public void updateArticle(Long id, ArticleRequestDto dto) {
        Article article = getArticleById(id);

        Member author = memberRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new InvalidReferenceException("존재하지 않는 사용자입니다."));
        Board board = boardRepository.findById(dto.getBoardId())
                .orElseThrow(() -> new InvalidReferenceException("존재하지 않는 게시판입니다."));

        article.setTitle(dto.getTitle());
        article.setContent(dto.getContent());
        article.setModifiedDate(LocalDateTime.now());
        article.setBoard(board);
    }

    @Transactional
    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<ArticleResponseDto> getAllByBoardId(Long boardId) {
        if (!boardRepository.existsById(boardId)) {
            throw new NotFoundException("게시판을 찾을 수 없습니다.");
        }

        return articleRepository.findByBoardId(boardId).stream()
                .map(a -> new ArticleResponseDto(
                        a.getId(),
                        a.getTitle(),
                        a.getContent(),
                        a.getAuthor().getName(),
                        a.getBoard().getName(),
                        a.getCreatedDate(),
                        a.getModifiedDate()
                ))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public String getBoardName(Long boardId) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new NotFoundException("게시판을 찾을 수 없습니다."));
        return board.getName();
    }
}
