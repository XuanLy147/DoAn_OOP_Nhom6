package main.service;

import java.io.*;
import java.util.*;
import main.model.ChiTietSP;
import main.service.Interface.ChucNang;

public class QuanLySanPham implements ChucNang<ChiTietSP> {

    private List<ChiTietSP> danhSach = new ArrayList<>();
    private final String FILE_NAME = "sanpham.txt";

    
    // THÊM SẢN PHẨM
    
    @Override
    public void them(ChiTietSP sp) {
        if (themHopLe(sp)) {
            danhSach.add(sp);
            System.out.println(" Thêm sản phẩm thành công!");
        } else {
            System.out.println(" Mã sản phẩm đã tồn tại, không thể thêm!");
        }
    }

    
    // SỬA SẢN PHẨM
    
    @Override
    public void sua(ChiTietSP spMoi) {
        ChiTietSP spCu = tim(spMoi.getMaSP());
        if (spCu != null) {
            spCu.setTenSP(spMoi.getTenSP());
            spCu.setGia(spMoi.getGia());
            spCu.setSoLuong(spMoi.getSoLuong());
            System.out.println(" Sửa sản phẩm thành công!");
        } else {
            System.out.println(" Không tìm thấy sản phẩm để sửa!");
        }
    }

    
    // XÓA SẢN PHẨM
    
    @Override
    public void xoa(ChiTietSP sp) {
        if (xoaHopLe(sp)) {
            danhSach.remove(sp);
            System.out.println(" Xóa sản phẩm thành công!");
        } else {
            System.out.println(" Không thể xóa, sản phẩm không tồn tại!");
        }
    }

    
    // TÌM SẢN PHẨM THEO MÃ
    
    @Override
    public ChiTietSP tim(String ma) {
        for (ChiTietSP sp : danhSach) {
            if (sp.getMaSP().equalsIgnoreCase(ma)) {
                return sp;
            }
        }
        return null;
    }

    
    // XUẤT DANH SÁCH
    
    @Override
    public void xuat() {
        if (danhSach.isEmpty()) {
            System.out.println(" Danh sách sản phẩm trống!");
            return;
        }
        System.out.println("===== DANH SÁCH SẢN PHẨM =====");
        for (ChiTietSP sp : danhSach) {
            System.out.println(sp);
        }
    }

    
    // THỐNG KÊ
    
    @Override
    public void thongKe() {
        if (danhSach.isEmpty()) {
            System.out.println(" Chưa có dữ liệu để thống kê!");
            return;
        }

        double tongGiaTri = 0;
        for (ChiTietSP sp : danhSach) {
            tongGiaTri += sp.getThanhTien();
        }

        System.out.printf(" Tổng số sản phẩm: %d | Tổng giá trị hàng tồn: %.2f%n",
                danhSach.size(), tongGiaTri);
    }

    
    // KIỂM TRA HỢP LỆ
    
    @Override
    public boolean themHopLe(ChiTietSP sp) {
        return tim(sp.getMaSP()) == null;
    }

    @Override
    public boolean xoaHopLe(ChiTietSP sp) {
        return tim(sp.getMaSP()) != null;
    }

    
    // ĐỌC FILE
    
    @Override
    public void doctuFile() {
        danhSach.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String ma = parts[0].trim();
                    String ten = parts[1].trim();
                    double gia = Double.parseDouble(parts[2].trim());
                    int sl = Integer.parseInt(parts[3].trim());
                    danhSach.add(new ChiTietSP(ma, ten, gia, sl));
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
            for (ChiTietSP sp : danhSach) {
                pw.printf("%s,%s,%.2f,%d%n",
                        sp.getMaSP(), sp.getTenSP(), sp.getGia(), sp.getSoLuong());
            }
            System.out.println(" Ghi dữ liệu vào file thành công!");
        } catch (IOException e) {
            System.out.println(" Lỗi khi ghi file: " + e.getMessage());
        }
    }
}
