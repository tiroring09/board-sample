package com.tiroring.myboard.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.tiroring.myboard.model.Comment;

@SpringBootTest
@Transactional
public class CommentMapperTest {

  @Autowired
  private CommentMapper mapper;

  @Test
  @DisplayName("전체 댓글 조회")
  void findAllTest() {
    List<Comment> comments = mapper.findAll();
    
    assertThat(comments).isNotEmpty();
    System.out.println("Total comments: " + comments.size());
    comments.forEach(System.out::println);
  }

  @Test
  @DisplayName("ID로 댓글 조회")
  void findByIdTest() {
    Optional<Comment> comment = mapper.findById(1L);
    
    assertThat(comment).isPresent();
    System.out.println(comment.get());
  }

  @Test
  @DisplayName("댓글 등록")
  void insertTest() {
    Comment comment = new Comment();
    comment.setBoardId(1L);
    comment.setAuthorId(1L);
    comment.setContent("Test Comment");
    comment.setStatus("ACTIVE");
    
    int result = mapper.insert(comment);
    
    assertThat(result).isEqualTo(1);
    assertThat(comment.getId()).isNotNull();
    System.out.println("Inserted comment: " + comment);
  }

  @Test
  @DisplayName("대댓글 등록")
  void insertReplyTest() {
    Comment reply = new Comment();
    reply.setBoardId(1L);
    reply.setAuthorId(2L);
    reply.setContent("Reply Comment");
    reply.setParentId(1L);
    reply.setStatus("ACTIVE");
    
    int result = mapper.insert(reply);
    
    assertThat(result).isEqualTo(1);
    assertThat(reply.getId()).isNotNull();
    assertThat(reply.getParentId()).isEqualTo(1L);
    System.out.println("Inserted reply: " + reply);
  }

  @Test
  @DisplayName("댓글 수정")
  void updateTest() {
    String newContent = "Updated Comment";
    
    Comment comment = mapper.findById(1L).get();
    comment.setContent(newContent);
    
    int result = mapper.update(comment);
    
    assertThat(result).isEqualTo(1);
    Comment updated = mapper.findById(1L).get();
    assertThat(updated.getContent()).isEqualTo(newContent);
    System.out.println("Updated comment: " + updated);
  }

  @Test
  @DisplayName("댓글 삭제")
  void deleteTest() {
    int result = mapper.delete(8L);
    
    assertThat(result).isEqualTo(1);
    Optional<Comment> deleted = mapper.findById(8L);
    assertThat(deleted).isEmpty();
    System.out.println("Delete result: " + result);
  }

  @Test
  @DisplayName("게시글별 댓글 조회")
  void findByBoardIdTest() {
    List<Comment> comments = mapper.findByBoardId(1L);
    
    assertThat(comments).isNotEmpty();
    assertThat(comments).allMatch(c -> c.getBoardId().equals(1L));
    System.out.println("Comments for board 1: " + comments.size());
    comments.forEach(System.out::println);
  }

  @Test
  @DisplayName("대댓글 조회")
  void findByParentIdTest() {
    List<Comment> replies = mapper.findByParentId(1L);
    
    assertThat(replies).isNotEmpty();
    assertThat(replies).allMatch(c -> c.getParentId().equals(1L));
    System.out.println("Replies to comment 1: " + replies.size());
    replies.forEach(System.out::println);
  }

  @Test
  @DisplayName("작성자별 댓글 조회")
  void findByAuthorIdTest() {
    List<Comment> comments = mapper.findByAuthorId(2L);
    
    assertThat(comments).isNotEmpty();
    assertThat(comments).allMatch(c -> c.getAuthorId().equals(2L));
    System.out.println("Comments by author 2: " + comments.size());
    comments.forEach(System.out::println);
  }
}
