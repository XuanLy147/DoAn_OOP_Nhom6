package main.service;

import main.model.KhachHang;

import java.util.ArrayList;
import java.util.List;

import main.model.Interface.ChucNang;
import main.util.FileHelper;

public class QuanLyKhachHang implements ChucNang<KhachHang> {
    private ArrayList<KhachHang> danhSachKhachHang;

    public QuanLyKhachHang() {
        this.danhSachKhachHang = new ArrayList<>();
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
            System.out.println("Lỗi: Khách hàng không tồn tại. Không thể xóa khách hàng.");
            return;
        }
        danhSachKhachHang.remove(obj);
    }

    @Override
    public void sua(KhachHang objMoi) {
        // Sử dụng MaKH của đối tượng mới để tìm kiếm khách hàng cũ
        String maKHCanSua = objMoi.getMaKH();
        boolean timThay = false;

        for (int i = 0; i < danhSachKhachHang.size(); i++) {
            KhachHang khachHangCu = danhSachKhachHang.get(i);

            // 1. Tìm kiếm theo Mã Khách hàng (MaKH là duy nhất)
            if (khachHangCu.getMaKH().equals(maKHCanSua)) {

                // 2. Cập nhật thông tin cho đối tượng TẠI VỊ TRÍ đó
                // Không cần xóa rồi thêm, chỉ cần gán lại các thuộc tính mới
                khachHangCu.setTenKH(objMoi.getTenKH());
                khachHangCu.setSDT(objMoi.getSDT());
                khachHangCu.setDiaChi(objMoi.getDiaChi());
                khachHangCu.setDiemTichluy(objMoi.getDiemTichluy());
                // Cần đảm bảo logic cập nhật điểm tích lũy là chính xác

                timThay = true;
                break; // Thoát khỏi vòng lặp sau khi sửa thành công
            }
        }

        // 3. Báo cáo kết quả
        if (timThay) {
            System.out.println("Cập nhật thông tin khách hàng có mã " + maKHCanSua + " thành công.");
        } else {
            System.out.println("Lỗi: Không tìm thấy khách hàng có mã " + maKHCanSua + " để sửa.");
        }
    }

    @Override
    public boolean xoaHopLe(KhachHang obj) {
        return danhSachKhachHang.contains(obj);
    }

    @Override
    public boolean themHopLe(KhachHang obj) {
        for (KhachHang khachHang : danhSachKhachHang) {
            if (khachHang.getMaKH().equals(obj.getMaKH())) {
                return false; // Mã khách hàng đã tồn tại
            }
        }
        return true; // Mã khách hàng hợp lệ để thêm
    }

    @Override
    public KhachHang tim(String ma) {
        for (KhachHang khachHang : danhSachKhachHang) {
            if (khachHang.getMaKH().equals(ma)) {
                return khachHang;
            }
        }
        return null; // Trả về null nếu không tìm thấy khách hàng
    }

    @Override
    public void thongKe() {
        System.out.println("Tổng số khách hàng: " + danhSachKhachHang.size());
    }

    @Override
    public void doctuFile() {
        final String FILE_PATH1 = "khachhang.txt";
        final String DELIMITER = "\\|"; // Ký tự phân cách là dấu |
        List<String> lines = FileHelper.docFile(FILE_PATH1);

        for (String line : lines) {
            // Kiểm tra dòng rỗng
            if (line.isEmpty()) {
                continue;
            }

            // 3. Tách chuỗi thành các phần tử (fields)
            String[] parts = line.split(DELIMITER);
            if (parts.length != 5) {
                System.out.println("Dữ liệu không hợp lệ: " + line);
                continue;
            }
            String maKH = parts[0];
            String tenKH = parts[1];
            double SDT = Double.parseDouble(parts[2]);
            String diaChi = parts[3];
            double diemTichluy = Double.parseDouble(parts[4]);

            KhachHang khachHang = new KhachHang(maKH, tenKH, SDT, diaChi, diemTichluy);
            danhSachKhachHang.add(khachHang);
        }
    };

    @Override
    public void ghivaoFile() {
        final String FILE_PATH1 = "khachhang.txt";
        FileHelper.ghiFile(FILE_PATH1, danhSachKhachHang);
        System.out.println("da ghi file khach hang");
    };

    @Override
    public void output() {
        System.out.println("Danh sách khách hàng:");
        for (KhachHang khachHang : danhSachKhachHang) {
            System.out.println("Mã KH: " + khachHang.getMaKH() +
                    ", Tên KH: " + khachHang.getTenKH() +
                    ", SDT: " + khachHang.getSDT() +
                    ", Địa chỉ: " + khachHang.getDiaChi() +
                    ", Điểm tích lũy: " + khachHang.getDiemTichluy());
        }
    }

}