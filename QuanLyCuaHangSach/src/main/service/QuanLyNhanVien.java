package main.service;

import java.util.ArrayList;
import java.util.List;

import main.model.NhanVien;
import main.util.FileHelper;
import main.model.NhanVienKho;
import main.model.NhanVienThuNgan;
import main.service.Interface.ChucNang;

public class QuanLyNhanVien implements ChucNang<NhanVien> {
    public ArrayList<NhanVienKho> danhSachNVKho;
    public ArrayList<NhanVienThuNgan> danhSachNVThuNgan;

    public QuanLyNhanVien() {
        this.danhSachNVKho = new ArrayList<>();
        this.danhSachNVThuNgan = new ArrayList<>();
    }

    @Override
    public void them(NhanVien obj) {
        if (themHopLe(obj)) {
            if (obj instanceof NhanVienThuNgan) {
                danhSachNVThuNgan.add((NhanVienThuNgan) obj);
            } else if (obj instanceof NhanVienKho) {
                danhSachNVKho.add((NhanVienKho) obj);
            }
        }
    }

    @Override
    public void xoa(NhanVien obj) {
        if (!xoaHopLe(obj)) {
            System.out.println("khong tim thay nhan vien de xoa");
            return;
        }
        boolean daxoa = false;
        daxoa = danhSachNVThuNgan.removeIf(nv -> nv.getMaNV().equals(obj.getMaNV()));
        if (daxoa) {
            System.out.println("Xóa nhân viên " + obj.getMaNV() + " thành công.");
            return;
        }
        daxoa = danhSachNVKho.removeIf(nv -> nv.getMaNV().equals(obj.getMaNV()));
        if (daxoa) {
            System.out.println("Xóa nhân viên " + obj.getMaNV() + " thành công.");
        } else {
            System.out.println("Không tìm thấy nhân viên " + obj.getMaNV() + " trong danh sách đã chọn.");
        }

    };

    @Override
    public void doctuFile() {
        final String FILE_PATH1 = "nhanvienkho.txt";
        final String FILE_PATH2 = "nhanvienthungan.txt";
        final String DELIMITER = "\\|";
        List<String> lines = FileHelper.docFile(FILE_PATH1);

        for (String line : lines) {
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split(DELIMITER);
            if (parts.length != 4) {
                System.out.println("Dữ liệu không hợp lệ: " + line);
                continue;
            }
            String maNV = parts[0];
            String tenNV = parts[1];
            String ngaySinh = parts[2];
            double heSoNangNhoc = Double.parseDouble(parts[3]);

            NhanVienKho nv = new NhanVienKho(maNV, tenNV, ngaySinh, heSoNangNhoc);
            danhSachNVKho.add(nv);
        }
        List<String> lines2 = FileHelper.docFile(FILE_PATH2);

        for (String line2 : lines2) {
            if (line2.isEmpty()) {
                continue;
            }

            String[] parts = line2.split(DELIMITER);
            if (parts.length != 4) {
                System.out.println("Dữ liệu không hợp lệ: " + line2);
                continue;
            }
            String maNV = parts[0];
            String tenNV = parts[1];
            String ngaySinh = parts[2];
            int soNgayNghi = Integer.parseInt(parts[3]);

            NhanVienThuNgan nv = new NhanVienThuNgan(maNV, tenNV, ngaySinh, soNgayNghi);
            danhSachNVThuNgan.add(nv);
        }
    };

    public void ghivaoFile() {
        final String FILE_PATH1 = "nhanvienkho.txt";
        final String FILE_PATH2 = "nhanvienthungan.txt";
        FileHelper.ghiFile(FILE_PATH1, danhSachNVKho);
        System.out.println("da ghi file nhan vien kho");
        FileHelper.ghiFile(FILE_PATH2, danhSachNVThuNgan);
        System.out.println("da ghi file nhan vien thu ngan");
    };

    @Override
    public void xuat() {
        System.out.println("----- Danh sách Nhân Viên Kho -----");
        for (NhanVien nv : danhSachNVKho) {
            System.out.println("Ma nhan vien: " + nv.getMaNV());
            System.out.println("Ten nhan vien: " + nv.getTenNV());
            System.out.println("Ngay sinh: " + nv.getNgaySinh());
            System.out.println("---------------------------");
        }
        System.out.println("----- Danh sách Nhân Viên Thu Ngân -----");
        for (NhanVien nv : danhSachNVThuNgan) {
            System.out.println("Ma nhan vien: " + nv.getMaNV());
            System.out.println("Ten nhan vien: " + nv.getTenNV());
            System.out.println("Ngay sinh: " + nv.getNgaySinh());
            System.out.println("---------------------------");
        }
    };

    @Override
    public void sua(NhanVien objMoi) {
        if (objMoi == null || objMoi.getMaNV().isEmpty()) {
            System.out.println("Lỗi: Đối tượng hoặc Mã nhân viên không hợp lệ.");
            return;
        }

        String maNVCanSua = objMoi.getMaNV();
        boolean timThay = false;

        for (int i = 0; i < danhSachNVThuNgan.size(); i++) {
            NhanVienThuNgan nvCu = danhSachNVThuNgan.get(i);

            if (nvCu.getMaNV().equals(maNVCanSua)) {

                nvCu.setTenNV(objMoi.getTenNV());
                nvCu.setNgaySinh(objMoi.getNgaySinh());

                if (objMoi instanceof NhanVienThuNgan) {
                    NhanVienThuNgan nvMoi = (NhanVienThuNgan) objMoi;
                    nvCu.setSoNgayNghi(nvMoi.getSoNgayNghi());
                }

                timThay = true;
                break;
            }
        }

        if (!timThay) {
            for (int i = 0; i < danhSachNVKho.size(); i++) {
                NhanVienKho nvCu = danhSachNVKho.get(i);

                if (nvCu.getMaNV().equals(maNVCanSua)) {

                    nvCu.setTenNV(objMoi.getTenNV());
                    nvCu.setNgaySinh(objMoi.getNgaySinh());

                    if (objMoi instanceof NhanVienKho) {
                        NhanVienKho nvMoi = (NhanVienKho) objMoi;
                        nvCu.setHeSoNangNhoc(nvMoi.getHeSoNangNhoc());
                    }

                    timThay = true;
                    break;
                }
            }
        }

        if (timThay) {
            System.out.println("Cập nhật thông tin nhân viên có mã " + maNVCanSua + " thành công.");
        } else {
            System.out.println("Lỗi: Không tìm thấy nhân viên có mã " + maNVCanSua + " để sửa.");
        }
    }

    @Override
    public void thongKe() {
        System.out.println("Tong so nhan vien kho: " + danhSachNVKho.size());
        System.out.println("Tong so nhan vien thu ngan: " + danhSachNVThuNgan.size());
    };


    @Override
    public boolean themHopLe(NhanVien obj) {
        if (obj.getMaNV() == null || obj.getMaNV().isEmpty()) {
            return false;
        }
        if (obj.getTenNV() == null || obj.getTenNV().isEmpty()) {
            return false;
        }
        if (obj.getNgaySinh() == null) {
            return false;
        }
        for (NhanVien nv : danhSachNVThuNgan) {
            if (nv.getMaNV().equals(obj.getMaNV())) {
                return false; 
            }
        }
        for (NhanVien nv2 : danhSachNVKho) {
            if (nv2.getMaNV().equals(obj.getMaNV())) {
                return false; 
            } else
                return true;
        }
        return false;
    }

    @Override
    public boolean xoaHopLe(NhanVien obj) {
        String maNV = obj.getMaNV();
        if (maNV == null || maNV.isEmpty()) {
            return false;
        }
        for (NhanVien nv : danhSachNVThuNgan) {
            if (nv.getMaNV().equals(maNV)) {
                return true;
            }
        }
        for (NhanVien nv2 : danhSachNVKho) {
            if (nv2.getMaNV().equals(maNV)) {
                return true;
            }
        }
        return false;
    }

    public NhanVien tim(String tieuChi) {
        if (tieuChi == null || tieuChi.isEmpty()) {
            return null;
        }
        for (NhanVien nv : danhSachNVKho) {
            if (nv.getTenNV().contains(tieuChi) || nv.getMaNV().contains(tieuChi)
                    || nv.getNgaySinh().contains(tieuChi)) {
                return nv;
            }
        }
        for (NhanVien nv : danhSachNVThuNgan) {
            if (nv.getTenNV().contains(tieuChi) || nv.getMaNV().contains(tieuChi)
                    || nv.getNgaySinh().contains(tieuChi)) {
                return nv;
            }
        }
    return null;
    }
}