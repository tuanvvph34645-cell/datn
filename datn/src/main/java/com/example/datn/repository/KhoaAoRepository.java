package com.example.datn.repository;


import com.example.datn.entity.KhoaAo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KhoaAoRepository extends JpaRepository<KhoaAo, Long> {
    boolean existsByMaKhoaAo(String maKhoaAo);
}
