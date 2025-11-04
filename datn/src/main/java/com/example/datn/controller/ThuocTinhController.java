package com.example.datn.controller;

import com.example.datn.entity.*;
import com.example.datn.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/quanlydanhmuc")
public class ThuocTinhController {

    @Autowired
    private MauSacRepository mauSacRepo;
    @Autowired
    private KichThuocRepository kichThuocRepo;
    @Autowired
    private ChatLieuRepository chatLieuRepo;
    @Autowired
    private KhoaAoRepository khoaAoRepo;

    // 🟢 Hiển thị danh sách theo loại thuộc tính
    @GetMapping
    public String view(@RequestParam(defaultValue = "mausac") String type,
                       Model model) {

        switch (type) {
            case "kichthuoc":
                model.addAttribute("list", kichThuocRepo.findAll());
                break;
            case "chatlieu":
                model.addAttribute("list", chatLieuRepo.findAll());
                break;
            case "khoaao":
                model.addAttribute("list", khoaAoRepo.findAll());
                break;
            default:
                model.addAttribute("list", mauSacRepo.findAll());
        }

        model.addAttribute("type", type);
        // Không cần nhận message ở đây, Spring tự thêm vào model
        return "quanlydanhmuc";
    }


    // 🟢 Hiển thị form thêm
    @GetMapping("/addform")
    public String showAddForm(@RequestParam String type, Model model) {
        model.addAttribute("type", type);
        return "addform";
    }

    // 🟢 Thêm mới
    @PostMapping("/add/{type}")
    public String add(@PathVariable String type,
                      @RequestParam String ma,
                      @RequestParam String ten,
                      @RequestParam int trangThai,
                      RedirectAttributes redirect) {

        // Validate dữ liệu trống
        if (ma.isBlank() || ten.isBlank()) {
            redirect.addFlashAttribute("message", "❌ Mã và tên không được để trống!");
            return "redirect:/quanlydanhmuc?type=" + type;
        }

        switch (type) {
            case "kichthuoc":
                if (kichThuocRepo.existsByMaKichThuoc(ma)) {
                    redirect.addFlashAttribute("message", "⚠️ Mã kích thước đã tồn tại!");
                } else {
                    KichThuoc kt = new KichThuoc();
                    kt.setMaKichThuoc(ma);
                    kt.setTenKichThuoc(ten);
                    kt.setTrangThai(trangThai);
                    kichThuocRepo.save(kt);
                    redirect.addFlashAttribute("message", "✅ Thêm mới kích thước thành công!");
                }
                break;

            case "chatlieu":
                if (chatLieuRepo.existsByMaChatLieu(ma)) {
                    redirect.addFlashAttribute("message", "⚠️ Mã chất liệu đã tồn tại!");
                } else {
                    ChatLieu cl = new ChatLieu();
                    cl.setMaChatLieu(ma);
                    cl.setTenChatLieu(ten);
                    cl.setTrangThai(trangThai);
                    chatLieuRepo.save(cl);
                    redirect.addFlashAttribute("message", "✅ Thêm mới chất liệu thành công!");
                }
                break;

            case "khoaao":
                if (khoaAoRepo.existsByMaKhoaAo(ma)) {
                    redirect.addFlashAttribute("message", "⚠️ Mã khóa áo đã tồn tại!");
                } else {
                    KhoaAo ka = new KhoaAo();
                    ka.setMaKhoaAo(ma);
                    ka.setTenKhoaAo(ten);
                    ka.setTrangThai(trangThai);
                    khoaAoRepo.save(ka);
                    redirect.addFlashAttribute("message", "✅ Thêm mới khóa áo thành công!");
                }
                break;

            default:
                if (mauSacRepo.existsByMaMauSac(ma)) {
                    redirect.addFlashAttribute("message", "⚠️ Mã màu sắc đã tồn tại!");
                } else {
                    MauSac ms = new MauSac();
                    ms.setMaMauSac(ma);
                    ms.setTenMauSac(ten);
                    ms.setTrangThai(trangThai);
                    mauSacRepo.save(ms);
                    redirect.addFlashAttribute("message", "✅ Thêm mới màu sắc thành công!");
                }
        }
        return "redirect:/quanlydanhmuc?type=" + type;
    }

    // 🟣 Hiển thị form sửa
    @GetMapping("/editform/{type}/{id}")
    public String showEditForm(@PathVariable String type,
                               @PathVariable Long id,
                               Model model) {

        Object item;
        switch (type) {
            case "kichthuoc":
                item = kichThuocRepo.findById(id).orElse(null);
                break;
            case "chatlieu":
                item = chatLieuRepo.findById(id).orElse(null);
                break;
            case "khoaao":
                item = khoaAoRepo.findById(id).orElse(null);
                break;
            default:
                item = mauSacRepo.findById(id).orElse(null);
        }

        model.addAttribute("type", type);
        model.addAttribute("item", item);
        return "editform";
    }

    // 🟣 Cập nhật
    @PostMapping("/update/{type}/{id}")
    public String update(@PathVariable String type,
                         @PathVariable Long id,
                         @RequestParam String ma,
                         @RequestParam String ten,
                         @RequestParam int trangThai,
                         RedirectAttributes redirect) {

        if (ma.isBlank() || ten.isBlank()) {
            redirect.addFlashAttribute("message", "❌ Mã và tên không được để trống!");
            return "redirect:/quanlydanhmuc/editform/" + type + "/" + id;
        }

        switch (type) {
            case "kichthuoc":
                KichThuoc kt = kichThuocRepo.findById(id).orElse(null);
                if (kt != null) {
                    kt.setMaKichThuoc(ma);
                    kt.setTenKichThuoc(ten);
                    kt.setTrangThai(trangThai);
                    kichThuocRepo.save(kt);
                }
                redirect.addFlashAttribute("message", "✅ Cập nhật kích thước thành công!");
                break;

            case "chatlieu":
                ChatLieu cl = chatLieuRepo.findById(id).orElse(null);
                if (cl != null) {
                    cl.setMaChatLieu(ma);
                    cl.setTenChatLieu(ten);
                    cl.setTrangThai(trangThai);
                    chatLieuRepo.save(cl);
                }
                redirect.addFlashAttribute("message", "✅ Cập nhật chất liệu thành công!");
                break;

            case "khoaao":
                KhoaAo ka = khoaAoRepo.findById(id).orElse(null);
                if (ka != null) {
                    ka.setMaKhoaAo(ma);
                    ka.setTenKhoaAo(ten);
                    ka.setTrangThai(trangThai);
                    khoaAoRepo.save(ka);
                }
                redirect.addFlashAttribute("message", "✅ Cập nhật khóa áo thành công!");
                break;

            default:
                MauSac ms = mauSacRepo.findById(id).orElse(null);
                if (ms != null) {
                    ms.setMaMauSac(ma);
                    ms.setTenMauSac(ten);
                    ms.setTrangThai(trangThai);
                    mauSacRepo.save(ms);
                }
                redirect.addFlashAttribute("message", "✅ Cập nhật màu sắc thành công!");
        }

        return "redirect:/quanlydanhmuc?type=" + type;
    }

    // 🔴 Xóa
    @GetMapping("/delete/{type}/{id}")
    public String delete(@PathVariable String type, @PathVariable Long id, RedirectAttributes redirect) {
        try {
            switch (type) {
                case "kichthuoc":
                    kichThuocRepo.deleteById(id);
                    redirect.addFlashAttribute("message", "🗑️ Xóa kích thước thành công!");
                    break;
                case "chatlieu":
                    chatLieuRepo.deleteById(id);
                    redirect.addFlashAttribute("message", "🗑️ Xóa chất liệu thành công!");
                    break;
                case "khoaao":
                    khoaAoRepo.deleteById(id);
                    redirect.addFlashAttribute("message", "🗑️ Xóa khóa áo thành công!");
                    break;
                default:
                    mauSacRepo.deleteById(id);
                    redirect.addFlashAttribute("message", "🗑️ Xóa màu sắc thành công!");
            }
        } catch (Exception e) {
            redirect.addFlashAttribute("message", "⚠️ Không thể xóa vì đang được sử dụng!");
        }
        return "redirect:/quanlydanhmuc?type=" + type;
    }
}
