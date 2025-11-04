package com.example.datn.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "KichThuoc")
public class KichThuoc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_KichThuoc")
    private Long id;

    @NotBlank(message = "Mã kích thước không được để trống")
    @Column(name = "maKichThuoc", nullable = false, unique = true)
    private String maKichThuoc;

    @NotBlank(message = "Tên kích thước không được để trống")
    @Column(name = "tenKichThuoc", nullable = false)
    private String tenKichThuoc;

    @Column(name = "trangThai", nullable = false)
    private Integer trangThai = 1;
}
