package com.example.datn.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "SanPham", uniqueConstraints = @UniqueConstraint(columnNames = "MaSanPham"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class SanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_SanPham") // ✅ sửa lại đúng cột
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_ThuongHieu", nullable = false)
    private ThuongHieu thuongHieu;

    @Column(name = "MaSanPham", nullable = false)
    @NotBlank(message = "Mã sản phẩm không được để trống")
    private String maSanPham;

    @Column(name = "TenSanPham", nullable = false)
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String tenSanPham;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    @Size(max = 500, message = "Mô tả không được vượt quá 500 ký tự")
    private String moTa;


    private Boolean trangThai = true;

    private String hinhAnh;

    @OneToMany(mappedBy = "sanPham", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<SanPhamChiTiet> chiTietList = new ArrayList<>();
}
