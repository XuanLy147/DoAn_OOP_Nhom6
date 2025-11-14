package main.service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import main.model.*;
import main.service.Interface.ChucNang;
import main.util.*;

public final class QuanLyKho implements ChucNang<Kho> {

    private final String FILE_KHO = "kho.txt";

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

    // ghi dữ liệu vào file
    @Override
    public void ghivaoFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_KHO))) {
            oos.writeObject(dsKho);
            System.out.println(" Đã ghi dữ liệu vào file!");
        } catch (IOException e) {
            System.out.println("Lỗi ghi file!");
        }
    }

    // đọc dữ liệu từ file
    @Override
    public void doctuFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_KHO))) {
            dsKho = (List<Kho>) ois.readObject();
            System.out.println(" Đã đọc dữ liệu từ file!");
        } catch (FileNotFoundException e) {
            System.out.println("File không tồn tại, sẽ tạo file mới khi ghi dữ liệu.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Lỗi đọc file!");
        }
    }

    @Override
    public void thongKe() {
    }

}
