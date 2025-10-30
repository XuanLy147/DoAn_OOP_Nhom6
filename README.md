# 🚀 Đồ án OOP Java: Hệ thống Quản lý Cửa hàng Sách

Đây là đồ án môn học Lập trình Hướng đối tượng (OOP) được xây dựng bằng ngôn ngữ Java. Dự án mô phỏng một ứng dụng desktop (GUI) cho phép quản lý các nghiệp vụ cơ bản của một cửa hàng sách, bao gồm quản lý sản phẩm, nhân viên, khách hàng, bán hàng (hóa đơn), nhập hàng (phiếu nhập) và tồn kho.

## ✨ Tính năng chính

Hệ thống cung cấp các chức năng quản lý và nghiệp vụ cốt lõi:

* **🛒 Quản lý Bán hàng:**
    * Tạo `Hóa đơn` mới cho khách hàng.
    * Thêm/xóa sản phẩm vào hóa đơn (`ChiTietHoaDon`).
    * Tự động cập nhật số lượng tồn kho khi bán.

* **📦 Quản lý Nhập kho:**
    * Tạo `Phiếu nhập` hàng từ nhà cung cấp.
    * Cập nhật số lượng sản phẩm trong `Kho` (`ChiTietKho`).

* **📚 Quản lý Dữ liệu (CRUD):**
    * **Sản phẩm:** Thêm, sửa, xóa các loại sản phẩm (Sách, Tạp chí, Văn phòng phẩm).
    * **Nhân viên:** Thêm, sửa, xóa nhân viên (Thu ngân, Nhân viên kho).
    * **Khách hàng:** Quản lý thông tin khách hàng thân thiết.

* **🔍 Tìm kiếm và Thống kê:**
    * Tìm kiếm sản phẩm theo tên, mã, hoặc thể loại.
    * Tìm kiếm hóa đơn, phiếu nhập theo ngày hoặc mã.
    * Thống kê doanh thu, hàng tồn kho.

* **💾 Lưu trữ dữ liệu:**
    * Toàn bộ dữ liệu của hệ thống (sản phẩm, nhân viên, hóa đơn...) được lưu trữ bằng file txt.

## 💻 Công nghệ sử dụng

* **Ngôn ngữ:** Java (Core)
* **Giao diện (GUI):** Java Swing, JavaFX,..
* **Lưu trữ:** File i/o

## Diagram Sơ đồ Lớp (Class Diagram)

Sơ đồ bên dưới mô tả cấu trúc các lớp chính của dự án, thể hiện rõ các mối quan hệ kế thừa (Inheritance) và quan hệ bao hàm (Composition).

classDiagram
    direction RL

    class NhanVien {
        <<abstract>>
        +String maNV
        +String tenNV
        +Date ngaySinh
        them()
        xoa()
        doc()
        locNV() "Theo nam sinh/ Theo ten/ Theo vai tro"
        
    }
    NhanVien <|-- NhanVienThuNgan
    NhanVien <|-- NhanVienKho

    class SanPham {
        <<abstract>>
        +String maSP
        +String tenSP
        +double giaBan
        +int namXuatban
        them()
        xoa()
        timSP()
        doc()
        locSP() "theo nam/ theo tac gia/ theo NXB/ theo gia ban/ theo loai SP"
    }
    SanPham <|-- Sach:
    +String tenTG
    +String theLoai
    +tenNXB
    SanPham <|-- TapChi:
    +tenBao
    +tenNXB
    SanPham <|-- VanPhongPham:
    +loaiSP
    +TenNSX

    class HoaDon {
        +String maHD
        +Date ngayLap
        them()
        xoa()
        tracuuHD()
        
    }
    class chitietHoaDon {
        +String maSP
        +double maKH
        +double maNguoixuathoadon
        +double soLuong
        thanhTien() "kiem tra so luong trong kho co hop le hay khong"
    }
    HoaDon "1" *-- "n" ChiTietHoaDon : "bao gồm"
    ChiTietHoaDon "n" -- "1" SanPham : "sản phẩm"
    HoaDon -- NhanVienThuNgan : "lập bởi"
    HoaDon -- KhachHang : "mua bởi"

    class PhieuNhap {
        +String maPN
        +Date ngayNhap
        them()
        xoa()
    }
    class chitietPhieuNhap {
        +String maSP
        +String maNV
        +double soLuong
        tracuuPhieuNhap()
        them()
    }
    PhieuNhap "1" *-- "n" ChiTietPhieuNhap : "bao gồm"
    ChiTietPhieuNhap "n" -- "1" SanPham : "sản phẩm"
    PhieuNhap -- NhanVienKho : "lập bởi"

    class Kho {
        +String maKho
        themSP()
        kiemtraSoLuong()
    }
    Kho "1" *-- "n" ChiTietKho : "chứa"
    ChiTietKho "n" -- "1" SanPham : "số lượng"

    class KhachHang {
        +String maKH
        +String tenKH
        +double SDT
        +String diaChi
        +double diemTichluy
        them()
        xoa()
        doc()
        timKH()
        themDiem()
        locKH() "theo ten/ theo diem"
    Interface:
    interface chucnang {
        them()
        xoa()
        doctuFile()
        output()
        themHopLe()
        xoaHopLe()
        tim()
    }
    GUI "nhom truong khong biet lam":
