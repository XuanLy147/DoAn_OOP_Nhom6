package main.service;

import java.util.*;

import main.model.*;
import main.service.Interface.ChucNang;
import main.util.FileHelper;

public final class QuanLyChiTietKho implements ChucNang<ChiTietKho> {

    private List<ChiTietKho> danhSachKho;
    private final String FILE_NAME = "QuanLyCuaHangSach/data/chitiet_kho.txt";

    public List<ChiTietKho> getDanhSachKho() {
        return this.danhSachKho;
    }

    public QuanLyChiTietKho() {
        danhSachKho = new ArrayList<>();
        doctuFile();
    }

    // Thêm sản phẩm
    @Override
    public void them(ChiTietKho obj) {
        if (themHopLe(obj)) {
            danhSachKho.add(obj);
        }
    }

    // thêm hợp lệ
    @Override
    public boolean themHopLe(ChiTietKho obj) {
        return obj != null && tim(obj.getMaSP()) == null && obj.getSoLuong() > 0;
    }

    // Sửa sản phẩm
    @Override
    public void sua(ChiTietKho obj) {
        ChiTietKho s = tim(obj.getMaSP());
        if (s != null) {
            s.setTenSP(obj.getTenSP());
            s.setSoLuong(obj.getSoLuong());
            System.out.println("Đã cập nhật thông tin sản phẩm: " + obj.getTenSP());
            ghivaoFile();
        } else {
            System.out.println("Không tìm thấy sản phẩm để sửa!");
        }
    }

    // Xóa sản phẩm
    @Override
    public void xoa(ChiTietKho obj) {
        if (xoaHopLe(obj)) {
            danhSachKho.removeIf(s -> s.getMaSP().equalsIgnoreCase(obj.getMaSP()));
            System.out.println("Đã xóa sản phẩm có mã: " + obj.getMaSP());
            ghivaoFile();
        } else {
            System.out.println("Không tìm thấy sản phẩm để xóa!");
        }
    }

    // Xóa hợp lệ
    @Override
    public boolean xoaHopLe(ChiTietKho obj) {
        return obj != null && tim(obj.getMaSP()) != null;
    }

    // Tìm sản phẩm theo mã
    @Override
    public ChiTietKho tim(String maSP) {
        for (ChiTietKho s : danhSachKho) {
            if (s.getMaSP().equalsIgnoreCase(maSP)) {
                return s;
            }
        }
        return null;
    }

    // Xuất toàn bộ danh sách
    @Override
    public void xuat() {
        System.out.printf("%-10s %-10s %-30s %-10s%n", "Mã Kho", "Mã SP", "Tên SP", "Số Lượng");
        System.out.println("---------------------------------------------------------------");
        for (ChiTietKho s : danhSachKho) {
            System.out.printf("%-10s %-10s %-30s %-10d%n", s.getMaKho(), s.getMaSP(), s.getTenSP(), s.getSoLuong());
        }
    }

    // Thống kê dữ liệu
    @Override
    public void thongKe() {
        int totalItems = danhSachKho.size();
        int totalQuantity = danhSachKho.stream().mapToInt(ChiTietKho::getSoLuong).sum();

        System.out.println("Thống kê kho hàng:");
        System.out.println("Tổng số sản phẩm: " + totalItems);
        System.out.println("Tổng số lượng tồn kho: " + totalQuantity);
    }

    // Đọc dữ liệu từ file
    @Override
    public void doctuFile() {
        danhSachKho.clear();
        List<String> lines = FileHelper.docFile(FILE_NAME);
        for (String line : lines) {
            ChiTietKho sp = ChiTietKho.fromString(line);
            if (sp != null) {
                danhSachKho.add(sp);
            }
        }
    }

    // Ghi dữ liệu vào file
    @Override
    public void ghivaoFile() {
        List<String> lines = new ArrayList<>();
        for (ChiTietKho sp : danhSachKho) {
            lines.add(sp.toString());
        }
        FileHelper.ghiFile(FILE_NAME, lines);
    }

    // Thay đổi số lượng tồn kho
    public boolean thaydoiTonKho(String maSP, int thayDoi) {
        ChiTietKho sp = tim(maSP);
        if (sp == null) {
            System.out.println("Sản phẩm không tồn tại!");
            return false;
        }

        int soLuongMoi = sp.getSoLuong() + thayDoi;

        if (soLuongMoi < 0) {
            System.out.println("Không thể giảm số lượng. Tồn kho hiện tại: " + sp.getSoLuong());
            return false;
        }

        sp.setSoLuong(soLuongMoi);
        return true;
    }

    // Kiểm tra tồn kho
    public int kiemTraTonKho(String maSP) {
        ChiTietKho sp = tim(maSP);
        if (sp == null) {
            return -36; // không tìm thấy
        }
        return sp.getSoLuong();
    }

}
