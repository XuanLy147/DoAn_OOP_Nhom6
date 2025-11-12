package main.service;

import java.io.*;
import java.util.*;
import main.model.ChiTietSP;
import main.model.Interface.ChucNang;

public class QuanLySanPham implements ChucNang<ChiTietSP> {

    private List<ChiTietSP> danhSach = new ArrayList<>();
    private final String FILE_NAME = "sanpham.txt";

   
    //  Các chức năng CRUD
   

    @Override
    public void them(ChiTietSP sp) {
        if (themHopLe(sp)) {
            danhSach.add(sp);
            System.out.println(" Thêm sản phẩm thành công!");
        } else {
            System.out.println(" Sản phẩm đã tồn tại, không thể thêm!");
        }
    }

    @Override
    public void sua(ChiTietSP sp) {
        ChiTietSP old = tim(sp.getMaSP());
        if (old != null) {
            old.setTenSP(sp.getTenSP());
            old.setLoaiSP(sp.getLoaiSP());
            old.setGiaBan(sp.getGiaBan());
            old.setNamXuatBan(sp.getNamXuatBan());
            old.setNhaXuatBan(sp.getNhaXuatBan());
            System.out.println(" Sửa thành công!");
        } else {
            System.out.println(" Không tìm thấy sản phẩm!");
        }
    }

    @Override
    public void xoa(ChiTietSP sp) {
        if (xoaHopLe(sp)) {
            danhSach.remove(sp);
            System.out.println(" Xóa thành công!");
        } else {
            System.out.println(" Không thể xóa (không tồn tại)!");
        }
    }

    @Override
    public ChiTietSP tim(String ma) {
        for (ChiTietSP sp : danhSach) {
            if (sp.getMaSP().equalsIgnoreCase(ma)) {
                return sp;
            }
        }
        return null;
    }

    @Override
    public void xuat() {
        if (danhSach.isEmpty()) {
            System.out.println(" Danh sách rỗng!");
            return;
        }
        System.out.println("===== DANH SÁCH SẢN PHẨM =====");
        for (ChiTietSP sp : danhSach) {
            sp.xuat();
        }
    }

    @Override
    public void thongKe() {
        double tong = 0;
        for (ChiTietSP sp : danhSach) {
            tong += sp.getGiaBan();
        }
        System.out.printf("Tổng số sản phẩm: %d | Tổng giá trị: %.2f%n", danhSach.size(), tong);
    }

    @Override
    public boolean themHopLe(ChiTietSP sp) {
        return tim(sp.getMaSP()) == null;
    }

    @Override
    public boolean xoaHopLe(ChiTietSP sp) {
        return danhSach.contains(sp);
    }

    //  Xử lý file

    @Override
    public void doctuFile() {
        danhSach.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] arr = line.split(",");
                if (arr.length == 6) {
                    ChiTietSP sp = new ChiTietSP(
                            arr[0],
                            arr[1],
                            arr[2],
                            Double.parseDouble(arr[3]),
                            Integer.parseInt(arr[4]),
                            arr[5]);
                    danhSach.add(sp);
                }
            }
            System.out.println("Đọc dữ liệu từ file thành công!");
        } catch (IOException e) {
            System.out.println(" Không tìm thấy file, tạo mới khi ghi.");
        }
    }

    @Override
    public void ghivaoFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (ChiTietSP sp : danhSach) {
                pw.println(sp.toDataString());
            }
            System.out.println(" Ghi dữ liệu vào file thành công!");
        } catch (IOException e) {
            System.out.println(" Lỗi ghi file: " + e.getMessage());
        }
    }
}
