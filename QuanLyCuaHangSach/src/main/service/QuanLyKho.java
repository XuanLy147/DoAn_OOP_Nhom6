package main.service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import main.model.ChiTietHoaDon;
import main.model.ChiTietKho;
import main.model.HoaDon;
import main.model.Kho;
import main.service.Interface.ChucNang;
import main.util.FileHelper;

public class QuanLyKho implements ChucNang<Kho> {

    private List<Kho> dsChiTietSP = new ArrayList<>();
    private final String FILE_Kho = "data/kho.txt";
    private final String FILE_CT_Kho = "data/chitiet_kho.txt";

    // GETTER
    public List<Kho> dsChiTietSP() {
        return this.dsChiTietSP;
    }

    public QuanLyKho() {
        this.dsChiTietSP = new ArrayList<>();
        doctuFile(); // Load dữ liệu khi khởi tạo
    }

    // Thêm sản phẩm
    @Override
    public void them(ChiTietKho obj) {
        if (themHopLe(obj)) {
            dsChiTietSP.add(obj);
        }
    }

    @Override
    public boolean themHopLe(Kho kho) {
        if (tim(kho.loaiKho) != null) {
            return false;
        }
        them(kho);
        return true;
    }

    // Sửa sản phẩm
    @Override
    public void sua(ChiTietKho obj) {
        ChiTietKho sp = tim(obj.getMaSP());
        if (sp != null) {
            sp.setTenSP(obj.getTenSP());
            sp.setSoLuong(obj.getSoLuong());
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

    @Override
    public void doctuFile() {

        dsHoaDon.clear();
        List<String> linesHD = FileHelper.docFile(FILE_HD);
        for (String line : linesHD) {
            HoaDon hd = HoaDon.fromString(line);
            if (hd != null) {
                dsHoaDon.add(hd);
            }
        }

        List<String> linesCTHD = FileHelper.docFile(FILE_CT_HD);
        for (String line : linesCTHD) {
            ChiTietHoaDon ct = ChiTietHoaDon.fromString(line);
            if (ct != null) {
                // Lấy maHD từ chi tiết
                String maHD_cua_CT = ct.getMaHD();

                // Tìm Hóa đơn tương ứng trong dsHoaDon
                HoaDon hoaDonTimDuoc = tim(maHD_cua_CT);

                if (hoaDonTimDuoc != null) {
                    hoaDonTimDuoc.themChiTiet(ct);
                }
            }
        }
    }

    @Override
    public void ghivaoFile() {
        List<String> linesKho = new ArrayList<>();
        for (Kho kho : danhSachKho) {
            linesKho.add(kho.toString());
        }
        FileHelper.ghiFile(FILE_Kho, linesKho);

        List<String> linesCTKho = new ArrayList<>();
        for (Kho kho : dsHoaDon) {
            // Lấy danh sách chi tiết CỦA RIÊNG HÓA ĐƠN ĐÓ
            for (ChiTietHoaDon ct : hd.getdsChiTietHD()) {
                linesCTHD.add(ct.toString());
            }
        }
        FileHelper.ghiFile(FILE_CT_Kho, linesCTKho);
    }

    // Thay đổi số lượng tồn kho
    public void thaydoiTonKho(String maSP, int thaydoiTonKho) {
        ChiTietKho sp = tim(maSP);
        if (sp != null) {
            int soLuongMoi = sp.getSoLuong() + thaydoiTonKho;
            sp.setSoLuong(soLuongMoi);
        }
    }

    // Kiểm tra tồn kho
    public int kiemTraTonKho(String maSP) {
        ChiTietKho sp = tim(maSP);
        if (sp != null) {
            return sp.getSoLuong();
        }
        return 0;
    }
}
