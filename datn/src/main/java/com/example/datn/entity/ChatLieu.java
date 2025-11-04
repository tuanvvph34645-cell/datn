package com.example.datn.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ChatLieu")
public class ChatLieu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ChatLieu")
    private Long id;

    @NotBlank(message = "Mã chất liệu không được để trống")
    @Column(name = "maChatLieu", nullable = false, unique = true)
    private String maChatLieu;

    @NotBlank(message = "Tên chất liệu không được để trống")
    @Column(name = "tenChatLieu", nullable = false)
    private String tenChatLieu;

    @Column(name = "trangThai", nullable = false)
    private Integer trangThai = 1;
}
