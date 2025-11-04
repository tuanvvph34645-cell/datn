package com.example.datn.controller;

import com.example.datn.entity.SanPham;
import com.example.datn.entity.ThuongHieu;
import com.example.datn.repository.SanPhamRepository;
import com.example.datn.repository.ThuongHieuRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/quanlysanpham")
public class SanPhamController {

    @Autowired
    private SanPhamRepository sanPhamRepository;

    @Autowired
    private ThuongHieuRepository thuongHieuRepository;

    // 🟢 1. Hiển thị danh sách sản phẩm
    @GetMapping
    public String listSanPham(Model model, @ModelAttribute("message") String message) {
        List<SanPham> list = sanPhamRepository.findAll();
        model.addAttribute("listSanPham", list);
        model.addAttribute("thuongHieuList", thuongHieuRepository.findAll());
        model.addAttribute("sanPham", new SanPham());
        if (message != null && !message.isEmpty()) {
            model.addAttribute("message", message);
        }
        return "admin/quanlysanpham";
    }

    // 🟢 2. Mở form thêm sản phẩm
    @GetMapping("/add-form")
    public String showAddForm(Model model) {
        model.addAttribute("sanPham", new SanPham());
        model.addAttribute("thuongHieuList", thuongHieuRepository.findAll());
        return "admin/themsanpham";
    }

    // 🟢 3. Thêm sản phẩm
    @PostMapping("/add")
    public String addSanPham(@Valid @ModelAttribute("sanPham") SanPham sp,
                             BindingResult result,
                             @RequestParam("file") MultipartFile file,
                             RedirectAttributes redirectAttributes,
                             Model model) throws IOException {

        if (result.hasErrors()) {
            model.addAttribute("thuongHieuList", thuongHieuRepository.findAll());
            return "admin/themsanpham";
        }

        if (!file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            // 🔧 Lưu ảnh trong thư mục /static
            File staticDir = new File(System.getProperty("user.dir") + "/static");
            if (!staticDir.exists()) {
                staticDir.mkdirs();
            }

            File dest = new File(staticDir, fileName);
            file.transferTo(dest);
            sp.setHinhAnh("/" + fileName);
        }

        // Gán lại thương hiệu
        if (sp.getThuongHieu() != null && sp.getThuongHieu().getId() != null) {
            ThuongHieu th = thuongHieuRepository.findById(sp.getThuongHieu().getId()).orElse(null);
            sp.setThuongHieu(th);
        }

        sanPhamRepository.save(sp);
        redirectAttributes.addFlashAttribute("message", "✅ Thêm sản phẩm thành công!");
        return "redirect:/quanlysanpham";
    }

    // 🟢 4. Mở form sửa sản phẩm
    @GetMapping("/edit-form/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        SanPham sp = sanPhamRepository.findById(id).orElseThrow();
        model.addAttribute("sanPham", sp);
        model.addAttribute("thuongHieuList", thuongHieuRepository.findAll());
        return "admin/suasanpham";
    }

    // 🟢 Sửa sản phẩm
    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @ModelAttribute SanPham sp,
                       @RequestParam("file") MultipartFile file,
                       RedirectAttributes redirectAttributes) throws IOException {

        SanPham old = sanPhamRepository.findById(id).orElseThrow();

        old.setTenSanPham(sp.getTenSanPham());
        old.setMaSanPham(sp.getMaSanPham());
        old.setMoTa(sp.getMoTa());
        old.setTrangThai(sp.getTrangThai());

        if (sp.getThuongHieu() != null && sp.getThuongHieu().getId() != null) {
            ThuongHieu th = thuongHieuRepository.findById(sp.getThuongHieu().getId()).orElse(null);
            old.setThuongHieu(th);
        }

        // Nếu có ảnh mới thì cập nhật
        if (!file.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            File staticDir = new File(System.getProperty("user.dir") + "/static");
            if (!staticDir.exists()) {
                staticDir.mkdirs();
            }
            File dest = new File(staticDir, fileName);
            file.transferTo(dest);
            old.setHinhAnh("/" + fileName);
        }

        sanPhamRepository.save(old);

        // ✅ Thêm dòng này
        redirectAttributes.addFlashAttribute("message", "✏️ Cập nhật sản phẩm thành công!");

        return "redirect:/quanlysanpham";
    }

    // 🟢 Xóa sản phẩm
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        sanPhamRepository.deleteById(id);

        // ✅ Thêm dòng này
        redirectAttributes.addFlashAttribute("message", "🗑️ Xóa sản phẩm thành công!");

        return "redirect:/quanlysanpham";
    }

}
