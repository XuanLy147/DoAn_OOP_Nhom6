package main.service;

import java.util.*;

import main.model.*;
import main.service.Interface.ChucNang;
import main.util.*;

public final class QuanLyKho implements ChucNang<Kho> {

    private final String FILE_KHO = "QuanLyCuaHangSach/data/kho.txt";

    private List<Kho> dsKho;

    public QuanLyKho() {
        this.dsKho = new ArrayList<>();
        doctuFile();
    }

    public List<Kho> getDsKho() {
        return this.dsKho;
    }

    // Thêm kho
    @Override
    public void them(Kho obj) {
        if (themHopLe(obj)) {
            dsKho.add(obj);
        }
    }

    // thêm hợp lệ
    @Override
    public boolean themHopLe(Kho obj) {
        return obj != null && tim(obj.getMaKho()) == null;
    }

    // Sửa kho
    @Override
    public void sua(Kho obj) {
        Kho k = tim(obj.getMaKho());
        if (k != null) {
            k.setloaiKho(obj.getloaiKho());
            System.out.println("Đã cập nhật thông tin kho: " + obj.getloaiKho());
        } else {
            System.out.println("Không tìm thấy kho để sửa!");
        }
    }

    // Xoá kho
    @Override
    public void xoa(Kho obj) {
        if (xoaHopLe(obj)) {
            dsKho.removeIf(k -> k.getMaKho().equalsIgnoreCase(obj.getMaKho()));
            System.out.println("Đã xóa kho có mã: " + obj.getMaKho());
        } else {
            System.out.println("Không tìm thấy kho để xóa!");
        }
    }

    // Xóa hợp lệ
    @Override
    public boolean xoaHopLe(Kho obj) {
        return obj != null && tim(obj.getMaKho()) != null;
    }

    // Tìm kho theo mã
    @Override
    public Kho tim(String ma) {
        for (Kho k : dsKho) {
            if (k.getMaKho().equalsIgnoreCase(ma)) {
                return k;
            }
        }
        return null;
    }

    // Xuất toàn bộ danh sách
    @Override
    public void xuat() {
        System.out.println("\n===== DANH SÁCH KHO =====");
        if (dsKho.isEmpty()) {
            System.out.println("Chưa có kho nào!");
        } else {
            for (Kho k : dsKho) {
                System.out.println(k);
            }
        }
    }

    // Đọc dữ liệu từ file
    @Override
    public void doctuFile() {
        dsKho.clear();
        List<String> lines = FileHelper.docFile(FILE_KHO);
        for (String line : lines) {
            Kho k = Kho.fromString(line);
            if (k != null) {
                dsKho.add(k);
            }
        }
    }

    // Ghi dữ liệu vào file
    @Override
    public void ghivaoFile() {
        List<String> lines = new ArrayList<>();
        for (Kho k : dsKho) {
            lines.add(k.toString());
        }
        FileHelper.ghiFile(FILE_KHO, lines);
    }

    @Override
    public void thongKe() {
    }

}
