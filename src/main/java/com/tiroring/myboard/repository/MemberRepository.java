package com.tiroring.myboard.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tiroring.myboard.entity.MemberEntity;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {
  
  // 기본 제공 메서드:
  // - findAll()
  // - findById(Long id)
  // - save(MemberEntity entity)
  // - deleteById(Long id)
  // - count()
  // - existsById(Long id)
  
  // Custom Query Methods
  List<MemberEntity> findByStatus(String status);
  
  Optional<MemberEntity> findByName(String name);
  
  List<MemberEntity> findByNameContaining(String keyword);
  
  boolean existsByName(String name);
}
