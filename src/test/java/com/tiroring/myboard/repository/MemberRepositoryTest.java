package com.tiroring.myboard.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.tiroring.myboard.entity.MemberEntity;

@DataJpaTest
public class MemberRepositoryTest {

  @Autowired
  private MemberRepository repository;

  @Test
  @DisplayName("회원 등록 및 조회")
  void saveAndFindTest() {
    MemberEntity member = new MemberEntity();
    member.setName("Test User");
    member.setStatus("ACTIVE");
    
    MemberEntity saved = repository.save(member);
    
    assertThat(saved.getId()).isNotNull();
    assertThat(saved.getName()).isEqualTo("Test User");
    assertThat(saved.getCreatedAt()).isNotNull();
  }

  @Test
  @DisplayName("ID로 회원 조회")
  void findByIdTest() {
    MemberEntity member = new MemberEntity();
    member.setName("John Doe");
    member.setStatus("ACTIVE");
    MemberEntity saved = repository.save(member);
    
    Optional<MemberEntity> found = repository.findById(saved.getId());
    
    assertThat(found).isPresent();
    assertThat(found.get().getName()).isEqualTo("John Doe");
  }

  @Test
  @DisplayName("전체 회원 조회")
  void findAllTest() {
    MemberEntity member1 = new MemberEntity();
    member1.setName("User 1");
    member1.setStatus("ACTIVE");
    repository.save(member1);
    
    MemberEntity member2 = new MemberEntity();
    member2.setName("User 2");
    member2.setStatus("ACTIVE");
    repository.save(member2);
    
    List<MemberEntity> members = repository.findAll();
    
    assertThat(members).hasSizeGreaterThanOrEqualTo(2);
  }

  @Test
  @DisplayName("회원 정보 수정")
  void updateTest() {
    MemberEntity member = new MemberEntity();
    member.setName("Original Name");
    member.setStatus("ACTIVE");
    MemberEntity saved = repository.save(member);
    
    saved.setName("Updated Name");
    saved.setStatus("INACTIVE");
    MemberEntity updated = repository.save(saved);
    
    assertThat(updated.getName()).isEqualTo("Updated Name");
    assertThat(updated.getStatus()).isEqualTo("INACTIVE");
    assertThat(updated.getUpdatedAt()).isNotNull();
  }

  @Test
  @DisplayName("회원 삭제")
  void deleteTest() {
    MemberEntity member = new MemberEntity();
    member.setName("To Delete");
    MemberEntity saved = repository.save(member);
    
    repository.deleteById(saved.getId());
    
    Optional<MemberEntity> deleted = repository.findById(saved.getId());
    assertThat(deleted).isEmpty();
  }

  @Test
  @DisplayName("상태로 회원 조회")
  void findByStatusTest() {
    MemberEntity member1 = new MemberEntity();
    member1.setName("Active User");
    member1.setStatus("ACTIVE");
    repository.save(member1);
    
    MemberEntity member2 = new MemberEntity();
    member2.setName("Inactive User");
    member2.setStatus("INACTIVE");
    repository.save(member2);
    
    List<MemberEntity> activeMembers = repository.findByStatus("ACTIVE");
    
    assertThat(activeMembers).isNotEmpty();
    assertThat(activeMembers).allMatch(m -> m.getStatus().equals("ACTIVE"));
  }

  @Test
  @DisplayName("이름으로 회원 조회")
  void findByNameTest() {
    MemberEntity member = new MemberEntity();
    member.setName("Unique Name");
    member.setStatus("ACTIVE");
    repository.save(member);
    
    Optional<MemberEntity> found = repository.findByName("Unique Name");
    
    assertThat(found).isPresent();
    assertThat(found.get().getName()).isEqualTo("Unique Name");
  }

  @Test
  @DisplayName("이름 포함 검색")
  void findByNameContainingTest() {
    MemberEntity member1 = new MemberEntity();
    member1.setName("John Smith");
    repository.save(member1);
    
    MemberEntity member2 = new MemberEntity();
    member2.setName("Jane Smith");
    repository.save(member2);
    
    List<MemberEntity> smiths = repository.findByNameContaining("Smith");
    
    assertThat(smiths).hasSizeGreaterThanOrEqualTo(2);
  }

  @Test
  @DisplayName("이름 존재 여부 확인")
  void existsByNameTest() {
    MemberEntity member = new MemberEntity();
    member.setName("Existing User");
    repository.save(member);
    
    boolean exists = repository.existsByName("Existing User");
    boolean notExists = repository.existsByName("Non Existing User");
    
    assertThat(exists).isTrue();
    assertThat(notExists).isFalse();
  }
}
