package model;

import java.math.BigDecimal;

public class DichVu {
    public static final String TRANG_THAI_HOAT_DONG = "DANG_HOAT_DONG";
    public static final String TRANG_THAI_NGUNG = "NGUNG_HOAT_DONG";

    private String maDichVu;
    private String tenDichVu;
    private String loaiDichVu;
    private String donViTinh;
    private BigDecimal gia;
    private String trangThai;
    private String moTa;

    public DichVu() {
        maDichVu = "";
        tenDichVu = "";
        loaiDichVu = "";
        donViTinh = "";
        gia = BigDecimal.ZERO;
        trangThai = TRANG_THAI_HOAT_DONG;
        moTa = "";
    }

    public DichVu(String maDichVu, String tenDichVu, String loaiDichVu, String donViTinh, BigDecimal gia,
            String trangThai, String moTa) {
        this.maDichVu = maDichVu;
        this.tenDichVu = tenDichVu;
        this.loaiDichVu = loaiDichVu;
        this.donViTinh = donViTinh;
        this.gia = gia;
        this.trangThai = trangThai;
        this.moTa = moTa;
    }

    public String getMaDichVu() {
        return maDichVu;
    }

    public void setMaDichVu(String v) {
        maDichVu = v;
    }

    public String getTenDichVu() {
        return tenDichVu;
    }

    public void setTenDichVu(String v) {
        tenDichVu = v;
    }

    public String getLoaiDichVu() {
        return loaiDichVu;
    }

    public void setLoaiDichVu(String v) {
        loaiDichVu = v;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String v) {
        donViTinh = v;
    }

    public BigDecimal getGia() {
        return gia;
    }

    public void setGia(BigDecimal v) {
        gia = v;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String v) {
        trangThai = v;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String v) {
        moTa = v;
    }

    @Override
    public String toString() {
        return "DichVu{maDichVu='" + maDichVu + "', tenDichVu='" + tenDichVu + "', loaiDichVu='" + loaiDichVu
                + "', donViTinh='" + donViTinh + "', gia=" + gia + ", trangThai='" + trangThai + "'}";
    }
}