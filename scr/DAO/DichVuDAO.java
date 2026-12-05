package DAO;

import java.math.BigDecimal;
import java.util.Arrays;
import model.DichVu;

public class DichVuDAO {
    public static DichVu[] danhSachDichVu = new DichVu[100];
    public static int soLuongDichVu = 0;

    static {
        QuanLyDuLieuFile.damBaoDaNap();
    }

    public DichVuDAO() {
    }

    public static void napDuLieu(DichVu[] duLieu) {
        soLuongDichVu = 0;
        danhSachDichVu = new DichVu[Math.max(100, duLieu == null ? 0 : duLieu.length)];
        if (duLieu == null) {
            return;
        }
        for (DichVu d : duLieu) {
            if (hopLe(d)) {
                chuanHoa(d);
                if (timNoiBo(d.getMaDichVu()) == null) {
                    danhSachDichVu[soLuongDichVu++] = d;
                }
            }
        }
    }

    private static DichVu timNoiBo(String ma) {
        if (rong(ma)) {
            return null;
        }
        String target = ma.trim();
        for (int i = 0; i < soLuongDichVu; i++) {
            if (danhSachDichVu[i] != null && cungMa(danhSachDichVu[i].getMaDichVu(), target)) {
                return danhSachDichVu[i];
            }
        }
        return null;
    }

    private static boolean ghiFile() {
        return QuanLyDuLieuFile.ghiDichVu(danhSachDichVu, soLuongDichVu);
    }

    public boolean kiemTraTenDichVuKhongRong(String s) {
        return !rong(s);
    }

    public boolean kiemTraSoTienKhongAm(BigDecimal n) {
        return n != null && n.signum() >= 0;
    }

    public boolean kiemTraGiaHopLe(BigDecimal n) {
        return n != null && n.signum() > 0;
    }

    public boolean them(DichVu d) {
        if (!hopLe(d) || timTheoMa(d.getMaDichVu()) != null) {
            return false;
        }
        chuanHoa(d);
        if (soLuongDichVu >= danhSachDichVu.length) {
            danhSachDichVu = Arrays.copyOf(danhSachDichVu, danhSachDichVu.length * 2);
        }
        int old = soLuongDichVu;
        danhSachDichVu[soLuongDichVu++] = d;
        if (!ghiFile()) {
            soLuongDichVu = old;
            danhSachDichVu[old] = null;
            return false;
        }
        return true;
    }

    public boolean sua(DichVu d) {
        if (!hopLe(d)) {
            return false;
        }
        chuanHoa(d);
        String target = d.getMaDichVu();
        for (int i = 0; i < soLuongDichVu; i++) {
            if (danhSachDichVu[i] != null && cungMa(danhSachDichVu[i].getMaDichVu(), target)) {
                DichVu old = danhSachDichVu[i];
                danhSachDichVu[i] = d;
                if (!ghiFile()) {
                    danhSachDichVu[i] = old;
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public boolean xoa(String ma) {
        if (rong(ma)) {
            return false;
        }
        String target = ma.trim();
        for (int i = 0; i < soLuongDichVu; i++) {
            if (danhSachDichVu[i] != null && cungMa(danhSachDichVu[i].getMaDichVu(), target)) {
                DichVu[] old = Arrays.copyOf(danhSachDichVu, soLuongDichVu);
                int n = soLuongDichVu;
                System.arraycopy(danhSachDichVu, i + 1, danhSachDichVu, i, --soLuongDichVu - i);
                danhSachDichVu[soLuongDichVu] = null;
                if (!ghiFile()) {
                    System.arraycopy(old, 0, danhSachDichVu, 0, n);
                    soLuongDichVu = n;
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public DichVu timTheoMa(String ma) {
        return timNoiBo(ma);
    }

    public DichVu[] timKiem(String key) {
        DichVu[] tam = new DichVu[soLuongDichVu];
        int dem = 0;
        if (!rong(key)) {
            String k = key.trim().toLowerCase();
            for (int i = 0; i < soLuongDichVu; i++) {
                DichVu d = danhSachDichVu[i];
                if (d != null && ((d.getMaDichVu() != null && d.getMaDichVu().toLowerCase().contains(k))
                        || (d.getTenDichVu() != null && d.getTenDichVu().toLowerCase().contains(k)))) {
                    tam[dem++] = d;
                }
            }
        }
        return Arrays.copyOf(tam, dem);
    }

    public DichVu[] timTheoTen(String key) {
        DichVu[] tam = new DichVu[soLuongDichVu];
        int dem = 0;
        if (!rong(key)) {
            String k = key.trim().toLowerCase();
            for (int i = 0; i < soLuongDichVu; i++) {
                DichVu d = danhSachDichVu[i];
                if (d != null && d.getTenDichVu() != null && d.getTenDichVu().toLowerCase().contains(k)) {
                    tam[dem++] = d;
                }
            }
        }
        return Arrays.copyOf(tam, dem);
    }

    public DichVu[] layDanhSach() {
        return Arrays.copyOf(danhSachDichVu, soLuongDichVu);
    }

    private static void chuanHoa(DichVu d) {
        d.setMaDichVu(d.getMaDichVu().trim());
        d.setTenDichVu(d.getTenDichVu().trim());
        d.setLoaiDichVu(d.getLoaiDichVu().trim());
        d.setDonViTinh(d.getDonViTinh().trim());
        if (rong(d.getTrangThai())) {
            d.setTrangThai(DichVu.TRANG_THAI_HOAT_DONG);
        } else {
            String tt = d.getTrangThai().trim();
            if (DichVu.TRANG_THAI_HOAT_DONG.equalsIgnoreCase(tt)) {
                d.setTrangThai(DichVu.TRANG_THAI_HOAT_DONG);
            } else if (DichVu.TRANG_THAI_NGUNG.equalsIgnoreCase(tt)) {
                d.setTrangThai(DichVu.TRANG_THAI_NGUNG);
            } else {
                d.setTrangThai(tt);
            }
        }
        if (d.getMoTa() != null) {
            d.setMoTa(d.getMoTa().trim());
        }
    }

    private static boolean hopLe(DichVu d) {
        return d != null && !rong(d.getMaDichVu()) && !rong(d.getTenDichVu()) && !rong(d.getLoaiDichVu())
                && !rong(d.getDonViTinh()) && d.getGia() != null && d.getGia().signum() > 0;
    }

    private static boolean cungMa(String a, String b) {
        return !rong(a) && !rong(b) && a.trim().equalsIgnoreCase(b.trim());
    }

    private static boolean rong(String s) {
        return s == null || s.trim().isEmpty();
    }
}