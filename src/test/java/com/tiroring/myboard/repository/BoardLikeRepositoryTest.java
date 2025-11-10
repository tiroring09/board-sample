package com.tiroring.myboard.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.tiroring.myboard.entity.BoardEntity;
import com.tiroring.myboard.entity.BoardLikeEntity;
import com.tiroring.myboard.entity.MemberEntity;

@DataJpaTest
public class BoardLikeRepositoryTest {

  @Autowired
  private BoardLikeRepository boardLikeRepository;
  
  @Autowired
  private BoardRepository boardRepository;
  
  @Autowired
  private MemberRepository memberRepository;
  
  private Long testBoardId;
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
    testBoardId = boardRepository.save(board).getId();
  }

  @Test
  @DisplayName("게시글 좋아요 등록")
  void saveTest() {
    BoardLikeEntity like = new BoardLikeEntity();
    like.setBoardId(testBoardId);
    like.setMemberId(testMemberId);
    like.setLikeType("LIKE");
    
    BoardLikeEntity saved = boardLikeRepository.save(like);
    
    assertThat(saved.getId()).isNotNull();
    assertThat(saved.getLikeType()).isEqualTo("LIKE");
  }

  @Test
  @DisplayName("게시글과 회원으로 좋아요 조회 (중복 체크)")
  void findByBoardIdAndMemberIdTest() {
    BoardLikeEntity like = new BoardLikeEntity();
    like.setBoardId(testBoardId);
    like.setMemberId(testMemberId);
    like.setLikeType("LIKE");
    boardLikeRepository.save(like);
    
    Optional<BoardLikeEntity> found = boardLikeRepository.findByBoardIdAndMemberId(testBoardId, testMemberId);
    
    assertThat(found).isPresent();
    assertThat(found.get().getLikeType()).isEqualTo("LIKE");
  }

  @Test
  @DisplayName("게시글별 좋아요 개수 조회")
  void countByBoardIdAndLikeTypeTest() {
    BoardLikeEntity like1 = new BoardLikeEntity();
    like1.setBoardId(testBoardId);
    like1.setMemberId(testMemberId);
    like1.setLikeType("LIKE");
    boardLikeRepository.save(like1);
    
    MemberEntity member2 = new MemberEntity();
    member2.setName("Member 2");
    Long member2Id = memberRepository.save(member2).getId();
    
    BoardLikeEntity like2 = new BoardLikeEntity();
    like2.setBoardId(testBoardId);
    like2.setMemberId(member2Id);
    like2.setLikeType("LIKE");
    boardLikeRepository.save(like2);
    
    long likeCount = boardLikeRepository.countByBoardIdAndLikeType(testBoardId, "LIKE");
    
    assertThat(likeCount).isEqualTo(2);
  }

  @Test
  @DisplayName("좋아요 개수 조회 (커스텀 쿼리)")
  void countLikesByBoardIdTest() {
    BoardLikeEntity like = new BoardLikeEntity();
    like.setBoardId(testBoardId);
    like.setMemberId(testMemberId);
    like.setLikeType("LIKE");
    boardLikeRepository.save(like);
    
    long count = boardLikeRepository.countLikesByBoardId(testBoardId);
    
    assertThat(count).isGreaterThanOrEqualTo(1);
  }

  @Test
  @DisplayName("싫어요 개수 조회 (커스텀 쿼리)")
  void countDislikesByBoardIdTest() {
    BoardLikeEntity dislike = new BoardLikeEntity();
    dislike.setBoardId(testBoardId);
    dislike.setMemberId(testMemberId);
    dislike.setLikeType("DISLIKE");
    boardLikeRepository.save(dislike);
    
    long count = boardLikeRepository.countDislikesByBoardId(testBoardId);
    
    assertThat(count).isGreaterThanOrEqualTo(1);
  }

  @Test
  @DisplayName("좋아요 존재 여부 확인")
  void existsByBoardIdAndMemberIdTest() {
    BoardLikeEntity like = new BoardLikeEntity();
    like.setBoardId(testBoardId);
    like.setMemberId(testMemberId);
    like.setLikeType("LIKE");
    boardLikeRepository.save(like);
    
    boolean exists = boardLikeRepository.existsByBoardIdAndMemberId(testBoardId, testMemberId);
    
    assertThat(exists).isTrue();
  }
}
