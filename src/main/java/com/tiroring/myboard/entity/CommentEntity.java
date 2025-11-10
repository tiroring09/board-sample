package com.tiroring.myboard.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "comment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentEntity {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @Column(name = "board_id", nullable = false)
  private Long boardId;
  
  @ManyToOne
  @JoinColumn(name = "board_id", insertable = false, updatable = false)
  private BoardEntity board;
  
  @Column(name = "author_id", nullable = false)
  private Long authorId;
  
  @ManyToOne
  @JoinColumn(name = "author_id", insertable = false, updatable = false)
  private MemberEntity author;
  
  @Column(nullable = false, columnDefinition = "TEXT")
  private String content;
  
  @Column(name = "parent_id")
  private Long parentId;
  
  @ManyToOne
  @JoinColumn(name = "parent_id", insertable = false, updatable = false)
  private CommentEntity parent;
  
  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt;
  
  @UpdateTimestamp
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;
  
  @Column(length = 20)
  private String status = "ACTIVE";
}
