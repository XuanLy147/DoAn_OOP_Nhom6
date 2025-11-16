package main.service;

import main.model.KhachHang;
import main.service.Interface.ChucNang;

import java.util.ArrayList;
import java.util.List;

import main.util.FileHelper;

public class QuanLyKhachHang implements ChucNang<KhachHang> {
    private final ArrayList<KhachHang> danhSachKhachHang;
    final String FILE_PATH2 = "QuanLyCuaHangSach/data/khachhang.txt";

    public QuanLyKhachHang() {
        this.danhSachKhachHang = new ArrayList<>();
        doctuFile();
    }

    @Override
    public void them(KhachHang obj) {
        if (!themHopLe(obj)) {
            System.out.println("Lỗi: Mã khách hàng đã tồn tại. Không thể thêm khách hàng.");
            return;
        }
        danhSachKhachHang.add(obj);
    }

    @Override
    public void xoa(KhachHang obj) {
        if (!xoaHopLe(obj)) {
            System.out.println("khong tim thay khach hang de xoa");
            return;
        }
        boolean daxoa = danhSachKhachHang.removeIf(kh -> kh.getMaKH().equals(obj.getMaKH()));
        if (daxoa) {
            System.out.println("Xóa khách hàng " + obj.getMaKH() + " thành công.");
        }
    }

    @Override
    public void sua(KhachHang objMoi) {
        String maKHCanSua = objMoi.getMaKH();
        boolean timThay = false;

        for (int i = 0; i < danhSachKhachHang.size(); i++) {
            KhachHang khachHangCu = danhSachKhachHang.get(i);

            if (khachHangCu.getMaKH().equals(maKHCanSua)) {

                khachHangCu.setTenKH(objMoi.getTenKH());
                khachHangCu.setSDT(objMoi.getSDT());
                khachHangCu.setDiaChi(objMoi.getDiaChi());
                khachHangCu.setDiemTichluy(objMoi.getDiemTichluy());

                timThay = true;
                break;
            }
        }

        if (timThay) {
            System.out.println("Cập nhật thông tin khách hàng có mã " + maKHCanSua + " thành công.");
        } else {
            System.out.println("Lỗi: Không tìm thấy khách hàng có mã " + maKHCanSua + " để sửa.");
        }
    }

    @Override
    public boolean xoaHopLe(KhachHang obj) {
        String maKH = obj.getMaKH();
        if (maKH == null || maKH.isEmpty()) {
            return false;
        }
        for (KhachHang KH : danhSachKhachHang) {
            if (KH.getMaKH().equals(maKH)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean themHopLe(KhachHang obj) {
        if (obj.getMaKH() == null || obj.getMaKH().isEmpty()) {
            return false;
        }
        if (obj.getTenKH() == null || obj.getTenKH().isEmpty()) {
            return false;
        }
        for (KhachHang khachHang : danhSachKhachHang) {
            if (khachHang.getMaKH().equals(obj.getMaKH())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public KhachHang tim(String ma) {
        for (KhachHang khachHang : danhSachKhachHang) {
            if (khachHang.getMaKH().equals(ma)) {
                return khachHang;
            }
        }
        return null;
    }

    @Override
    public void thongKe() {
        System.out.println("Tổng số khách hàng: " + danhSachKhachHang.size());
    }

    @Override
    public void doctuFile() {
        danhSachKhachHang.clear();
        List<String> lineskh = FileHelper.docFile(FILE_PATH2);
        for (String line : lineskh) {
            KhachHang kh = KhachHang.fromString(line);
            if (kh != null)
                danhSachKhachHang.add(kh);
        }
    };

    @Override
    public void ghivaoFile() {
        FileHelper.ghiFile(FILE_PATH2, danhSachKhachHang);
        System.out.println("da ghi file khach hang");
    };

    @Override
    public void xuat() {
        System.out.println("--- Danh sách khách hàng ---");
        for (KhachHang khachHang : danhSachKhachHang) {
            System.out.println("Mã KH: " + khachHang.getMaKH() +
                    ", Tên KH: " + khachHang.getTenKH() +
                    ", SDT: " + khachHang.getSDT() +
                    ", Địa chỉ: " + khachHang.getDiaChi() +
                    ", Điểm tích lũy: " + khachHang.getDiemTichluy());
        }
    }

}