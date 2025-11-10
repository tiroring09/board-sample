package com.tiroring.myboard.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tiroring.myboard.entity.BoardLikeEntity;

@Repository
public interface BoardLikeRepository extends JpaRepository<BoardLikeEntity, Long> {
  
  // 게시글별 좋아요/싫어요 조회
  List<BoardLikeEntity> findByBoardId(Long boardId);
  
  // 회원별 좋아요/싫어요 조회
  List<BoardLikeEntity> findByMemberId(Long memberId);
  
  // 중복 체크 (게시글 + 회원)
  Optional<BoardLikeEntity> findByBoardIdAndMemberId(Long boardId, Long memberId);
  
  // 게시글별 좋아요/싫어요 개수
  long countByBoardIdAndLikeType(Long boardId, String likeType);
  
  // 게시글의 총 좋아요 개수
  @Query("SELECT COUNT(bl) FROM BoardLikeEntity bl WHERE bl.boardId = :boardId AND bl.likeType = 'LIKE'")
  long countLikesByBoardId(@Param("boardId") Long boardId);
  
  // 게시글의 총 싫어요 개수
  @Query("SELECT COUNT(bl) FROM BoardLikeEntity bl WHERE bl.boardId = :boardId AND bl.likeType = 'DISLIKE'")
  long countDislikesByBoardId(@Param("boardId") Long boardId);
  
  // 중복 체크 (존재 여부)
  boolean existsByBoardIdAndMemberId(Long boardId, Long memberId);
  
  // 게시글과 회원으로 삭제
  void deleteByBoardIdAndMemberId(Long boardId, Long memberId);
}
