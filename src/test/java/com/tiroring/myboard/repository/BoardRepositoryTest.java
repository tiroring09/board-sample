package com.tiroring.myboard.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.tiroring.myboard.entity.BoardEntity;
import com.tiroring.myboard.entity.MemberEntity;

@DataJpaTest
public class BoardRepositoryTest {

  @Autowired
  private BoardRepository boardRepository;
  
  @Autowired
  private MemberRepository memberRepository;
  
  private Long testAuthorId;

  @BeforeEach
  void setUp() {
    MemberEntity author = new MemberEntity();
    author.setName("Test Author");
    author.setStatus("ACTIVE");
    MemberEntity saved = memberRepository.save(author);
    testAuthorId = saved.getId();
  }

  @Test
  @DisplayName("게시글 등록 및 조회")
  void saveAndFindTest() {
    BoardEntity board = new BoardEntity();
    board.setTitle("Test Title");
    board.setContent("Test Content");
    board.setAuthorId(testAuthorId);
    board.setStatus("ACTIVE");
    
    BoardEntity saved = boardRepository.save(board);
    
    assertThat(saved.getId()).isNotNull();
    assertThat(saved.getTitle()).isEqualTo("Test Title");
    assertThat(saved.getCreatedAt()).isNotNull();
  }

  @Test
  @DisplayName("작성자별 게시글 조회")
  void findByAuthorIdTest() {
    BoardEntity board1 = new BoardEntity();
    board1.setTitle("Board 1");
    board1.setContent("Content 1");
    board1.setAuthorId(testAuthorId);
    boardRepository.save(board1);
    
    BoardEntity board2 = new BoardEntity();
    board2.setTitle("Board 2");
    board2.setContent("Content 2");
    board2.setAuthorId(testAuthorId);
    boardRepository.save(board2);
    
    List<BoardEntity> boards = boardRepository.findByAuthorIdOrderByCreatedAtDesc(testAuthorId);
    
    assertThat(boards).hasSizeGreaterThanOrEqualTo(2);
    assertThat(boards).allMatch(b -> b.getAuthorId().equals(testAuthorId));
  }

  @Test
  @DisplayName("상태별 게시글 조회")
  void findByStatusTest() {
    BoardEntity board = new BoardEntity();
    board.setTitle("Active Board");
    board.setContent("Active Content");
    board.setAuthorId(testAuthorId);
    board.setStatus("ACTIVE");
    boardRepository.save(board);
    
    List<BoardEntity> activeBoards = boardRepository.findByStatusOrderByCreatedAtDesc("ACTIVE");
    
    assertThat(activeBoards).isNotEmpty();
    assertThat(activeBoards).allMatch(b -> b.getStatus().equals("ACTIVE"));
  }

  @Test
  @DisplayName("제목으로 게시글 검색")
  void findByTitleContainingTest() {
    BoardEntity board = new BoardEntity();
    board.setTitle("Spring Boot Tutorial");
    board.setContent("Learn Spring Boot");
    board.setAuthorId(testAuthorId);
    boardRepository.save(board);
    
    List<BoardEntity> boards = boardRepository.findByTitleContaining("Spring");
    
    assertThat(boards).isNotEmpty();
    assertThat(boards).anyMatch(b -> b.getTitle().contains("Spring"));
  }

  @Test
  @DisplayName("제목 또는 내용으로 검색")
  void searchByTitleOrContentTest() {
    BoardEntity board1 = new BoardEntity();
    board1.setTitle("Java Programming");
    board1.setContent("Learn Java");
    board1.setAuthorId(testAuthorId);
    boardRepository.save(board1);
    
    BoardEntity board2 = new BoardEntity();
    board2.setTitle("Python Tutorial");
    board2.setContent("Java vs Python");
    board2.setAuthorId(testAuthorId);
    boardRepository.save(board2);
    
    List<BoardEntity> boards = boardRepository.searchByTitleOrContent("Java");
    
    assertThat(boards).hasSizeGreaterThanOrEqualTo(2);
  }

  @Test
  @DisplayName("게시글 수정")
  void updateTest() {
    BoardEntity board = new BoardEntity();
    board.setTitle("Original Title");
    board.setContent("Original Content");
    board.setAuthorId(testAuthorId);
    BoardEntity saved = boardRepository.save(board);
    
    saved.setTitle("Updated Title");
    saved.setContent("Updated Content");
    BoardEntity updated = boardRepository.save(saved);
    
    assertThat(updated.getTitle()).isEqualTo("Updated Title");
    assertThat(updated.getContent()).isEqualTo("Updated Content");
    assertThat(updated.getUpdatedAt()).isNotNull();
  }

  @Test
  @DisplayName("게시글 삭제")
  void deleteTest() {
    BoardEntity board = new BoardEntity();
    board.setTitle("To Delete");
    board.setContent("Delete This");
    board.setAuthorId(testAuthorId);
    BoardEntity saved = boardRepository.save(board);
    
    boardRepository.deleteById(saved.getId());
    
    Optional<BoardEntity> deleted = boardRepository.findById(saved.getId());
    assertThat(deleted).isEmpty();
  }
}
