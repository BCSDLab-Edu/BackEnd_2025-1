package com.example.bcsd.article.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;

import com.example.bcsd.article.model.Article;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.Repository;

public interface ArticleRepository extends Repository<Article, Integer> {
    Article save(Article article);

    Article findById(Long articleId);

    @EntityGraph(attributePaths = "author")
    List<Article> findAll();

    Void deleteById(Long articleId);
}