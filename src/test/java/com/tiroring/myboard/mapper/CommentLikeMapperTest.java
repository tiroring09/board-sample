package com.tiroring.myboard.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.tiroring.myboard.model.CommentLike;

@SpringBootTest
@Transactional
public class CommentLikeMapperTest {

  @Autowired
  private CommentLikeMapper mapper;

  @Test
  @DisplayName("전체 댓글 좋아요 조회")
  void findAllTest() {
    List<CommentLike> likes = mapper.findAll();
    
    assertThat(likes).isNotEmpty();
    System.out.println("Total comment likes: " + likes.size());
    likes.forEach(System.out::println);
  }

  @Test
  @DisplayName("ID로 댓글 좋아요 조회")
  void findByIdTest() {
    Optional<CommentLike> like = mapper.findById(1L);
    
    assertThat(like).isPresent();
    System.out.println(like.get());
  }

  @Test
  @DisplayName("댓글 좋아요 등록")
  void insertTest() {
    CommentLike like = new CommentLike();
    like.setCommentId(1L);
    like.setMemberId(5L);
    like.setLikeType("LIKE");
    
    int result = mapper.insert(like);
    
    assertThat(result).isEqualTo(1);
    assertThat(like.getId()).isNotNull();
    System.out.println("Inserted comment like: " + like);
  }

  @Test
  @DisplayName("댓글 좋아요 삭제")
  void deleteTest() {
    int result = mapper.delete(1L);
    
    assertThat(result).isEqualTo(1);
    Optional<CommentLike> deleted = mapper.findById(1L);
    assertThat(deleted).isEmpty();
    System.out.println("Delete result: " + result);
  }

  @Test
  @DisplayName("댓글별 좋아요 조회")
  void findByCommentIdTest() {
    List<CommentLike> likes = mapper.findByCommentId(1L);
    
    assertThat(likes).isNotEmpty();
    assertThat(likes).allMatch(l -> l.getCommentId().equals(1L));
    System.out.println("Likes for comment 1: " + likes.size());
    likes.forEach(System.out::println);
  }

  @Test
  @DisplayName("회원별 좋아요 조회")
  void findByMemberIdTest() {
    List<CommentLike> likes = mapper.findByMemberId(1L);
    
    assertThat(likes).isNotEmpty();
    assertThat(likes).allMatch(l -> l.getMemberId().equals(1L));
    System.out.println("Likes by member 1: " + likes.size());
    likes.forEach(System.out::println);
  }

  @Test
  @DisplayName("댓글과 회원으로 좋아요 조회 (중복 체크)")
  void findByCommentIdAndMemberIdTest() {
    Optional<CommentLike> like = mapper.findByCommentIdAndMemberId(1L, 1L);
    
    assertThat(like).isPresent();
    assertThat(like.get().getCommentId()).isEqualTo(1L);
    assertThat(like.get().getMemberId()).isEqualTo(1L);
    System.out.println("Found like: " + like.get());
  }

  @Test
  @DisplayName("댓글별 좋아요 개수 조회")
  void countByCommentIdAndLikeTypeTest() {
    int likeCount = mapper.countByCommentIdAndLikeType(1L, "LIKE");
    int dislikeCount = mapper.countByCommentIdAndLikeType(1L, "DISLIKE");
    
    assertThat(likeCount).isGreaterThan(0);
    System.out.println("Comment 1 - Likes: " + likeCount + ", Dislikes: " + dislikeCount);
  }
}
