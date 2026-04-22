package com.bai5.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "benh_nhan")
public class BenhNhan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_benh_nhan", nullable = false, unique = true, length = 20)
    private String maBenhNhan;

    @Column(name = "ho_ten", nullable = false, length = 100)
    private String hoTen;

    @Column(name = "ngay_sinh")
    private LocalDate ngaySinh;

    @Column(name = "dia_chi", length = 255)
    private String diaChi;

    @OneToMany(mappedBy = "benhNhan", fetch = FetchType.LAZY)
    private List<DonThuoc> danhSachDonThuoc;

    public BenhNhan() {}

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getMaBenhNhan() { return maBenhNhan; }
    public void setMaBenhNhan(String maBenhNhan) { this.maBenhNhan = maBenhNhan; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public List<DonThuoc> getDanhSachDonThuoc() { return danhSachDonThuoc; }
    public void setDanhSachDonThuoc(List<DonThuoc> danhSachDonThuoc) { this.danhSachDonThuoc = danhSachDonThuoc; }
}