package com.bai5.service;

import com.bai5.model.DonThuoc;
import com.bai5.model.DonThuocForm;
import com.bai5.repository.DonThuocRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonThuocService {

	private final DonThuocRepository donThuocRepository;
	private final BenhNhanService benhNhanService;
	private final ThuocService thuocService;

	public DonThuocService(DonThuocRepository donThuocRepository,
						  BenhNhanService benhNhanService,
						  ThuocService thuocService) {
		this.donThuocRepository = donThuocRepository;
		this.benhNhanService = benhNhanService;
		this.thuocService = thuocService;
	}

	public List<DonThuoc> getAll() {
		return donThuocRepository.findAll();
	}

	public List<DonThuoc> searchByMaBenhNhan(String maBenhNhan) {
		if (maBenhNhan == null || maBenhNhan.isBlank()) {
			return List.of();
		}
		return donThuocRepository.findByMaBenhNhan(maBenhNhan);
	}

	public DonThuoc getById(Integer id) {
		return donThuocRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Khong tim thay don thuoc voi id = " + id));
	}

	public void create(DonThuocForm form) {
		validateForm(form);
		DonThuoc donThuoc = mapFormToEntity(new DonThuoc(), form);
		donThuocRepository.save(donThuoc);
	}

	public void update(Integer id, DonThuocForm form) {
		validateForm(form);
		DonThuoc existing = getById(id);
		DonThuoc updated = mapFormToEntity(existing, form);
		donThuocRepository.update(updated);
	}

	public void delete(Integer id) {
		donThuocRepository.deleteById(id);
	}

	public DonThuocForm toForm(DonThuoc donThuoc) {
		DonThuocForm form = new DonThuocForm();
		form.setBenhNhanId(donThuoc.getBenhNhan().getId());
		form.setThuocId(donThuoc.getThuoc().getId());
		form.setSoLuong(donThuoc.getSoLuong());
		form.setNgayKe(donThuoc.getNgayKe());
		form.setGhiChu(donThuoc.getGhiChu());
		return form;
	}

	private DonThuoc mapFormToEntity(DonThuoc donThuoc, DonThuocForm form) {
		donThuoc.setBenhNhan(benhNhanService.getById(form.getBenhNhanId()));
		donThuoc.setThuoc(thuocService.getById(form.getThuocId()));
		donThuoc.setSoLuong(form.getSoLuong());
		donThuoc.setNgayKe(form.getNgayKe());
		donThuoc.setGhiChu(form.getGhiChu());
		return donThuoc;
	}

	private void validateSoLuong(Integer soLuong) {
		if (soLuong == null || soLuong < 0) {
			throw new IllegalArgumentException("So luong thuoc khong duoc am");
		}
	}

	private void validateForm(DonThuocForm form) {
		if (form.getBenhNhanId() == null) {
			throw new IllegalArgumentException("Ban phai chon benh nhan");
		}
		if (form.getThuocId() == null) {
			throw new IllegalArgumentException("Ban phai chon thuoc");
		}
		validateSoLuong(form.getSoLuong());
		if (form.getNgayKe() == null) {
			throw new IllegalArgumentException("Ngay ke khong duoc de trong");
		}
	}
}
