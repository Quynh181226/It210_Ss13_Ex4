package com.bai5.service;

import com.bai5.model.Thuoc;
import com.bai5.repository.ThuocRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ThuocService {

	private final ThuocRepository thuocRepository;

	public ThuocService(ThuocRepository thuocRepository) {
		this.thuocRepository = thuocRepository;
	}

	public List<Thuoc> getAll() {
		return thuocRepository.findAll();
	}

	public Thuoc getById(Integer id) {
		return thuocRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Khong tim thay thuoc voi id = " + id));
	}
}
