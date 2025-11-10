package com.tiroring.myboard.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.tiroring.myboard.model.BoardLike;

@SpringBootTest
@Transactional
public class BoardLikeMapperTest {

  @Autowired
  private BoardLikeMapper mapper;

  @Test
  @DisplayName("전체 게시글 좋아요 조회")
  void findAllTest() {
    List<BoardLike> likes = mapper.findAll();
    
    assertThat(likes).isNotEmpty();
    System.out.println("Total board likes: " + likes.size());
    likes.forEach(System.out::println);
  }

  @Test
  @DisplayName("ID로 게시글 좋아요 조회")
  void findByIdTest() {
    Optional<BoardLike> like = mapper.findById(1L);
    
    assertThat(like).isPresent();
    System.out.println(like.get());
  }

  @Test
  @DisplayName("게시글 좋아요 등록")
  void insertTest() {
    BoardLike like = new BoardLike();
    like.setBoardId(1L);
    like.setMemberId(5L);
    like.setLikeType("LIKE");
    
    int result = mapper.insert(like);
    
    assertThat(result).isEqualTo(1);
    assertThat(like.getId()).isNotNull();
    System.out.println("Inserted board like: " + like);
  }

  @Test
  @DisplayName("게시글 좋아요 삭제")
  void deleteTest() {
    int result = mapper.delete(1L);
    
    assertThat(result).isEqualTo(1);
    Optional<BoardLike> deleted = mapper.findById(1L);
    assertThat(deleted).isEmpty();
    System.out.println("Delete result: " + result);
  }

  @Test
  @DisplayName("게시글별 좋아요 조회")
  void findByBoardIdTest() {
    List<BoardLike> likes = mapper.findByBoardId(2L);
    
    assertThat(likes).isNotEmpty();
    assertThat(likes).allMatch(l -> l.getBoardId().equals(2L));
    System.out.println("Likes for board 2: " + likes.size());
    likes.forEach(System.out::println);
  }

  @Test
  @DisplayName("회원별 좋아요 조회")
  void findByMemberIdTest() {
    List<BoardLike> likes = mapper.findByMemberId(1L);
    
    assertThat(likes).isNotEmpty();
    assertThat(likes).allMatch(l -> l.getMemberId().equals(1L));
    System.out.println("Likes by member 1: " + likes.size());
    likes.forEach(System.out::println);
  }

  @Test
  @DisplayName("게시글과 회원으로 좋아요 조회 (중복 체크)")
  void findByBoardIdAndMemberIdTest() {
    Optional<BoardLike> like = mapper.findByBoardIdAndMemberId(2L, 1L);
    
    assertThat(like).isPresent();
    assertThat(like.get().getBoardId()).isEqualTo(2L);
    assertThat(like.get().getMemberId()).isEqualTo(1L);
    System.out.println("Found like: " + like.get());
  }

  @Test
  @DisplayName("게시글별 좋아요 개수 조회")
  void countByBoardIdAndLikeTypeTest() {
    int likeCount = mapper.countByBoardIdAndLikeType(2L, "LIKE");
    int dislikeCount = mapper.countByBoardIdAndLikeType(2L, "DISLIKE");
    
    assertThat(likeCount).isGreaterThan(0);
    System.out.println("Board 2 - Likes: " + likeCount + ", Dislikes: " + dislikeCount);
  }
}
