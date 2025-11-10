package com.tiroring.myboard.mapper;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.tiroring.myboard.model.CommentLike;

@Mapper
public interface CommentLikeMapper {

  List<CommentLike> findAll();

  Optional<CommentLike> findById(Long id);

  int insert(CommentLike commentLike);

  int delete(Long id);

  List<CommentLike> findByCommentId(Long commentId);

  List<CommentLike> findByMemberId(Long memberId);

  Optional<CommentLike> findByCommentIdAndMemberId(@Param("commentId") Long commentId, @Param("memberId") Long memberId);

  int countByCommentIdAndLikeType(@Param("commentId") Long commentId, @Param("likeType") String likeType);
}
