package main.service;

import java.io.*;
import java.util.*;
import main.model.SanPham;
import main.service.Interface.ChucNang;

public class QuanLySanPham implements ChucNang<SanPham> {

    private List<SanPham> dsSanPham;
    private final String FILE_NAME = "QuanLyCuaHangSach/data/sanpham.txt";

    public QuanLySanPham() {
        dsSanPham = new ArrayList<>();
        doctuFile();
    }
    // THÊM SẢN PHẨM
    
    @Override
    public void them(SanPham sp) {
        if (themHopLe(sp)) {
            dsSanPham.add(sp);
            System.out.println(" Thêm sản phẩm thành công!");
        } else {
            System.out.println(" Mã sản phẩm đã tồn tại, không thể thêm!");
        }
    }

    
    // SỬA SẢN PHẨM
    
    @Override
    public void sua(SanPham spMoi) {
        SanPham spCu = tim(spMoi.getMaSP());
        if (spCu != null) {
            spCu.setTenSP(spMoi.getTenSP());
            spCu.setGia(spMoi.getGia());
            System.out.println(" Sửa sản phẩm thành công!");
        } else {
            System.out.println(" Không tìm thấy sản phẩm để sửa!");
        }
    }

    
    // XÓA SẢN PHẨM
    
    @Override
    public void xoa(SanPham sp) {
        if (xoaHopLe(sp)) {
            dsSanPham.remove(sp);
            System.out.println(" Xóa sản phẩm thành công!");
        } else {
            System.out.println(" Không thể xóa, sản phẩm không tồn tại!");
        }
    }

    
    // TÌM SẢN PHẨM THEO MÃ
    
    @Override
    public SanPham tim(String ma) {
        for (SanPham sp : dsSanPham) {
            if (sp.getMaSP().equals(ma)) {
                return sp;
            }
        }
        return null;
    }

    
    // XUẤT DANH SÁCH
    
    @Override
    public void xuat() {
        if (dsSanPham.isEmpty()) {
            System.out.println(" Danh sách sản phẩm trống!");
            return;
        }
        System.out.println("===== DANH SÁCH SẢN PHẨM =====");
        for (SanPham sp : dsSanPham) {
            System.out.println(sp);
        }
    }

    
    // THỐNG KÊ
    
    @Override
    public void thongKe() {
    }

    
    // KIỂM TRA HỢP LỆ
    
    @Override
    public boolean themHopLe(SanPham sp) {
        return tim(sp.getMaSP()) == null;
    }

    @Override
    public boolean xoaHopLe(SanPham sp) {
        return tim(sp.getMaSP()) != null;
    }    
    // ĐỌC FILE
    
    @Override
    public void doctuFile() {
        dsSanPham.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4) {
                    String loai = parts[0].trim();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    double gia = Double.parseDouble(parts[3].trim());
                    dsSanPham.add(new SanPham(loai , ma, ten, gia));
                }
            }
            System.out.println(" Đọc dữ liệu từ file thành công!");
        } catch (IOException e) {
            System.out.println(" Không tìm thấy file dữ liệu, sẽ tạo mới khi ghi!");
        } catch (Exception ex) {
            System.out.println(" Lỗi khi đọc file: " + ex.getMessage());
        }
    }

    
    // GHI FILE
    
    @Override
    public void ghivaoFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (SanPham sp : dsSanPham) {
                pw.printf("%s,%s,%s,%.2f",
                        sp.getLoaiSP(), sp.getMaSP(), sp.getTenSP(), sp.getGia());
            }
            System.out.println(" Ghi dữ liệu vào file thành công!");
        } catch (IOException e) {
            System.out.println(" Lỗi khi ghi file: " + e.getMessage());
        }
    }
}
