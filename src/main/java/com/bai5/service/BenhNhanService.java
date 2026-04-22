package com.bai5.service;

import com.bai5.model.BenhNhan;
import com.bai5.repository.BenhNhanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BenhNhanService {

	private final BenhNhanRepository benhNhanRepository;

	public BenhNhanService(BenhNhanRepository benhNhanRepository) {
		this.benhNhanRepository = benhNhanRepository;
	}

	public List<BenhNhan> getAll() {
		return benhNhanRepository.findAll();
	}

	public BenhNhan getById(Integer id) {
		return benhNhanRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Khong tim thay benh nhan voi id = " + id));
	}
}
