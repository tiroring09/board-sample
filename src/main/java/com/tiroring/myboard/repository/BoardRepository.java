package com.tiroring.myboard.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tiroring.myboard.entity.BoardEntity;

@Repository
public interface BoardRepository extends JpaRepository<BoardEntity, Long> {
  
  // 작성자별 게시글 조회
  List<BoardEntity> findByAuthorIdOrderByCreatedAtDesc(Long authorId);
  
  // 상태별 게시글 조회
  List<BoardEntity> findByStatusOrderByCreatedAtDesc(String status);
  
  // 제목으로 검색
  List<BoardEntity> findByTitleContaining(String keyword);
  
  // 제목 또는 내용으로 검색
  @Query("SELECT b FROM BoardEntity b WHERE b.title LIKE %:keyword% OR b.content LIKE %:keyword%")
  List<BoardEntity> searchByTitleOrContent(@Param("keyword") String keyword);
  
  // 작성자와 상태로 조회
  List<BoardEntity> findByAuthorIdAndStatus(Long authorId, String status);
}
