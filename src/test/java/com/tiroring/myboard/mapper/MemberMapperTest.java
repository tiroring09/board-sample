package com.tiroring.myboard.mapper;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.tiroring.myboard.model.Member;

@SpringBootTest
@Transactional
public class MemberMapperTest {

  @Autowired
  private MemberMapper mapper;

  @Test
  @DisplayName("전체 회원 조회")
  void findAllTest() {
    List<Member> members = mapper.findAll();

    assertThat(members).isNotEmpty();
    System.out.println("Total members: " + members.size());
    members.forEach(System.out::println);
  }

  @Test
  @DisplayName("ID로 회원 조회")
  void findByIdTest() {
    Optional<Member> member = mapper.findById(1L);
    
    assertThat(member).isPresent();
    System.out.println(member.get());
  }

  @Test
  @DisplayName("회원 등록")
  void insertTest() {
    Member member = new Member();
    member.setName("New Member");
    member.setStatus("ACTIVE");
    
    int result = mapper.insert(member);
    
    assertThat(result).isEqualTo(1);
    assertThat(member.getId()).isNotNull();
    System.out.println("Inserted member: " + member);
  }

  @Test
  @DisplayName("회원 정보 수정")
  void updateTest() {
    String newName = "Updated Name";

    Member member = mapper.findById(1L).get();
    member.setName(newName);

    int result = mapper.update(member);
    
    assertThat(result).isEqualTo(1);
    Member updated = mapper.findById(1L).get();
    assertThat(updated.getName()).isEqualTo(newName);
    System.out.println("Updated member: " + updated);
  }

  @Test
  @DisplayName("회원 삭제")
  void deleteTest() {
    int beforeCount = mapper.findAll().size();
    
    int result = mapper.delete(5L);
    
    assertThat(result).isEqualTo(1);
    int afterCount = mapper.findAll().size();
    assertThat(afterCount).isEqualTo(beforeCount - 1);
    
    Optional<Member> deleted = mapper.findById(5L);
    assertThat(deleted).isEmpty();
    System.out.println("Delete result: " + result);
  }
}
