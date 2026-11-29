
package ui;

import INTERFACE.IPhong;
import java.io.BufferedReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import model.Phong;
import model.PhongThuong;
import model.PhongVIP;
import model.TinhTrangPhong;
import service.QLPhong;
import util.ConsoleInput;

public class PhongUI {
    private static final String DUONG_KE = "-".repeat(120);

    private Phong[] dsPhong;
    private Phong[] dsPhongMoi;
    private int soLuong = 0;

    private final BufferedReader reader;
    private final IPhong qlPhong;

    public PhongUI(BufferedReader reader) {
        this.reader = reader;
        this.qlPhong = new QLPhong();
    }

    public PhongUI() {
        this(ConsoleInput.getReader());
    }

    // ================= MENU =================

    public void menuPhong() {
        int chon;

        do {
            System.out.println("\n======================================");
            System.out.println("       QUAN LY PHONG KHACH SAN");
            System.out.println("======================================");
            System.out.println("1. Them phong");
            System.out.println("2. Hien thi danh sach phong");
            System.out.println("3. Tim phong theo ma");
            System.out.println("4. Tim phong theo tinh trang");
            System.out.println("5. Sua thong tin phong");
            System.out.println("6. Xoa phong");
            System.out.println("7. Dem tong so phong");
            System.out.println("8. Thong ke phong theo tinh trang");
            System.out.println("9. Tim phong trong theo ngay");
            System.out.println("10. Loc phong theo loai (Thuong / VIP)");
            System.out.println("11. Them nhieu phong cung luc");
            System.out.println("0. Thoat");
            System.out.println("======================================");

            chon = nhapSoNguyen("Nhap lua chon: ");

            switch (chon) {
                case 1 -> themPhong();
                case 2 -> hienThiDanhSachPhong();
                case 3 -> timPhongTheoMa();
                case 4 -> timPhongTheoTinhTrang();
                case 5 -> suaPhong();
                case 6 -> xoaPhong();
                case 7 -> demTongSoPhong();
                case 8 -> thongKePhongTheoTinhTrang();
                case 9 -> timPhongTrong();
                case 10 -> locPhongTheoLoai();
                case 11 -> themNhieuPhong();
                case 0 -> System.out.println("Thoat quan ly phong!");
                default -> System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);
    }

    // ================= NHAP DU LIEU =================

    private String nhapChuoi(String thongBao) {
        while (true) {
            System.out.print(thongBao);

            String s = ConsoleInput.readLine(reader).trim();

            if (!s.isEmpty()) {
                return s;
            }

            System.out.println("Khong duoc de trong!");
        }
    }

    private int nhapSoNguyen(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Integer.parseInt(ConsoleInput.readLine(reader).trim());

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }

    private int nhapSoNguyenDuong(String thongBao) {
        while (true) {
            int so = nhapSoNguyen(thongBao);

            if (so > 0) {
                return so;
            }

            System.out.println("Gia tri phai lon hon 0!");
        }
    }

    private BigDecimal nhapGia(String thongBao, BigDecimal macDinh) {
        while (true) {
            System.out.print(thongBao);

            String s = ConsoleInput.readLine(reader).trim();

            if (s.isEmpty() && macDinh != null) {
                return macDinh;
            }

            try {
                BigDecimal gia = new BigDecimal(s);

                if (gia.signum() > 0) {
                    return gia;
                }

                System.out.println("Gia phai lon hon 0!");

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le!");
            }
        }
    }

    private LocalDate nhapNgay(String thongBao) {
        while (true) {
            System.out.print(thongBao);

            try {
                return LocalDate.parse(ConsoleInput.readLine(reader).trim());

            } catch (DateTimeParseException e) {
                System.out.println(
                        "Sai dinh dang ngay (yyyy-MM-dd, VD: 2026-11-30)!");
            }
        }
    }

    private int nhapLoaiPhong() {
        while (true) {
            System.out.println("\n--- LOAI PHONG ---");
            System.out.println("1. Phong thuong");
            System.out.println("2. Phong VIP");

            int chon = nhapSoNguyen("Chon loai phong: ");

            if (chon == 1 || chon == 2) {
                return chon;
            }

            System.out.println("Lua chon khong hop le!");
        }
    }

    private TinhTrangPhong nhapTinhTrang(TinhTrangPhong... choPhep) {

        TinhTrangPhong[] ds = (choPhep == null || choPhep.length == 0)
                ? TinhTrangPhong.values()
                : choPhep;

        while (true) {
            System.out.println("\n--- TINH TRANG PHONG ---");

            for (int i = 0; i < ds.length; i++) {
                System.out.println((i + 1) + ". " + ds[i]);
            }

            int chon = nhapSoNguyen("Chon tinh trang: ");

            if (chon >= 1 && chon <= ds.length) {
                return ds[chon - 1];
            }

            System.out.println("Lua chon khong hop le!");
        }
    }

    // ================= IN BANG =================

    private void inBang(Phong[] ds) {

        System.out.println(DUONG_KE);

        System.out.printf(
                "%-5s %-10s %-15s %-8s %-14s %-10s %-18s %-18s %-14s%n",
                "STT",
                "Ma phong",
                "Ten phong",
                "Loai",
                "Gia phong",
                "So nguoi",
                "Tinh trang",
                "Giuong/Dien tich",
                "Tien ich");

        System.out.println(DUONG_KE);

        for (int i = 0; i < ds.length; i++) {

            if (ds[i] != null) {
                inThongTinPhong(i + 1, ds[i]);
            }
        }

        System.out.println(DUONG_KE);
    }

    private void inThongTinPhong(int stt, Phong p) {
        p.xuatDongBang(stt);
    }

    // ================= THEM PHONG =================

    private boolean daCoMaTrongMang(Phong[] ds, int soPhanTu, String maPhong) {
        for (int i = 0; i < soPhanTu; i++) {
            if (ds[i] != null && ds[i].getMaPhong() != null
                    && ds[i].getMaPhong().equalsIgnoreCase(maPhong)) {
                return true;
            }
        }
        return false;
    }

    private boolean daCoTenTrongMang(Phong[] ds, int soPhanTu, String tenPhong) {
        for (int i = 0; i < soPhanTu; i++) {
            if (ds[i] != null && ds[i].getTenPhong() != null
                    && ds[i].getTenPhong().equalsIgnoreCase(tenPhong)) {
                return true;
            }
        }
        return false;
    }

    public void themPhong() {

        System.out.println("\n========== THEM PHONG ==========");

        String maPhong = nhapChuoi("Nhap ma phong: ").toUpperCase();

        while (qlPhong.timPhongTheoMa(maPhong) != null) {

            System.out.println("Ma phong da ton tai!");

            maPhong = nhapChuoi("Nhap ma phong khac: ").toUpperCase();
        }

        String tenPhong = nhapChuoi("Nhap ten phong: ");
        while (qlPhong.timPhongTheoTen(tenPhong)) {
            System.out.println("Ten phong da ton tai!");
            tenPhong = nhapChuoi("Nhap ten phong khac: ");
        }

        int loaiPhong = nhapLoaiPhong();
        Phong phong;
        if (loaiPhong == 1) {
            phong = new PhongThuong();
        } else {
            phong = new PhongVIP();
        }
        phong.nhap(reader, maPhong, tenPhong);

        if (qlPhong.themPhong(phong)) {
            System.out.println("Them phong thanh cong!");
            phong.xuat();
        } else {
            System.out.println("Them phong that bai!");
        }
    }

    public void themNhieuPhong() {
        System.out.println("\n========== THEM NHIEU PHONG ==========");

        soLuong = nhapSoNguyenDuong("Nhap so luong phong muon them: ");

        dsPhongMoi = new Phong[soLuong];

        for (int i = 0; i < soLuong; i++) {
            System.out.println("\n--- Nhap phong thu " + (i + 1) + "/" + soLuong + " ---");

            String maPhong = nhapChuoi("Nhap ma phong: ").toUpperCase();
            while (qlPhong.timPhongTheoMa(maPhong) != null || daCoMaTrongMang(dsPhongMoi, i, maPhong)) {
                System.out.println("Ma phong da ton tai!");
                maPhong = nhapChuoi("Nhap ma phong khac: ").toUpperCase();
            }

            String tenPhong = nhapChuoi("Nhap ten phong: ");
            while (qlPhong.timPhongTheoTen(tenPhong) || daCoTenTrongMang(dsPhongMoi, i, tenPhong)) {
                System.out.println("Ten phong da ton tai!");
                tenPhong = nhapChuoi("Nhap ten phong khac: ");
            }

            int loaiPhong = nhapLoaiPhong();
            if (loaiPhong == 1) {
                dsPhongMoi[i] = new PhongThuong();
            } else {
                dsPhongMoi[i] = new PhongVIP();
            }
            dsPhongMoi[i].nhap(reader, maPhong, tenPhong);
        }

        System.out.println("\n--- KET QUA LUU ---");
        int thanhCong = 0;
        for (int i = 0; i < soLuong; i++) {
            if (qlPhong.themPhong(dsPhongMoi[i])) {
                thanhCong++;
                System.out.println("Da luu phong #" + (i + 1) + " (" + dsPhongMoi[i].getLoaiPhong() + "):");
                dsPhongMoi[i].xuat();
            } else {
                System.out.println("Khong the luu phong " + dsPhongMoi[i].getMaPhong()
                        + " (trung ma/ten, danh sach day hoac khong hop le)!");
            }
        }
        System.out.println("Tong ket: Da luu thanh cong " + thanhCong + "/" + soLuong + " phong.");
    }
    // ================= HIEN THI =================

    public void hienThiDanhSachPhong() {

        System.out.println("\n========== DANH SACH PHONG ==========");

        dsPhong = qlPhong.layDanhSachPhong();

        if (dsPhong == null || dsPhong.length == 0) {
            System.out.println("Danh sach phong trong!");
            return;
        }

        inBang(dsPhong);

        System.out.println("Tong so phong: " + dsPhong.length);
    }

    // ================= TIM PHONG THEO MA =================

    public void timPhongTheoMa() {

        System.out.println("\n========== TIM PHONG THEO MA ==========");

        String ma = nhapChuoi("Nhap ma phong can tim: ");

        Phong phong = qlPhong.timPhongTheoMa(ma);

        if (phong == null) {
            System.out.println("Khong tim thay phong!");
            return;
        }

        inBang(new Phong[] { phong });

        System.out.println("Thong tin chi tiet:");
        phong.xuat();
    }

    // ================= TIM THEO TINH TRANG =================

    public void timPhongTheoTinhTrang() {

        System.out.println(
                "\n========== TIM PHONG THEO TINH TRANG ==========");

        TinhTrangPhong tt = nhapTinhTrang();

        dsPhong = qlPhong.layDanhSachPhongTheoTinhTrang(tt);

        if (dsPhong == null || dsPhong.length == 0) {
            System.out.println("Khong co phong nao co tinh trang nay!");
            return;
        }

        inBang(dsPhong);

        System.out.println("So phong tim thay: " + dsPhong.length);
    }

    // ================= TIM PHONG TRONG =================

    public void timPhongTrong() {

        System.out.println(
                "\n========== TIM PHONG TRONG THEO NGAY ==========");

        LocalDate nhan = nhapNgay(
                "Nhap ngay nhan phong (yyyy-MM-dd): ");

        LocalDate tra = nhapNgay(
                "Nhap ngay tra phong (yyyy-MM-dd): ");

        if (tra.isBefore(nhan)) {
            System.out.println("Ngay tra khong duoc truoc ngay nhan!");
            return;
        }

        dsPhong = qlPhong.layPhongTrong(nhan, tra);

        if (dsPhong == null || dsPhong.length == 0) {
            System.out.println(
                    "Khong co phong trong trong khoang thoi gian nay!");
            return;
        }

        inBang(dsPhong);

        System.out.println("So phong trong: " + dsPhong.length);
    }

    // ================= LOC THEO LOAI PHONG =================

    public void locPhongTheoLoai() {
        System.out.println("\n========== LOC PHONG THEO LOAI ==========");
        int loai = nhapLoaiPhong();
        dsPhong = (loai == 1)
                ? qlPhong.layDanhSachPhongThuong()
                : qlPhong.layDanhSachPhongVIP();
        if (dsPhong == null || dsPhong.length == 0) {
            System.out.println("Khong co phong thuoc loai nay!");
            return;
        }
        inBang(dsPhong);
        System.out.println("So phong tim thay: " + dsPhong.length);
    }

    // ================= SAO CHEP PHONG =================

    private Phong saoChepPhong(Phong cu) {
        return cu == null ? null : cu.saoChep();
    }

    // ================= SUA PHONG =================

    public void suaPhong() {

        System.out.println("\n========== SUA THONG TIN PHONG ==========");

        String ma = nhapChuoi("Nhap ma phong can sua: ");

        Phong cu = qlPhong.timPhongTheoMa(ma);

        if (cu == null) {
            System.out.println("Khong tim thay phong!");
            return;
        }

        boolean choDoiTinhTrang = cu.getTinhTrang() == TinhTrangPhong.TRONG
                || cu.getTinhTrang() == TinhTrangPhong.DANG_BAO_TRI;

        Phong moi = saoChepPhong(cu);

        if (moi == null) {
            System.out.println("Khong the sao chep loai phong nay!");
            return;
        }

        while (true) {

            System.out.println("\nThong tin dang chinh sua:");
            inBang(new Phong[] { moi });

            System.out.println("\n--- CHON MUC CAN SUA ---");
            System.out.println("1. Ten phong");
            System.out.println("2. Gia phong");
            System.out.println("3. So nguoi");
            System.out.println("4. Tinh trang");
            System.out.println("5. Thong tin rieng (" + moi.getLoaiPhong() + ")");
            System.out.println("6. Luu thay doi");
            System.out.println("0. Huy");

            int chon = nhapSoNguyen("Chon: ");

            switch (chon) {

                case 1 -> {
                    String tenMoi = nhapChuoi("Nhap ten phong moi: ");
                    while (!tenMoi.equalsIgnoreCase(cu.getTenPhong()) && qlPhong.timPhongTheoTen(tenMoi)) {
                        System.out.println("Ten phong da ton tai o phong khac!");
                        tenMoi = nhapChuoi("Nhap ten phong khac: ");
                    }
                    moi.setTenPhong(tenMoi);
                }

                case 2 -> {
                    moi.setGiaPhong(
                            nhapGia("Nhap gia phong moi: ", null));
                }

                case 3 -> {
                    moi.setSoNguoi(
                            nhapSoNguyenDuong("Nhap so nguoi moi: "));
                }

                case 4 -> {

                    if (choDoiTinhTrang) {

                        moi.setTinhTrang(
                                nhapTinhTrang(
                                        TinhTrangPhong.TRONG,
                                        TinhTrangPhong.DANG_BAO_TRI));

                    } else {

                        System.out.println(
                                "Phong dang " + cu.getTinhTrang()
                                        + ": tinh trang do nghiep vu dat phong quan ly!");
                    }
                }

                case 5 -> {
                    moi.suaThongTinRieng(reader);
                }

                case 6 -> {

                    if (qlPhong.suaPhong(moi)) {
                        System.out.println("Cap nhat phong thanh cong!");
                        return;
                    }
                    System.out.println("Cap nhat phong that bai! Vui long kiem tra lai thong tin.");
                }

                case 0 -> {
                    System.out.println("Da huy thao tac sua!");
                    return;
                }

                default -> System.out.println("Lua chon khong hop le!");
            }
        }
    }

    // ================= XOA PHONG =================

    public void xoaPhong() {

        System.out.println("\n========== XOA PHONG ==========");

        String ma = nhapChuoi("Nhap ma phong can xoa: ");

        Phong phong = qlPhong.timPhongTheoMa(ma);

        if (phong == null) {
            System.out.println("Khong tim thay phong!");
            return;
        }

        System.out.println("\nThong tin phong can xoa:");

        inBang(new Phong[] { phong });

        System.out.print("\nBan co chac chan muon xoa? (Y/N): ");

        String xacNhan = ConsoleInput.readLine(reader).trim();

        if (xacNhan.equalsIgnoreCase("Y")) {

            if (qlPhong.xoaPhong(phong.getMaPhong())) {
                System.out.println("Xoa phong thanh cong!");
            } else {
                System.out.println("Xoa phong that bai!");
            }

        } else {
            System.out.println("Da huy thao tac xoa!");
        }
    }

    // ================= THONG KE =================

    public void demTongSoPhong() {

        System.out.println("\n========== THONG KE PHONG ==========");

        System.out.println(
                "Tong so phong hien co: "
                        + qlPhong.demSoLuongPhong());
    }

    public void thongKePhongTheoTinhTrang() {

        System.out.println(
                "\n========== THONG KE THEO TINH TRANG ==========");

        for (TinhTrangPhong tt : TinhTrangPhong.values()) {

            System.out.println( tt + ": "+ qlPhong.demSoLuongPhongTheoTinhTrang(tt)+ " phong");
        }

        System.out.println("--------------------------------------");

        System.out.println(
                "Tong so phong: " + qlPhong.demSoLuongPhong());
    }
}