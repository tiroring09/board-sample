package com.tiroring.myboard.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Board {
  private Long id;
  private String title;
  private String content;
  private Long authorId;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
  private String status;
}
