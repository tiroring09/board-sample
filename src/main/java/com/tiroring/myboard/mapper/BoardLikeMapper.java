package com.tiroring.myboard.mapper;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.tiroring.myboard.model.BoardLike;

@Mapper
public interface BoardLikeMapper {

  List<BoardLike> findAll();

  Optional<BoardLike> findById(Long id);

  int insert(BoardLike boardLike);

  int delete(Long id);

  List<BoardLike> findByBoardId(Long boardId);

  List<BoardLike> findByMemberId(Long memberId);

  Optional<BoardLike> findByBoardIdAndMemberId(@Param("boardId") Long boardId, @Param("memberId") Long memberId);

  int countByBoardIdAndLikeType(@Param("boardId") Long boardId, @Param("likeType") String likeType);
}
