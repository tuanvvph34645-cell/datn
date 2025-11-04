package com.example.datn.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "ThuongHieu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ThuongHieu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ThuongHieu") // ✅ sửa
    private Long id;

    @Column(name = "TenThuongHieu", nullable = false)
    private String tenThuongHieu;

    @OneToMany(mappedBy = "thuongHieu")
    @JsonIgnore
    private List<SanPham> sanPhams;
}
