package com.tiroring.myboard.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.tiroring.myboard.model.Board;

@SpringBootTest
@Transactional
public class BoardMapperTest {

  @Autowired
  private BoardMapper mapper;

  @Test
  @DisplayName("전체 게시글 조회")
  void findAllTest() {
    List<Board> boards = mapper.findAll();
    
    assertThat(boards).isNotEmpty();
    System.out.println("Total boards: " + boards.size());
    boards.forEach(System.out::println);
  }

  @Test
  @DisplayName("ID로 게시글 조회")
  void findByIdTest() {
    Optional<Board> board = mapper.findById(1L);
    
    assertThat(board).isPresent();
    System.out.println(board.get());
  }

  @Test
  @DisplayName("게시글 등록")
  void insertTest() {
    Board board = new Board();
    board.setTitle("Test Title");
    board.setContent("Test Content");
    board.setAuthorId(1L);
    board.setStatus("ACTIVE");
    
    int result = mapper.insert(board);
    
    assertThat(result).isEqualTo(1);
    assertThat(board.getId()).isNotNull();
    System.out.println("Inserted board: " + board);
  }

  @Test
  @DisplayName("게시글 수정")
  void updateTest() {
    String newTitle = "Updated Title";
    
    Board board = mapper.findById(1L).get();
    board.setTitle(newTitle);
    
    int result = mapper.update(board);
    
    assertThat(result).isEqualTo(1);
    Board updated = mapper.findById(1L).get();
    assertThat(updated.getTitle()).isEqualTo(newTitle);
    System.out.println("Updated board: " + updated);
  }

  @Test
  @DisplayName("게시글 삭제")
  void deleteTest() {
    int result = mapper.delete(5L);
    
    assertThat(result).isEqualTo(1);
    Optional<Board> deleted = mapper.findById(5L);
    assertThat(deleted).isEmpty();
    System.out.println("Delete result: " + result);
  }

  @Test
  @DisplayName("작성자별 게시글 조회")
  void findByAuthorIdTest() {
    List<Board> boards = mapper.findByAuthorId(1L);
    
    assertThat(boards).isNotEmpty();
    assertThat(boards).allMatch(b -> b.getAuthorId().equals(1L));
    System.out.println("Boards by author 1: " + boards.size());
    boards.forEach(System.out::println);
  }

  @Test
  @DisplayName("상태별 게시글 조회")
  void findByStatusTest() {
    List<Board> boards = mapper.findByStatus("ACTIVE");
    
    assertThat(boards).isNotEmpty();
    assertThat(boards).allMatch(b -> b.getStatus().equals("ACTIVE"));
    System.out.println("Active boards: " + boards.size());
    boards.forEach(System.out::println);
  }
}
