package com.example.datn.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "SanPhamChiTiet")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SanPhamChiTiet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_SanPhamChiTiet") // ✅ sửa
    private Long id;

    @NotNull(message = "Vui lòng chọn sản phẩm")
    @ManyToOne
    @JoinColumn(name = "id_SanPham", nullable = false)
    private SanPham sanPham;

    @NotNull(message = "Vui lòng chọn màu sắc")
    @ManyToOne
    @JoinColumn(name = "id_MauSac", nullable = false)
    private MauSac mauSac;

    @NotNull(message = "Vui lòng chọn kích thước")
    @ManyToOne
    @JoinColumn(name = "id_KichThuoc", nullable = false)
    private KichThuoc kichThuoc;

    @NotNull(message = "Vui lòng chọn chất liệu")
    @ManyToOne
    @JoinColumn(name = "id_ChatLieu", nullable = false)
    private ChatLieu chatLieu;

    @NotNull(message = "Vui lòng chọn khóa áo")
    @ManyToOne
    @JoinColumn(name = "id_KhoaAo", nullable = false)
    private KhoaAo khoaAo;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải lớn hơn 0")
    private Integer soLuong;

    @NotNull(message = "Đơn giá không được để trống")
    @DecimalMin(value = "1.0", message = "Đơn giá phải lớn hơn 0")
    private Double donGia;

    private Boolean trangThai = true;
}
