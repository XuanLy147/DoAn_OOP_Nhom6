package main.service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import main.model.ChiTietKho;

import main.model.Interface.ChucNang;

public class QuanLyKho implements ChucNang<ChiTietKho> {

    private List<ChiTietKho> danhSachKho = new ArrayList<>();
    private final String FILE_NAME = "kho.dat";

    // Thêm sản phẩm
    @Override
    public void them(ChiTietKho obj) {
        if (themHopLe(obj)) {
            danhSachKho.add(obj);
            System.out.println("Đã thêm sản phẩm vào kho: " + obj.getTenSP());
        } else {
            System.out.println("Sản phẩm đã tồn tại hoặc dữ liệu không hợp lệ!");
        }
    }

    // Sửa sản phẩm
    @Override
    public void sua(ChiTietKho obj) {
        ChiTietKho sp = tim(obj.getMaSP());
        if (sp != null) {
            sp.setTenSP(obj.getTenSP());
            sp.setSoLuong(obj.getSoLuong());
            sp.setNgayNhap(obj.getNgayNhap());
            sp.setLoaiSP(obj.getLoaiSP());
            System.out.println("Đã cập nhật thông tin sản phẩm: " + obj.getTenSP());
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
        } else {
            System.out.println("Không tìm thấy sản phẩm để xóa!");
        }
    }

    // Tìm sản phẩm theo mã
    @Override
    public ChiTietKho tim(String ma) {
        for (ChiTietKho s : danhSachKho) {
            if (s.getMaSP().equalsIgnoreCase(ma)) {
                return s;
            }
        }
        return null;
    }

    // Xuất toàn bộ danh sách
    @Override
    public void xuat() {
        System.out.println("\n===== DANH SÁCH SẢN PHẨM TRONG KHO =====");
        if (danhSachKho.isEmpty()) {
            System.out.println("Kho trống!");
        } else {
            for (ChiTietKho s : danhSachKho) {
                System.out.println(s);
            }
        }
    }

    // Thống kê dữ liệu
    @Override
    public void thongKe() {
        int tongSP = danhSachKho.size();
        int tongSoLuong = danhSachKho.stream().mapToInt(ChiTietKho::getSoLuong).sum();
        System.out.println("Tổng số loại sản phẩm: " + tongSP);
        System.out.println("Tổng số lượng tồn kho: " + tongSoLuong);
    }

    // Thêm hợp lệ
    @Override
    public boolean themHopLe(ChiTietKho obj) {
        return obj != null && tim(obj.getMaSP()) == null && obj.getSoLuong() > 0;
    }

    // Xóa hợp lệ
    @Override
    public boolean xoaHopLe(ChiTietKho obj) {
        return obj != null && tim(obj.getMaSP()) != null;
    }

    // Đọc dữ liệu từ file
    @Override
    public void doctuFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            danhSachKho = (List<ChiTietKho>) ois.readObject();
            System.out.println(" Đã đọc dữ liệu từ file!");
        } catch (Exception e) {
            System.out.println("Lỗi đọc file hoặc file trống!");
        }
    }

    // Ghi dữ liệu vào file
    @Override
    public void ghivaoFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(danhSachKho);
            System.out.println("Đã lưu dữ liệu vào file!");
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }
}
