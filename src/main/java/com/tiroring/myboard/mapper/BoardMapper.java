package com.tiroring.myboard.mapper;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;

import com.tiroring.myboard.model.Board;

@Mapper
public interface BoardMapper {

  List<Board> findAll();

  Optional<Board> findById(Long id);

  int insert(Board board);

  int update(Board board);

  int delete(Long id);

  List<Board> findByAuthorId(Long authorId);

  List<Board> findByStatus(String status);
}
