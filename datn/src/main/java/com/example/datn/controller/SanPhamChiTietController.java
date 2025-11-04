package com.example.datn.controller;

import com.example.datn.entity.*;
import com.example.datn.repository.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/quanlysanphamchitiet")
public class SanPhamChiTietController {

    @Autowired
    private SanPhamChiTietRepository spctRepo;

    @Autowired
    private SanPhamRepository sanPhamRepo;

    @Autowired
    private MauSacRepository mauSacRepo;

    @Autowired
    private KichThuocRepository kichThuocRepo;

    @Autowired
    private ChatLieuRepository chatLieuRepo;

    @Autowired
    private KhoaAoRepository khoaAoRepo;

    // 🟢 Hiển thị chi tiết của 1 sản phẩm
    @GetMapping("/{idSanPham}")
    public String listSPCT(@PathVariable("idSanPham") Long idSanPham, Model model) {
        SanPham sanPham = sanPhamRepo.findById(idSanPham).orElseThrow();
        List<SanPhamChiTiet> listSPCT = spctRepo.findBySanPham_Id(idSanPham);

        model.addAttribute("sanPham", sanPham);
        model.addAttribute("listSPCT", listSPCT);
        return "admin/quanlysanphamchitiet";
    }

    // 🟢 Form thêm chi tiết
    @GetMapping("/add-form/{idSanPham}")
    public String addForm(@PathVariable("idSanPham") Long idSanPham, Model model) {
        SanPhamChiTiet spct = new SanPhamChiTiet();
        spct.setSanPham(sanPhamRepo.findById(idSanPham).orElseThrow());

        model.addAttribute("spct", spct);
        model.addAttribute("mauSacList", mauSacRepo.findAll());
        model.addAttribute("kichThuocList", kichThuocRepo.findAll());
        model.addAttribute("chatLieuList", chatLieuRepo.findAll());
        model.addAttribute("khoaAoList", khoaAoRepo.findAll());
        return "admin/themsanphamchitiet";
    }

    // 🟢 Thêm chi tiết
    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("spct") SanPhamChiTiet spct,
                      BindingResult result,
                      RedirectAttributes redirect,
                      Model model) {

        if (result.hasErrors()) {
            model.addAttribute("mauSacList", mauSacRepo.findAll());
            model.addAttribute("kichThuocList", kichThuocRepo.findAll());
            model.addAttribute("chatLieuList", chatLieuRepo.findAll());
            model.addAttribute("khoaAoList", khoaAoRepo.findAll());
            return "admin/themsanphamchitiet";
        }

        spctRepo.save(spct);
        redirect.addFlashAttribute("successMessage", "✅ Thêm chi tiết sản phẩm thành công!");
        return "redirect:/quanlysanphamchitiet/" + spct.getSanPham().getId();
    }



    // 🟢 Form sửa
    @GetMapping("/edit-form/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {
        SanPhamChiTiet spct = spctRepo.findById(id).orElseThrow();
        model.addAttribute("spct", spct);
        model.addAttribute("mauSacList", mauSacRepo.findAll());
        model.addAttribute("kichThuocList", kichThuocRepo.findAll());
        model.addAttribute("chatLieuList", chatLieuRepo.findAll());
        model.addAttribute("khoaAoList", khoaAoRepo.findAll());
        return "admin/suasanphamchitiet";
    }

    // 🟢 Cập nhật chi tiết
    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @ModelAttribute("spct") SanPhamChiTiet spct,
                       Model model,
                       RedirectAttributes redirect) {

        // Validate cơ bản
        boolean hasError = false;
        StringBuilder errorMsg = new StringBuilder();

        if (spct.getMauSac() == null || spct.getMauSac().getId() == null) {
            errorMsg.append("• Vui lòng chọn màu sắc.<br>");
            hasError = true;
        }
        if (spct.getKichThuoc() == null || spct.getKichThuoc().getId() == null) {
            errorMsg.append("• Vui lòng chọn kích thước.<br>");
            hasError = true;
        }
        if (spct.getChatLieu() == null || spct.getChatLieu().getId() == null) {
            errorMsg.append("• Vui lòng chọn chất liệu.<br>");
            hasError = true;
        }
        if (spct.getKhoaAo() == null || spct.getKhoaAo().getId() == null) {
            errorMsg.append("• Vui lòng chọn khóa áo.<br>");
            hasError = true;
        }
        if (spct.getSoLuong() == null || spct.getSoLuong() <= 0) {
            errorMsg.append("• Số lượng phải lớn hơn 0.<br>");
            hasError = true;
        }
        if (spct.getDonGia() == null || spct.getDonGia() <= 0) {
            errorMsg.append("• Đơn giá phải lớn hơn 0.<br>");
            hasError = true;
        }

        // Nếu có lỗi → load lại form kèm dữ liệu cũ và thông báo lỗi
        if (hasError) {
            model.addAttribute("spct", spct);
            model.addAttribute("errorMessage", errorMsg.toString());
            model.addAttribute("mauSacList", mauSacRepo.findAll());
            model.addAttribute("kichThuocList", kichThuocRepo.findAll());
            model.addAttribute("chatLieuList", chatLieuRepo.findAll());
            model.addAttribute("khoaAoList", khoaAoRepo.findAll());
            return "admin/suasanphamchitiet";
        }

        // Nếu hợp lệ → cập nhật
        SanPhamChiTiet old = spctRepo.findById(id).orElseThrow();
        old.setSoLuong(spct.getSoLuong());
        old.setDonGia(spct.getDonGia());
        old.setTrangThai(spct.getTrangThai());
        old.setMauSac(spct.getMauSac());
        old.setKichThuoc(spct.getKichThuoc());
        old.setChatLieu(spct.getChatLieu());
        old.setKhoaAo(spct.getKhoaAo());

        spctRepo.save(old);
        redirect.addFlashAttribute("successMessage", "✏️ Cập nhật sản phẩm chi tiết thành công!");
        return "redirect:/quanlysanphamchitiet/" + old.getSanPham().getId();
    }


    // 🟢 Xóa chi tiết
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        SanPhamChiTiet spct = spctRepo.findById(id).orElseThrow();
        Long idSanPham = spct.getSanPham().getId();
        spctRepo.deleteById(id);
        redirect.addFlashAttribute("successMessage", "🗑️ Xóa chi tiết sản phẩm thành công!");
        return "redirect:/quanlysanphamchitiet/" + idSanPham;
    }
}
