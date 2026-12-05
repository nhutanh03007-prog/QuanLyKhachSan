package DAO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import model.ChiTietDichVu;

public class ChiTietDichVuDAO {
    public static ChiTietDichVu[] danhSachChiTiet = new ChiTietDichVu[100];
    public static int soLuongChiTiet = 0;

    static {
        QuanLyDuLieuFile.damBaoDaNap();
    }

    public static void napDuLieu(ChiTietDichVu[] duLieu) {
        soLuongChiTiet = 0;
        danhSachChiTiet = new ChiTietDichVu[Math.max(100, duLieu == null ? 0 : duLieu.length)];
        if (duLieu == null) {
            return;
        }
        for (ChiTietDichVu c : duLieu) {
            if (hopLe(c)) {
                chuanHoa(c);
                if (timNoiBo(c.getMaDatPhong(), c.getMaDichVu()) == null) {
                    c.setThanhTien(tinhThanhTienNoiBo(c));
                    danhSachChiTiet[soLuongChiTiet++] = c;
                }
            }
        }
    }

    private static ChiTietDichVu timNoiBo(String dp, String dv) {
        for (int i = 0; i < soLuongChiTiet; i++) {
            if (cungKhoa(danhSachChiTiet[i], dp, dv)) {
                return danhSachChiTiet[i];
            }
        }
        return null;
    }

    private static boolean ghiFile() {
        return QuanLyDuLieuFile.ghiChiTietDichVu(danhSachChiTiet, soLuongChiTiet);
    }

    public boolean them(ChiTietDichVu c) {
        if (!hopLe(c)) {
            return false;
        }
        chuanHoa(c);
        ChiTietDichVu cu = timTheoMa(c.getMaDatPhong(), c.getMaDichVu());
        if (cu != null) {
            int sl = cu.getSoLuong();
            if ((long) sl + c.getSoLuong() > Integer.MAX_VALUE) {
                return false;
            }
            BigDecimal dg = cu.getDonGia(), tt = cu.getThanhTien();
            LocalDate ngayDatCu = cu.getNgayDatDichVu(), ngayNhanCu = cu.getNgayNhan();
            cu.setSoLuong(sl + c.getSoLuong());
            if (dg == null || dg.signum() <= 0) {
                cu.setDonGia(c.getDonGia());
            }
            if (ngayDatCu == null && c.getNgayDatDichVu() != null) {
                cu.setNgayDatDichVu(c.getNgayDatDichVu());
            }
            if (c.getNgayNhan() != null
                    && (cu.getNgayDatDichVu() == null || !c.getNgayNhan().isBefore(cu.getNgayDatDichVu()))
                    && (ngayNhanCu == null || c.getNgayNhan().isAfter(ngayNhanCu))) {
                cu.setNgayNhan(c.getNgayNhan());
            }
            cu.setThanhTien(tinhThanhTien(cu));
            if (!ghiFile()) {
                cu.setSoLuong(sl);
                cu.setDonGia(dg);
                cu.setNgayDatDichVu(ngayDatCu);
                cu.setNgayNhan(ngayNhanCu);
                cu.setThanhTien(tt);
                return false;
            }
            return true;
        }
        if (soLuongChiTiet >= danhSachChiTiet.length) {
            danhSachChiTiet = Arrays.copyOf(danhSachChiTiet, danhSachChiTiet.length * 2);
        }
        c.setThanhTien(tinhThanhTien(c));
        int old = soLuongChiTiet;
        danhSachChiTiet[soLuongChiTiet++] = c;
        if (!ghiFile()) {
            soLuongChiTiet = old;
            danhSachChiTiet[old] = null;
            return false;
        }
        return true;
    }

    public boolean sua(ChiTietDichVu c) {
        if (!hopLe(c)) {
            return false;
        }
        chuanHoa(c);
        for (int i = 0; i < soLuongChiTiet; i++) {
            if (cungKhoa(danhSachChiTiet[i], c.getMaDatPhong(), c.getMaDichVu())) {
                ChiTietDichVu old = danhSachChiTiet[i];
                BigDecimal tt = c.getThanhTien();
                c.setThanhTien(tinhThanhTien(c));
                danhSachChiTiet[i] = c;
                if (!ghiFile()) {
                    danhSachChiTiet[i] = old;
                    c.setThanhTien(tt);
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public BigDecimal tinhThanhTien(ChiTietDichVu c) {
        return tinhThanhTienNoiBo(c);
    }

    public boolean xoa(String dp, String dv) {
        for (int i = 0; i < soLuongChiTiet; i++) {
            if (cungKhoa(danhSachChiTiet[i], dp, dv)) {
                ChiTietDichVu[] old = Arrays.copyOf(danhSachChiTiet, soLuongChiTiet);
                int n = soLuongChiTiet;
                System.arraycopy(danhSachChiTiet, i + 1, danhSachChiTiet, i, --soLuongChiTiet - i);
                danhSachChiTiet[soLuongChiTiet] = null;
                if (!ghiFile()) {
                    System.arraycopy(old, 0, danhSachChiTiet, 0, n);
                    soLuongChiTiet = n;
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public ChiTietDichVu timTheoMa(String dp, String dv) {
        return timNoiBo(dp, dv);
    }

    public ChiTietDichVu[] layDanhSach() {
        return Arrays.copyOf(danhSachChiTiet, soLuongChiTiet);
    }

    public ChiTietDichVu[] layTheoMaDatPhong(String dp) {
        ChiTietDichVu[] tam = new ChiTietDichVu[soLuongChiTiet];
        int dem = 0;
        if (!rong(dp)) {
            String target = dp.trim();
            for (int i = 0; i < soLuongChiTiet; i++) {
                if (danhSachChiTiet[i] != null && cungMa(danhSachChiTiet[i].getMaDatPhong(), target)) {
                    tam[dem++] = danhSachChiTiet[i];
                }
            }
        }
        return Arrays.copyOf(tam, dem);
    }

    public boolean kiemTraDichVuDangSuDung(String ma) {
        if (rong(ma)) {
            return false;
        }
        String target = ma.trim();
        for (int i = 0; i < soLuongChiTiet; i++) {
            if (danhSachChiTiet[i] != null && cungMa(danhSachChiTiet[i].getMaDichVu(), target)) {
                return true;
            }
        }
        return false;
    }

    public BigDecimal tinhTongTienTheoDatPhong(String dp) {
        BigDecimal sum = BigDecimal.ZERO;
        for (ChiTietDichVu c : layTheoMaDatPhong(dp)) {
            sum = sum.add(tinhThanhTien(c));
        }
        return sum;
    }

    private static BigDecimal tinhThanhTienNoiBo(ChiTietDichVu c) {
        return c == null || c.getDonGia() == null ? BigDecimal.ZERO
                : c.getDonGia().multiply(BigDecimal.valueOf(c.getSoLuong()));
    }

    private static void chuanHoa(ChiTietDichVu c) {
        c.setMaDatPhong(c.getMaDatPhong().trim());
        c.setMaDichVu(c.getMaDichVu().trim());
    }

    private static boolean hopLe(ChiTietDichVu c) {
        if (c == null || rong(c.getMaDatPhong()) || rong(c.getMaDichVu()) || c.getSoLuong() <= 0
                || c.getDonGia() == null || c.getDonGia().signum() < 0) {
            return false;
        }
        return c.getNgayDatDichVu() == null || c.getNgayNhan() == null
                || !c.getNgayNhan().isBefore(c.getNgayDatDichVu());
    }

    private static boolean cungKhoa(ChiTietDichVu c, String dp, String dv) {
        return c != null && cungMa(c.getMaDatPhong(), dp) && cungMa(c.getMaDichVu(), dv);
    }

    private static boolean cungMa(String a, String b) {
        return !rong(a) && !rong(b) && a.trim().equalsIgnoreCase(b.trim());
    }

    private static boolean rong(String s) {
        return s == null || s.trim().isEmpty();
    }
}