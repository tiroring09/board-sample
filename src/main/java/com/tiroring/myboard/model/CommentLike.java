package com.tiroring.myboard.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentLike {
  private Long id;
  private Long commentId;
  private Long memberId;
  private String likeType;
  private LocalDateTime createdAt;
}
