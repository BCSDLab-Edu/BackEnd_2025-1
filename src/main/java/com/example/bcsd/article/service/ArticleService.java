package com.example.bcsd.article.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.HashMap;

import com.example.bcsd.article.dto.UpdateArticleRequest;
import com.example.bcsd.board.repository.BoardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bcsd.article.model.Article;
import com.example.bcsd.article.dto.CreateArticleRequest;
import com.example.bcsd.article.dto.GetArticleResponse;
import com.example.bcsd.article.dto.GetArticlesResponse;
import com.example.bcsd.article.dto.UpdateArticleResponse;
import com.example.bcsd.article.repository.ArticleRepository;
import com.example.bcsd.member.model.Member;
import com.example.bcsd.member.repository.MemberRepository;

@Service
public class ArticleService {
    private final ArticleRepository articleRepository;
    private final MemberRepository memberRepository;
    private final BoardRepository boardRepository;

    public ArticleService(ArticleRepository articleRepository, MemberRepository memberRepository, BoardRepository boardRepository) {
        this.articleRepository = articleRepository;
        this.memberRepository = memberRepository;
        this.boardRepository = boardRepository;
    }

    @Transactional
    public void CreateArticle(CreateArticleRequest request) {
        Article article = Article.builder()
                .title(request.title())
                .author(memberRepository.findById(request.authorId()))
                .board(boardRepository.findById(request.boardId()))
                .content(request.content()).build();
        articleRepository.save(article);
    }


    public GetArticlesResponse GetArticles() {
        List<Article> articles = articleRepository.findAll();
        List<GetArticleResponse> getArticleResponses = articles.stream().map(article -> GetArticleResponse.from(article, article.getAuthor().getName())).toList();
        return new GetArticlesResponse(getArticleResponses, articles.size());
    }

    public GetArticlesResponse GetArticlesByBoardId(Long boardId) {
        List<Article> articles = articleRepository.findAll().stream().filter(article -> article.getBoard().getId().equals(boardId)).collect(Collectors.toList());
        List<GetArticleResponse> getArticleResponses = articles.stream().map(article -> GetArticleResponse.from(article, article.getAuthor().getName())).toList();

        return new GetArticlesResponse(getArticleResponses, articles.size());
    }

    public GetArticlesResponse GetArticlesByMemberId(Long memberId) {
        List<Article> articles = articleRepository.findAll().stream().filter(article -> article.getAuthor().getId().equals(memberId)).collect(Collectors.toList());
        List<GetArticleResponse> getArticleResponses = articles.stream().map(article -> GetArticleResponse.from(article, article.getAuthor().getName())).toList();

        return new GetArticlesResponse(getArticleResponses, articles.size());
    }

    public GetArticleResponse GetArticle(Long id) {
        Article article = articleRepository.findById(id);
        String author = article.getAuthor().getName();

        return GetArticleResponse.from(article, author);
    }

    @Transactional
    public UpdateArticleResponse UpdateArticle(Long id, UpdateArticleRequest request) {
        Article article = articleRepository.findById(id);
        String title = request.title();
        Long boardId = request.boardId();
        String content = request.content();

        if (title == null) {
            title = article.getTitle();
        }

        if (boardId == null) {
            boardId = article.getBoard().getId();
        }

        if (content == null) {
            content = article.getContent();
        }

        article.updateTitle(title);
        article.updateBoardId(boardRepository.findById(boardId));
        article.updateContent(content);
        article.updateModifiedDate(LocalDateTime.now());

        articleRepository.updateSave(article);

        return UpdateArticleResponse.from(article);
    }

    @Transactional
    public void DeleteArticle(Long id) {
        articleRepository.delete(id);
    }
}
