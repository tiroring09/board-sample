package com.tiroring.myboard.mapper;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.tiroring.myboard.model.Member;

@Mapper
public interface MemberMapper {

  @Select("SELECT * FROM member")
  public List<Member> findAll();

  public Optional<Member> findById(Long id);

  public int insert(Member member);

  public int update(Member member);

  @Delete("DELETE FROM member WHERE id = #{id}")
  public int delete(Long id);
}
