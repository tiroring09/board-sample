package com.tiroring.myboard.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tiroring.myboard.entity.CommentEntity;

@Repository
public interface CommentRepository extends JpaRepository<CommentEntity, Long> {
  
  // 게시글별 댓글 조회 (대댓글 제외)
  List<CommentEntity> findByBoardIdAndParentIdIsNullOrderByCreatedAtAsc(Long boardId);
  
  // 게시글별 모든 댓글 조회
  List<CommentEntity> findByBoardIdOrderByCreatedAtAsc(Long boardId);
  
  // 대댓글 조회
  List<CommentEntity> findByParentIdOrderByCreatedAtAsc(Long parentId);
  
  // 작성자별 댓글 조회
  List<CommentEntity> findByAuthorIdOrderByCreatedAtDesc(Long authorId);
  
  // 상태별 댓글 조회
  List<CommentEntity> findByStatus(String status);
  
  // 게시글의 댓글 개수 조회
  @Query("SELECT COUNT(c) FROM CommentEntity c WHERE c.boardId = :boardId AND c.status = 'ACTIVE'")
  long countByBoardId(@Param("boardId") Long boardId);
  
  // 대댓글 개수 조회
  long countByParentId(Long parentId);
}
