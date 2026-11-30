package ui;

import java.io.BufferedReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Locale;
import model.TinhTrangPhong;
import model.TrangThaiThanhToan;
import service.QLDichVu;
import service.QLHoaDon;
import service.QLKhachHang;
import service.QLPhong;
import service.QLThongKe;
import service.QLThongKe.DongThongKe;
import util.ConsoleInput;

public class ThongKeUI {

    private final BufferedReader reader;
    private final QLThongKe qlThongKe;

    public ThongKeUI() {
        this(ConsoleInput.getReader());
    }

    public ThongKeUI(BufferedReader reader) {
        this(reader, new QLThongKe(
                new QLHoaDon(),
                new QLPhong(),
                new QLKhachHang(),
                new QLDichVu()
        ));
    }

    public ThongKeUI(QLThongKe qlThongKe) {
        this(ConsoleInput.getReader(), qlThongKe);
    }

    public ThongKeUI(BufferedReader reader, QLThongKe qlThongKe) {
        this.reader = reader;
        this.qlThongKe = qlThongKe;
    }

    public void menuThongKe() {
        int chon;

        do {
            System.out.println("\n===== MENU THONG KE =====");
            System.out.println("1. Thong ke phong");
            System.out.println("2. Thong ke khach hang");
            System.out.println("3. Thong ke dich vu");
            System.out.println("4. Thong ke hoa don / doanh thu");
            System.out.println("5. Bao cao tong hop");
            System.out.println("0. Quay lai");
            System.out.print("Nhap lua chon: ");

            try {
                chon = Integer.parseInt(ConsoleInput.readLine(reader).trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
                chon = -1;
                continue;
            }

            switch (chon) {
                case 1 -> thongKePhong();
                case 2 -> thongKeKhachHang();
                case 3 -> thongKeDichVu();
                case 4 -> thongKeHoaDon();
                case 5 -> baoCaoTongHop();
                case 0 -> System.out.println("Quay lai menu!");
                default -> System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);
    }

    private void thongKePhong() {
        System.out.println("\n--- THONG KE PHONG ---");
        System.out.println("Tong so phong: " + qlThongKe.tongSoPhong());

        for (TinhTrangPhong tt : TinhTrangPhong.values()) {
            System.out.println("- Phong trang thai [" + tt + "]: "
                    + qlThongKe.demPhongTheoTrangThai(tt));
        }
    }

    private void thongKeKhachHang() {
        System.out.println("\n--- THONG KE KHACH HANG ---");
        System.out.println("Tong so khach hang: " + qlThongKe.tongSoKhachHang());
        System.out.println("- Khach hang [Thuong]: " + qlThongKe.demKhachHangTheoLoai("Thuong"));
        System.out.println("- Khach hang [VIP]   : " + qlThongKe.demKhachHangTheoLoai("VIP"));
    }

    private void thongKeDichVu() {
        System.out.println("\n--- THONG KE DICH VU ---");
        System.out.println("Tong so dich vu dang hoat dong: "
                + qlThongKe.tongSoDichVuHoatDong());
    }

    private void thongKeHoaDon() {
        System.out.println("\n--- THONG KE HOA DON & DOANH THU ---");
        System.out.println("Tong so hoa don: " + qlThongKe.tongSoHoaDon());
        for (TrangThaiThanhToan tt : TrangThaiThanhToan.values()) {
            System.out.println("- Hoa don [" + tt + "]: "
                    + qlThongKe.demHoaDonTheoTrangThai(tt));
        }
        System.out.println("- Doanh thu phong (truoc giam gia)  : " + qlThongKe.tinhTongDoanhThuPhong().toPlainString() + " VND");
        System.out.println("- Doanh thu dich vu (truoc giam gia): " + qlThongKe.tinhTongDoanhThuDichVu().toPlainString() + " VND");
        System.out.println("- Tong giam gia                     : " + qlThongKe.tinhTongGiamGia().toPlainString() + " VND");
        System.out.println("- Tong doanh thu thuc thu           : " + qlThongKe.tinhTongDoanhThu().toPlainString() + " VND");
    }

    private void baoCaoTongHop() {
        int chon;

        do {
            System.out.println("\n========= BAO CAO TONG HOP =========");
            System.out.println("1. Thong ke theo tuan");
            System.out.println("2. Thong ke theo thang");
            System.out.println("3. Thong ke theo quy");
            System.out.println("4. Thong ke theo nam");
            System.out.println("0. Quay lai");
            System.out.print("Nhap lua chon: ");

            try {
                chon = Integer.parseInt(ConsoleInput.readLine(reader).trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
                chon = -1;
                continue;
            }

            switch (chon) {
                case 1 -> baoCaoTheoTuan();
                case 2 -> baoCaoTheoThang();
                case 3 -> baoCaoTheoQuy();
                case 4 -> baoCaoTheoNam();
                case 0 -> System.out.println("Quay lai menu thong ke!");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void baoCaoTheoTuan() {
        LocalDate homNay = LocalDate.now();
        int nam = nhapSoTrongKhoang(
                "Nhap nam (Enter de dung " + homNay.getYear() + "): ",
                2000, 2100, homNay.getYear());
        int thang = nhapSoTrongKhoang(
                "Nhap thang 1-12 (Enter de dung " + homNay.getMonthValue() + "): ",
                1, 12, homNay.getMonthValue());

        DongThongKe[] ds = qlThongKe.thongKeTheoTuan(nam, thang);
        inBangThongKe(
                String.format("BANG THONG KE THEO TUAN - THANG %02d/%d", thang, nam),
                "Tuan",
                ds);
    }

    private void baoCaoTheoThang() {
        int namMacDinh = LocalDate.now().getYear();
        int nam = nhapSoTrongKhoang(
                "Nhap nam (Enter de dung " + namMacDinh + "): ",
                2000, 2100, namMacDinh);

        DongThongKe[] ds = qlThongKe.thongKeTheoThang(nam);
        inBangThongKe("BANG THONG KE THEO THANG - NAM " + nam, "Thang", ds);
    }

    private void baoCaoTheoQuy() {
        int namMacDinh = LocalDate.now().getYear();
        int nam = nhapSoTrongKhoang(
                "Nhap nam (Enter de dung " + namMacDinh + "): ",
                2000, 2100, namMacDinh);

        DongThongKe[] ds = qlThongKe.thongKeTheoQuy(nam);
        inBangThongKe("BANG THONG KE THEO QUY - NAM " + nam, "Quy", ds);
    }

    private void baoCaoTheoNam() {
        DongThongKe[] ds = qlThongKe.thongKeTheoNam();
        if (ds == null || ds.length == 0) {
            System.out.println("\nChua co du lieu hoa don de thong ke theo nam.");
            return;
        }
        inBangThongKe("BANG THONG KE THEO NAM", "Nam", ds);
    }

    private int nhapSoTrongKhoang(String thongBao, int min, int max, int macDinh) {
        while (true) {
            System.out.print(thongBao);
            String s = ConsoleInput.readLine(reader).trim();
            if (s.isEmpty()) {
                return macDinh;
            }
            try {
                int val = Integer.parseInt(s);
                if (val >= min && val <= max) {
                    return val;
                }
                System.out.println("Gia tri phai nam trong khoang " + min + " - " + max + "!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen hop le!");
            }
        }
    }

    private String dinhDangTien(BigDecimal soTien) {
        BigDecimal giaTri = soTien == null ? BigDecimal.ZERO : soTien;
        return String.format(Locale.US, "%,.0f", giaTri);
    }

    private void inBangThongKe(String tieuDe, String tenCotKy, DongThongKe[] ds) {
        String duongKe = "-".repeat(114);
        System.out.println("\n" + tieuDe);
        System.out.println(duongKe);
        System.out.printf(
                "%-22s | %7s | %6s | %15s | %15s | %15s | %16s%n",
                tenCotKy, "Tong HD", "Da TT", "Tien phong", "Tien dich vu", "Giam gia", "Doanh thu");
        System.out.println(duongKe);

        int tongHD = 0;
        int tongDaTT = 0;
        BigDecimal tongPhong = BigDecimal.ZERO;
        BigDecimal tongDV = BigDecimal.ZERO;
        BigDecimal tongGiamGia = BigDecimal.ZERO;
        BigDecimal tongDoanhThu = BigDecimal.ZERO;

        for (DongThongKe d : ds) {
            if (d == null) {
                continue;
            }
            System.out.printf(
                    "%-22s | %7d | %6d | %15s | %15s | %15s | %16s%n",
                    d.getNhan(),
                    d.getTongHoaDon(),
                    d.getHoaDonDaThanhToan(),
                    dinhDangTien(d.getDoanhThuPhong()),
                    dinhDangTien(d.getDoanhThuDichVu()),
                    dinhDangTien(d.getTongGiamGia()),
                    dinhDangTien(d.getDoanhThuThucThu()));

            tongHD += d.getTongHoaDon();
            tongDaTT += d.getHoaDonDaThanhToan();
            tongPhong = tongPhong.add(d.getDoanhThuPhong());
            tongDV = tongDV.add(d.getDoanhThuDichVu());
            tongGiamGia = tongGiamGia.add(d.getTongGiamGia());
            tongDoanhThu = tongDoanhThu.add(d.getDoanhThuThucThu());
        }

        System.out.println(duongKe);
        System.out.printf(
                "%-22s | %7d | %6d | %15s | %15s | %15s | %16s%n",
                "TONG CONG",
                tongHD,
                tongDaTT,
                dinhDangTien(tongPhong),
                dinhDangTien(tongDV),
                dinhDangTien(tongGiamGia),
                dinhDangTien(tongDoanhThu));
        System.out.println(duongKe);
        System.out.println("(Don vi tinh: VND)");
    }
}
