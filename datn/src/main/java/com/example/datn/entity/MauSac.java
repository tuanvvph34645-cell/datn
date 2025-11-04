package com.example.datn.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "MauSac")
public class MauSac {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_MauSac")
    private Long id;

    @NotBlank(message = "Mã màu sắc không được để trống")
    @Column(name = "maMauSac", nullable = false, unique = true)
    private String maMauSac;

    @NotBlank(message = "Tên màu sắc không được để trống")
    @Column(name = "tenMauSac", nullable = false)
    private String tenMauSac;

    @Column(name = "trangThai", nullable = false)
    private Integer trangThai = 1; // 1 = hoạt động, 0 = ngưng
}
