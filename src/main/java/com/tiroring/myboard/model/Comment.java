package com.tiroring.myboard.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
  private Long id;
  private Long boardId;
  private Long authorId;
  private String content;
  private Long parentId;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private String status;
}
