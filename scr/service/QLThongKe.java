package service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Arrays;
import model.DichVu;
import model.HoaDon;
import model.TinhTrangPhong;
import model.TrangThaiThanhToan;

public class QLThongKe {

    public static class DongThongKe {
        private final String nhan;
        private final int tongHoaDon;
        private final int hoaDonDaThanhToan;
        private final BigDecimal doanhThuPhong;
        private final BigDecimal doanhThuDichVu;
        private final BigDecimal tongGiamGia;
        private final BigDecimal doanhThuThucThu;

        public DongThongKe(String nhan, int tongHoaDon, int hoaDonDaThanhToan,
                           BigDecimal doanhThuPhong, BigDecimal doanhThuDichVu,
                           BigDecimal tongGiamGia, BigDecimal doanhThuThucThu) {
            this.nhan = nhan;
            this.tongHoaDon = tongHoaDon;
            this.hoaDonDaThanhToan = hoaDonDaThanhToan;
            this.doanhThuPhong = doanhThuPhong;
            this.doanhThuDichVu = doanhThuDichVu;
            this.tongGiamGia = tongGiamGia;
            this.doanhThuThucThu = doanhThuThucThu;
        }

        public String getNhan() { return nhan; }
        public int getTongHoaDon() { return tongHoaDon; }
        public int getHoaDonDaThanhToan() { return hoaDonDaThanhToan; }
        public BigDecimal getDoanhThuPhong() { return doanhThuPhong; }
        public BigDecimal getDoanhThuDichVu() { return doanhThuDichVu; }
        public BigDecimal getTongGiamGia() { return tongGiamGia; }
        public BigDecimal getDoanhThuThucThu() { return doanhThuThucThu; }
    }

    private final QLHoaDon qlHoaDon;
    private final QLPhong qlPhong;
    private final QLKhachHang qlKhachHang;
    private final QLDichVu qlDichVu;

    public QLThongKe(QLHoaDon qlHoaDon, QLPhong qlPhong, QLKhachHang qlKhachHang, QLDichVu qlDichVu) {
        this.qlHoaDon = qlHoaDon;
        this.qlPhong = qlPhong;
        this.qlKhachHang = qlKhachHang;
        this.qlDichVu = qlDichVu;
    }

    public BigDecimal tinhTongDoanhThu() {
        BigDecimal tong = BigDecimal.ZERO;
        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        if (dsHoaDon != null) {
            for (HoaDon h : dsHoaDon) {
                if (h != null && h.getTrangThai() == TrangThaiThanhToan.DA_THANH_TOAN && h.getThanhTien() != null) {
                    tong = tong.add(h.getThanhTien());
                }
            }
        }
        return tong;
    }

    public BigDecimal tinhTongGiamGia() {
        BigDecimal tong = BigDecimal.ZERO;
        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        if (dsHoaDon != null) {
            for (HoaDon h : dsHoaDon) {
                if (h != null && h.getTrangThai() == TrangThaiThanhToan.DA_THANH_TOAN && h.getGiamGia() != null) {
                    tong = tong.add(h.getGiamGia());
                }
            }
        }
        return tong;
    }

    public BigDecimal tinhTongDoanhThuPhong() {
        BigDecimal tongPhong = BigDecimal.ZERO;
        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        if (dsHoaDon != null) {
            for (HoaDon h : dsHoaDon) {
                if (h != null && h.getTrangThai() == TrangThaiThanhToan.DA_THANH_TOAN) {
                    tongPhong = tongPhong.add(qlHoaDon.tinhTienPhongTrongHoaDon(h));
                }
            }
        }
        return tongPhong;
    }

    public BigDecimal tinhTongDoanhThuDichVu() {
        BigDecimal tongDichVu = BigDecimal.ZERO;
        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        if (dsHoaDon != null) {
            for (HoaDon h : dsHoaDon) {
                if (h != null && h.getTrangThai() == TrangThaiThanhToan.DA_THANH_TOAN && h.getMaDatPhong() != null) {
                    BigDecimal tienDV = qlDichVu.tinhTongTienDichVu(h.getMaDatPhong());
                    if (tienDV != null) {
                        tongDichVu = tongDichVu.add(tienDV);
                    }
                }
            }
        }
        return tongDichVu;
    }

    public int demHoaDonTheoTrangThai(TrangThaiThanhToan trangThai) {
        int count = 0;
        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        if (dsHoaDon != null) {
            for (HoaDon h : dsHoaDon) {
                if (h != null && h.getTrangThai() == trangThai) {
                    count++;
                }
            }
        }
        return count;
    }

    public int tongSoHoaDon() {
        HoaDon[] ds = qlHoaDon.layDanhSachHoaDon();
        return ds == null ? 0 : ds.length;
    }

    public int tongSoPhong() {
        return qlPhong.demSoLuongPhong();
    }

    public int demPhongTheoTrangThai(TinhTrangPhong tinhTrang) {
        return qlPhong.demSoLuongPhongTheoTinhTrang(tinhTrang);
    }

    public int tongSoKhachHang() {
        return qlKhachHang.demSoLuongKhachHang();
    }

    public int demKhachHangTheoLoai(String loaiKhach) {
        return qlKhachHang.demSoLuongKhachHangTheoLoai(loaiKhach);
    }

    public int tongSoDichVuHoatDong() {
        int count = 0;
        DichVu[] dsDichVu = qlDichVu.layDanhSachDichVu();
        if (dsDichVu != null) {
            for (DichVu dv : dsDichVu) {
                if (dv != null && !"NGUNG_HOAT_DONG".equalsIgnoreCase(dv.getTrangThai())) {
                    count++;
                }
            }
        }
        return count;
    }

    private LocalDate layNgayThongKe(HoaDon h) {
        if (h == null) {
            return null;
        }
        if (h.getTrangThai() == TrangThaiThanhToan.DA_THANH_TOAN && h.getNgayThanhToan() != null) {
            return h.getNgayThanhToan();
        }
        return h.getNgayLap();
    }

    private DongThongKe tinhThongKeTrongKhoang(String nhan, LocalDate tuNgay, LocalDate denNgay, HoaDon[] dsHoaDon) {
        int tongHD = 0;
        int daTT = 0;
        BigDecimal tienPhong = BigDecimal.ZERO;
        BigDecimal tienDichVu = BigDecimal.ZERO;
        BigDecimal giamGia = BigDecimal.ZERO;
        BigDecimal thucThu = BigDecimal.ZERO;

        if (dsHoaDon != null) {
            for (HoaDon h : dsHoaDon) {
                LocalDate ngay = layNgayThongKe(h);
                if (ngay == null || ngay.isBefore(tuNgay) || ngay.isAfter(denNgay)) {
                    continue;
                }
                tongHD++;
                if (h.getTrangThai() == TrangThaiThanhToan.DA_THANH_TOAN) {
                    daTT++;
                    tienPhong = tienPhong.add(qlHoaDon.tinhTienPhongTrongHoaDon(h));
                    if (h.getMaDatPhong() != null) {
                        BigDecimal dv = qlDichVu.tinhTongTienDichVu(h.getMaDatPhong());
                        if (dv != null) {
                            tienDichVu = tienDichVu.add(dv);
                        }
                    }
                    if (h.getGiamGia() != null) {
                        giamGia = giamGia.add(h.getGiamGia());
                    }
                    if (h.getThanhTien() != null) {
                        thucThu = thucThu.add(h.getThanhTien());
                    }
                }
            }
        }

        return new DongThongKe(nhan, tongHD, daTT, tienPhong, tienDichVu, giamGia, thucThu);
    }

    public DongThongKe[] thongKeTheoTuan(int nam, int thang) {
        if (thang < 1 || thang > 12) {
            return new DongThongKe[0];
        }
        YearMonth ym = YearMonth.of(nam, thang);
        int soNgayTrongThang = ym.lengthOfMonth();
        int soTuan = (soNgayTrongThang + 6) / 7;

        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        DongThongKe[] ketQua = new DongThongKe[soTuan];

        for (int w = 0; w < soTuan; w++) {
            int ngayBD = w * 7 + 1;
            int ngayKT = Math.min(ngayBD + 6, soNgayTrongThang);
            LocalDate tuNgay = LocalDate.of(nam, thang, ngayBD);
            LocalDate denNgay = LocalDate.of(nam, thang, ngayKT);
            String nhan = String.format("Tuan %d (%02d-%02d/%02d)", w + 1, ngayBD, ngayKT, thang);
            ketQua[w] = tinhThongKeTrongKhoang(nhan, tuNgay, denNgay, dsHoaDon);
        }
        return ketQua;
    }

    public DongThongKe[] thongKeTheoThang(int nam) {
        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        DongThongKe[] ketQua = new DongThongKe[12];

        for (int thang = 1; thang <= 12; thang++) {
            YearMonth ym = YearMonth.of(nam, thang);
            LocalDate tuNgay = ym.atDay(1);
            LocalDate denNgay = ym.atEndOfMonth();
            String nhan = String.format("Thang %02d/%d", thang, nam);
            ketQua[thang - 1] = tinhThongKeTrongKhoang(nhan, tuNgay, denNgay, dsHoaDon);
        }
        return ketQua;
    }

    public DongThongKe[] thongKeTheoQuy(int nam) {
        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        DongThongKe[] ketQua = new DongThongKe[4];

        for (int quy = 1; quy <= 4; quy++) {
            int thangBD = (quy - 1) * 3 + 1;
            int thangKT = thangBD + 2;
            LocalDate tuNgay = LocalDate.of(nam, thangBD, 1);
            LocalDate denNgay = YearMonth.of(nam, thangKT).atEndOfMonth();
            String nhan = String.format("Quy %d (T%d-T%d/%d)", quy, thangBD, thangKT, nam);
            ketQua[quy - 1] = tinhThongKeTrongKhoang(nhan, tuNgay, denNgay, dsHoaDon);
        }
        return ketQua;
    }

    public DongThongKe[] thongKeTheoNam() {
        HoaDon[] dsHoaDon = qlHoaDon.layDanhSachHoaDon();
        if (dsHoaDon == null || dsHoaDon.length == 0) {
            return new DongThongKe[0];
        }

        int[] dsNam = new int[dsHoaDon.length];
        int soNam = 0;

        for (HoaDon h : dsHoaDon) {
            LocalDate ngay = layNgayThongKe(h);
            if (ngay == null) {
                continue;
            }
            int nam = ngay.getYear();
            boolean daCo = false;
            for (int i = 0; i < soNam; i++) {
                if (dsNam[i] == nam) {
                    daCo = true;
                    break;
                }
            }
            if (!daCo) {
                dsNam[soNam++] = nam;
            }
        }

        if (soNam == 0) {
            return new DongThongKe[0];
        }

        int[] cacNam = Arrays.copyOf(dsNam, soNam);
        Arrays.sort(cacNam);

        DongThongKe[] ketQua = new DongThongKe[soNam];
        for (int i = 0; i < soNam; i++) {
            int nam = cacNam[i];
            LocalDate tuNgay = LocalDate.of(nam, 1, 1);
            LocalDate denNgay = LocalDate.of(nam, 12, 31);
            ketQua[i] = tinhThongKeTrongKhoang("Nam " + nam, tuNgay, denNgay, dsHoaDon);
        }
        return ketQua;
    }
}
