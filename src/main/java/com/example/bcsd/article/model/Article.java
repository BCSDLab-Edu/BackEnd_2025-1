package com.example.bcsd.article.model;

import java.time.LocalDateTime;

import com.example.bcsd.board.model.Board;
import com.example.bcsd.member.model.Member;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "article")
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Member author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "board_id")
    private Board board;

    @Size(max = 255)
    @NotNull
    @Column(nullable = false)
    private String title;

    @NotNull
    @Column(nullable = false)
    private String content;

    private LocalDateTime createdDate;
    private LocalDateTime modifiedDate;

    public void updateTitle(String title) {
        this.title = title;
    }

    public void updateBoardId(Board board) {
        this.board = board;
    }

    public void updateAuthorId(Member author) {
        this.author = author;
    }

    public void updateContent(String content) {
        this.content = content;
    }

    public void updateCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public void updateModifiedDate(LocalDateTime modifiedDate) {
        this.modifiedDate = modifiedDate;
    }
}
