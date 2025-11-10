package com.tiroring.myboard.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.tiroring.myboard.entity.BoardEntity;
import com.tiroring.myboard.entity.CommentEntity;
import com.tiroring.myboard.entity.MemberEntity;

@DataJpaTest
public class CommentRepositoryTest {

  @Autowired
  private CommentRepository commentRepository;
  
  @Autowired
  private BoardRepository boardRepository;
  
  @Autowired
  private MemberRepository memberRepository;
  
  private Long testBoardId;
  private Long testAuthorId;

  @BeforeEach
  void setUp() {
    MemberEntity author = new MemberEntity();
    author.setName("Test Author");
    testAuthorId = memberRepository.save(author).getId();
    
    BoardEntity board = new BoardEntity();
    board.setTitle("Test Board");
    board.setContent("Test Content");
    board.setAuthorId(testAuthorId);
    testBoardId = boardRepository.save(board).getId();
  }

  @Test
  @DisplayName("댓글 등록")
  void saveTest() {
    CommentEntity comment = new CommentEntity();
    comment.setBoardId(testBoardId);
    comment.setAuthorId(testAuthorId);
    comment.setContent("Test Comment");
    comment.setStatus("ACTIVE");
    
    CommentEntity saved = commentRepository.save(comment);
    
    assertThat(saved.getId()).isNotNull();
    assertThat(saved.getContent()).isEqualTo("Test Comment");
  }

  @Test
  @DisplayName("게시글별 댓글 조회 (대댓글 제외)")
  void findByBoardIdAndParentIdIsNullTest() {
    CommentEntity comment1 = new CommentEntity();
    comment1.setBoardId(testBoardId);
    comment1.setAuthorId(testAuthorId);
    comment1.setContent("Parent Comment");
    CommentEntity saved1 = commentRepository.save(comment1);
    
    CommentEntity reply = new CommentEntity();
    reply.setBoardId(testBoardId);
    reply.setAuthorId(testAuthorId);
    reply.setContent("Reply Comment");
    reply.setParentId(saved1.getId());
    commentRepository.save(reply);
    
    List<CommentEntity> parentComments = commentRepository.findByBoardIdAndParentIdIsNullOrderByCreatedAtAsc(testBoardId);
    
    assertThat(parentComments).hasSize(1);
    assertThat(parentComments.get(0).getParentId()).isNull();
  }

  @Test
  @DisplayName("대댓글 조회")
  void findByParentIdTest() {
    CommentEntity parent = new CommentEntity();
    parent.setBoardId(testBoardId);
    parent.setAuthorId(testAuthorId);
    parent.setContent("Parent Comment");
    CommentEntity savedParent = commentRepository.save(parent);
    
    CommentEntity reply1 = new CommentEntity();
    reply1.setBoardId(testBoardId);
    reply1.setAuthorId(testAuthorId);
    reply1.setContent("Reply 1");
    reply1.setParentId(savedParent.getId());
    commentRepository.save(reply1);
    
    CommentEntity reply2 = new CommentEntity();
    reply2.setBoardId(testBoardId);
    reply2.setAuthorId(testAuthorId);
    reply2.setContent("Reply 2");
    reply2.setParentId(savedParent.getId());
    commentRepository.save(reply2);
    
    List<CommentEntity> replies = commentRepository.findByParentIdOrderByCreatedAtAsc(savedParent.getId());
    
    assertThat(replies).hasSize(2);
    assertThat(replies).allMatch(r -> r.getParentId().equals(savedParent.getId()));
  }

  @Test
  @DisplayName("작성자별 댓글 조회")
  void findByAuthorIdTest() {
    CommentEntity comment1 = new CommentEntity();
    comment1.setBoardId(testBoardId);
    comment1.setAuthorId(testAuthorId);
    comment1.setContent("Comment 1");
    commentRepository.save(comment1);
    
    CommentEntity comment2 = new CommentEntity();
    comment2.setBoardId(testBoardId);
    comment2.setAuthorId(testAuthorId);
    comment2.setContent("Comment 2");
    commentRepository.save(comment2);
    
    List<CommentEntity> comments = commentRepository.findByAuthorIdOrderByCreatedAtDesc(testAuthorId);
    
    assertThat(comments).hasSizeGreaterThanOrEqualTo(2);
  }

  @Test
  @DisplayName("게시글의 댓글 개수 조회")
  void countByBoardIdTest() {
    CommentEntity comment1 = new CommentEntity();
    comment1.setBoardId(testBoardId);
    comment1.setAuthorId(testAuthorId);
    comment1.setContent("Comment 1");
    comment1.setStatus("ACTIVE");
    commentRepository.save(comment1);
    
    CommentEntity comment2 = new CommentEntity();
    comment2.setBoardId(testBoardId);
    comment2.setAuthorId(testAuthorId);
    comment2.setContent("Comment 2");
    comment2.setStatus("ACTIVE");
    commentRepository.save(comment2);
    
    long count = commentRepository.countByBoardId(testBoardId);
    
    assertThat(count).isGreaterThanOrEqualTo(2);
  }

  @Test
  @DisplayName("대댓글 개수 조회")
  void countByParentIdTest() {
    CommentEntity parent = new CommentEntity();
    parent.setBoardId(testBoardId);
    parent.setAuthorId(testAuthorId);
    parent.setContent("Parent");
    CommentEntity savedParent = commentRepository.save(parent);
    
    CommentEntity reply = new CommentEntity();
    reply.setBoardId(testBoardId);
    reply.setAuthorId(testAuthorId);
    reply.setContent("Reply");
    reply.setParentId(savedParent.getId());
    commentRepository.save(reply);
    
    long count = commentRepository.countByParentId(savedParent.getId());
    
    assertThat(count).isEqualTo(1);
  }
}
