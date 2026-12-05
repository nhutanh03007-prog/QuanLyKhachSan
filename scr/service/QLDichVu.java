package service;

import DAO.ChiTietDichVuDAO;
import DAO.DatPhongDAO;
import DAO.DichVuDAO;
import DAO.HoaDonDAO;
import java.math.BigDecimal;
import model.ChiTietDichVu;
import model.DatPhong;
import model.DichVu;
import model.TrangThaiDatPhong;

public class QLDichVu {
    private final DichVuDAO dichVuDAO = new DichVuDAO();
    private final ChiTietDichVuDAO chiTietDAO = new ChiTietDichVuDAO();
    private final DatPhongDAO datPhongDAO = new DatPhongDAO();
    private final HoaDonDAO hoaDonDAO = new HoaDonDAO();

    public boolean themDichVu(DichVu d) {
        if (!chuanHoaVaKiemTraTrangThai(d)) {
            System.out.println("Loi: Thong tin dich vu hoac trang thai khong hop le!");
            return false;
        }
        return dichVuDAO.them(d);
    }

    public boolean suaDichVu(DichVu d) {
        if (!chuanHoaVaKiemTraTrangThai(d)) {
            System.out.println("Loi: Thong tin dich vu hoac trang thai khong hop le!");
            return false;
        }
        return dichVuDAO.sua(d);
    }

    public boolean xoaDichVu(String ma) {
        if (ma == null || ma.trim().isEmpty() || dichVuDAO.timTheoMa(ma) == null) {
            System.out.println("Loi: Dich vu khong ton tai!");
            return false;
        }
        if (chiTietDAO.kiemTraDichVuDangSuDung(ma)) {
            System.out.println("Khong the xoa dich vu dang duoc su dung.");
            return false;
        }
        return dichVuDAO.xoa(ma);
    }

    public DichVu[] layDanhSachDichVu() {
        return dichVuDAO.layDanhSach();
    }

    public DichVu timDichVuTheoMa(String ma) {
        return dichVuDAO.timTheoMa(ma);
    }

    public DichVu[] timDichVu(String key) {
        return dichVuDAO.timKiem(key);
    }

    public String layTenDichVu(String ma) {
        DichVu d = timDichVuTheoMa(ma);
        return d == null ? "Dich vu da ngung" : d.getTenDichVu();
    }

    private boolean chuanHoaVaKiemTraTrangThai(DichVu d) {
        if (d == null) {
            return false;
        }
        String tt = d.getTrangThai();
        if (tt == null || tt.trim().isEmpty()) {
            d.setTrangThai(DichVu.TRANG_THAI_HOAT_DONG);
            return true;
        }
        String trimmed = tt.trim();
        if (DichVu.TRANG_THAI_HOAT_DONG.equalsIgnoreCase(trimmed)) {
            d.setTrangThai(DichVu.TRANG_THAI_HOAT_DONG);
            return true;
        }
        if (DichVu.TRANG_THAI_NGUNG.equalsIgnoreCase(trimmed)) {
            d.setTrangThai(DichVu.TRANG_THAI_NGUNG);
            return true;
        }
        return false;
    }

    private boolean ngayChiTietHopLe(ChiTietDichVu c) {
        return c.getNgayDatDichVu() == null || c.getNgayNhan() == null
                || !c.getNgayNhan().isBefore(c.getNgayDatDichVu());
    }

    private boolean datPhongChuaChot(String ma) {
        if (ma == null || ma.trim().isEmpty()) {
            return false;
        }
        DatPhong dp = datPhongDAO.timTheoMa(ma);
        return dp != null && dp.getTrangThai() != TrangThaiDatPhong.DA_HUY
                && hoaDonDAO.timTheoMaDatPhong(ma) == null;
    }

    public boolean themChiTiet(ChiTietDichVu c) {
        if (c == null || !datPhongChuaChot(c.getMaDatPhong())) {
            System.out.println("Loi: Phieu dat phong khong ton tai, da huy hoac da lap hoa don!");
            return false;
        }
        if (c.getSoLuong() <= 0 || !ngayChiTietHopLe(c)) {
            System.out.println("Loi: So luong hoac ngay su dung dich vu khong hop le!");
            return false;
        }
        DichVu d = dichVuDAO.timTheoMa(c.getMaDichVu());
        if (d == null || DichVu.TRANG_THAI_NGUNG.equalsIgnoreCase(d.getTrangThai())) {
            System.out.println("Loi: Dich vu khong ton tai hoac da ngung hoat dong!");
            return false;
        }
        c.setDonGia(d.getGia());
        return chiTietDAO.them(c);
    }

    public boolean suaChiTiet(ChiTietDichVu c) {
        if (c == null || !datPhongChuaChot(c.getMaDatPhong())) {
            System.out.println("Loi: Phieu dat phong khong ton tai, da huy hoac da lap hoa don!");
            return false;
        }
        ChiTietDichVu cu = chiTietDAO.timTheoMa(c.getMaDatPhong(), c.getMaDichVu());
        if (cu == null) {
            System.out.println("Loi: Khong tim thay chi tiet dich vu can sua!");
            return false;
        }
        if (c.getSoLuong() <= 0 || !ngayChiTietHopLe(c)) {
            System.out.println("Loi: So luong hoac ngay su dung dich vu khong hop le!");
            return false;
        }
        DichVu d = dichVuDAO.timTheoMa(c.getMaDichVu());
        if (d == null) {
            System.out.println("Loi: Dich vu khong ton tai!");
            return false;
        }
        if (DichVu.TRANG_THAI_NGUNG.equalsIgnoreCase(d.getTrangThai()) && c.getSoLuong() > cu.getSoLuong()) {
            System.out.println("Loi: Dich vu da ngung hoat dong, khong the tang so luong!");
            return false;
        }
        if (cu.getDonGia() != null && cu.getDonGia().signum() > 0) {
            c.setDonGia(cu.getDonGia());
        } else {
            c.setDonGia(d.getGia());
        }
        return chiTietDAO.sua(c);
    }

    public boolean xoaChiTiet(String dp, String dv) {
        if (!datPhongChuaChot(dp)) {
            System.out.println("Loi: Phieu dat phong khong ton tai, da huy hoac da lap hoa don!");
            return false;
        }
        return chiTietDAO.xoa(dp, dv);
    }

    public ChiTietDichVu timChiTiet(String dp, String dv) {
        return chiTietDAO.timTheoMa(dp, dv);
    }

    public ChiTietDichVu[] layDanhSachChiTiet() {
        return chiTietDAO.layDanhSach();
    }

    public ChiTietDichVu[] layChiTietTheoDatPhong(String dp) {
        return chiTietDAO.layTheoMaDatPhong(dp);
    }

    public BigDecimal tinhTongTienDichVu(String dp) {
        return chiTietDAO.tinhTongTienTheoDatPhong(dp);
    }
}