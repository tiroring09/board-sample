package com.tiroring.myboard.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tiroring.myboard.entity.CommentLikeEntity;

@Repository
public interface CommentLikeRepository extends JpaRepository<CommentLikeEntity, Long> {
  
  // 댓글별 좋아요/싫어요 조회
  List<CommentLikeEntity> findByCommentId(Long commentId);
  
  // 회원별 좋아요/싫어요 조회
  List<CommentLikeEntity> findByMemberId(Long memberId);
  
  // 중복 체크 (댓글 + 회원)
  Optional<CommentLikeEntity> findByCommentIdAndMemberId(Long commentId, Long memberId);
  
  // 댓글별 좋아요/싫어요 개수
  long countByCommentIdAndLikeType(Long commentId, String likeType);
  
  // 댓글의 총 좋아요 개수
  @Query("SELECT COUNT(cl) FROM CommentLikeEntity cl WHERE cl.commentId = :commentId AND cl.likeType = 'LIKE'")
  long countLikesByCommentId(@Param("commentId") Long commentId);
  
  // 댓글의 총 싫어요 개수
  @Query("SELECT COUNT(cl) FROM CommentLikeEntity cl WHERE cl.commentId = :commentId AND cl.likeType = 'DISLIKE'")
  long countDislikesByCommentId(@Param("commentId") Long commentId);
  
  // 중복 체크 (존재 여부)
  boolean existsByCommentIdAndMemberId(Long commentId, Long memberId);
  
  // 댓글과 회원으로 삭제
  void deleteByCommentIdAndMemberId(Long commentId, Long memberId);
}
