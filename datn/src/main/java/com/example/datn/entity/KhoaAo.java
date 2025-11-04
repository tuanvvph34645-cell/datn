package com.example.datn.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "KhoaAo")
public class KhoaAo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_KhoaAo")
    private Long id;

    @NotBlank(message = "Mã khóa áo không được để trống")
    @Column(name = "maKhoaAo", nullable = false, unique = true)
    private String maKhoaAo;

    @NotBlank(message = "Tên khóa áo không được để trống")
    @Column(name = "tenKhoaAo", nullable = false)
    private String tenKhoaAo;

    @Column(name = "trangThai", nullable = false)
    private Integer trangThai = 1;
}
