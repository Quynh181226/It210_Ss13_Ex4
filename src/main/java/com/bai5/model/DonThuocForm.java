package com.bai5.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class DonThuocForm {

    private Integer benhNhanId;

    private Integer thuocId;

    private Integer soLuong;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate ngayKe;

    private String ghiChu;

    public Integer getBenhNhanId() {
        return benhNhanId;
    }

    public void setBenhNhanId(Integer benhNhanId) {
        this.benhNhanId = benhNhanId;
    }

    public Integer getThuocId() {
        return thuocId;
    }

    public void setThuocId(Integer thuocId) {
        this.thuocId = thuocId;
    }

    public Integer getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }

    public LocalDate getNgayKe() {
        return ngayKe;
    }

    public void setNgayKe(LocalDate ngayKe) {
        this.ngayKe = ngayKe;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
}


