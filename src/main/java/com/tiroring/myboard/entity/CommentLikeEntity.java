package com.tiroring.myboard.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "comment_like", uniqueConstraints = {
  @UniqueConstraint(name = "uk_comment_member", columnNames = {"comment_id", "member_id"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentLikeEntity {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @Column(name = "comment_id", nullable = false)
  private Long commentId;
  
  @ManyToOne
  @JoinColumn(name = "comment_id", insertable = false, updatable = false)
  private CommentEntity comment;
  
  @Column(name = "member_id", nullable = false)
  private Long memberId;
  
  @ManyToOne
  @JoinColumn(name = "member_id", insertable = false, updatable = false)
  private MemberEntity member;
  
  @Column(name = "like_type", nullable = false, length = 10)
  private String likeType;
  
  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt;
}
