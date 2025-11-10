package com.tiroring.myboard.mapper;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;

import com.tiroring.myboard.model.Comment;

@Mapper
public interface CommentMapper {

  List<Comment> findAll();

  Optional<Comment> findById(Long id);

  int insert(Comment comment);

  int update(Comment comment);

  int delete(Long id);

  List<Comment> findByBoardId(Long boardId);

  List<Comment> findByParentId(Long parentId);

  List<Comment> findByAuthorId(Long authorId);
}
