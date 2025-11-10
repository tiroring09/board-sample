package com.tiroring.myboard.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.tiroring.myboard.entity.BoardEntity;
import com.tiroring.myboard.entity.CommentEntity;
import com.tiroring.myboard.entity.CommentLikeEntity;
import com.tiroring.myboard.entity.MemberEntity;

@DataJpaTest
public class CommentLikeRepositoryTest {

  @Autowired
  private CommentLikeRepository commentLikeRepository;
  
  @Autowired
  private CommentRepository commentRepository;
  
  @Autowired
  private BoardRepository boardRepository;
  
  @Autowired
  private MemberRepository memberRepository;
  
  private Long testCommentId;
  private Long testMemberId;

  @BeforeEach
  void setUp() {
    MemberEntity member = new MemberEntity();
    member.setName("Test Member");
    testMemberId = memberRepository.save(member).getId();
    
    BoardEntity board = new BoardEntity();
    board.setTitle("Test Board");
    board.setContent("Test Content");
    board.setAuthorId(testMemberId);
    Long boardId = boardRepository.save(board).getId();
    
    CommentEntity comment = new CommentEntity();
    comment.setBoardId(boardId);
    comment.setAuthorId(testMemberId);
    comment.setContent("Test Comment");
    testCommentId = commentRepository.save(comment).getId();
  }

  @Test
  @DisplayName("댓글 좋아요 등록")
  void saveTest() {
    CommentLikeEntity like = new CommentLikeEntity();
    like.setCommentId(testCommentId);
    like.setMemberId(testMemberId);
    like.setLikeType("LIKE");
    
    CommentLikeEntity saved = commentLikeRepository.save(like);
    
    assertThat(saved.getId()).isNotNull();
    assertThat(saved.getLikeType()).isEqualTo("LIKE");
  }

  @Test
  @DisplayName("댓글과 회원으로 좋아요 조회 (중복 체크)")
  void findByCommentIdAndMemberIdTest() {
    CommentLikeEntity like = new CommentLikeEntity();
    like.setCommentId(testCommentId);
    like.setMemberId(testMemberId);
    like.setLikeType("LIKE");
    commentLikeRepository.save(like);
    
    Optional<CommentLikeEntity> found = commentLikeRepository.findByCommentIdAndMemberId(testCommentId, testMemberId);
    
    assertThat(found).isPresent();
    assertThat(found.get().getLikeType()).isEqualTo("LIKE");
  }

  @Test
  @DisplayName("댓글별 좋아요 개수 조회")
  void countByCommentIdAndLikeTypeTest() {
    CommentLikeEntity like1 = new CommentLikeEntity();
    like1.setCommentId(testCommentId);
    like1.setMemberId(testMemberId);
    like1.setLikeType("LIKE");
    commentLikeRepository.save(like1);
    
    MemberEntity member2 = new MemberEntity();
    member2.setName("Member 2");
    Long member2Id = memberRepository.save(member2).getId();
    
    CommentLikeEntity like2 = new CommentLikeEntity();
    like2.setCommentId(testCommentId);
    like2.setMemberId(member2Id);
    like2.setLikeType("LIKE");
    commentLikeRepository.save(like2);
    
    long likeCount = commentLikeRepository.countByCommentIdAndLikeType(testCommentId, "LIKE");
    
    assertThat(likeCount).isEqualTo(2);
  }

  @Test
  @DisplayName("좋아요 개수 조회 (커스텀 쿼리)")
  void countLikesByCommentIdTest() {
    CommentLikeEntity like = new CommentLikeEntity();
    like.setCommentId(testCommentId);
    like.setMemberId(testMemberId);
    like.setLikeType("LIKE");
    commentLikeRepository.save(like);
    
    long count = commentLikeRepository.countLikesByCommentId(testCommentId);
    
    assertThat(count).isGreaterThanOrEqualTo(1);
  }

  @Test
  @DisplayName("싫어요 개수 조회 (커스텀 쿼리)")
  void countDislikesByCommentIdTest() {
    CommentLikeEntity dislike = new CommentLikeEntity();
    dislike.setCommentId(testCommentId);
    dislike.setMemberId(testMemberId);
    dislike.setLikeType("DISLIKE");
    commentLikeRepository.save(dislike);
    
    long count = commentLikeRepository.countDislikesByCommentId(testCommentId);
    
    assertThat(count).isGreaterThanOrEqualTo(1);
  }

  @Test
  @DisplayName("좋아요 존재 여부 확인")
  void existsByCommentIdAndMemberIdTest() {
    CommentLikeEntity like = new CommentLikeEntity();
    like.setCommentId(testCommentId);
    like.setMemberId(testMemberId);
    like.setLikeType("LIKE");
    commentLikeRepository.save(like);
    
    boolean exists = commentLikeRepository.existsByCommentIdAndMemberId(testCommentId, testMemberId);
    
    assertThat(exists).isTrue();
  }
}
