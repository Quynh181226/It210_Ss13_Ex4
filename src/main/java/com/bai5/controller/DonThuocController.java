package com.bai5.controller;

import com.bai5.model.DonThuocForm;
import com.bai5.service.BenhNhanService;
import com.bai5.service.DonThuocService;
import com.bai5.service.ThuocService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DonThuocController {

	private final DonThuocService donThuocService;
	private final BenhNhanService benhNhanService;
	private final ThuocService thuocService;

	public DonThuocController(DonThuocService donThuocService,
							  BenhNhanService benhNhanService,
							  ThuocService thuocService) {
		this.donThuocService = donThuocService;
		this.benhNhanService = benhNhanService;
		this.thuocService = thuocService;






	}

	@GetMapping("/")
	public String home() {
		return "redirect:/don-thuoc";
	}

	@GetMapping("/don-thuoc")
	public String list(Model model) {
		model.addAttribute("pageTitle", "Danh sach don thuoc");
		model.addAttribute("donThuocs", donThuocService.getAll());
		return "don-thuoc/list";
	}

	@GetMapping("/don-thuoc/add")
	public String showAddForm(Model model) {
		if (!model.containsAttribute("form")) {
			model.addAttribute("form", new DonThuocForm());
		}
		loadMasterData(model);
		model.addAttribute("pageTitle", "Them don thuoc");
		model.addAttribute("isEdit", false);
		return "don-thuoc/add";
	}

	@PostMapping("/don-thuoc/add")
	public String add(@ModelAttribute("form") DonThuocForm form,
					  BindingResult bindingResult,
					  Model model,
					  RedirectAttributes redirectAttributes) {
		validateForm(form, bindingResult);
		if (bindingResult.hasErrors()) {
			loadMasterData(model);
			model.addAttribute("pageTitle", "Them don thuoc");
			model.addAttribute("isEdit", false);
			return "don-thuoc/add";
		}

		try {
			donThuocService.create(form);
			redirectAttributes.addFlashAttribute("successMessage", "Them don thuoc thanh cong");
			return "redirect:/don-thuoc";
		} catch (IllegalArgumentException ex) {
			loadMasterData(model);
			model.addAttribute("pageTitle", "Them don thuoc");
			model.addAttribute("isEdit", false);
			model.addAttribute("errorMessage", ex.getMessage());
			return "don-thuoc/add";
		}
	}

	@GetMapping("/don-thuoc/edit/{id}")
	public String showEditForm(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
		try {
			model.addAttribute("form", donThuocService.toForm(donThuocService.getById(id)));
			loadMasterData(model);
			model.addAttribute("pageTitle", "Cap nhat don thuoc");
			model.addAttribute("isEdit", true);
			model.addAttribute("donThuocId", id);
			return "don-thuoc/add";
		} catch (IllegalArgumentException ex) {
			redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
			return "redirect:/don-thuoc";
		}
	}

	@PostMapping("/don-thuoc/edit/{id}")
	public String update(@PathVariable Integer id,
						 @ModelAttribute("form") DonThuocForm form,
						 BindingResult bindingResult,
						 Model model,
						 RedirectAttributes redirectAttributes) {
		validateForm(form, bindingResult);
		if (bindingResult.hasErrors()) {
			loadMasterData(model);
			model.addAttribute("pageTitle", "Cap nhat don thuoc");
			model.addAttribute("isEdit", true);
			model.addAttribute("donThuocId", id);
			return "don-thuoc/add";
		}

		try {
			donThuocService.update(id, form);
			redirectAttributes.addFlashAttribute("successMessage", "Cap nhat don thuoc thanh cong");
			return "redirect:/don-thuoc";
		} catch (IllegalArgumentException ex) {
			loadMasterData(model);
			model.addAttribute("pageTitle", "Cap nhat don thuoc");
			model.addAttribute("isEdit", true);
			model.addAttribute("donThuocId", id);
			model.addAttribute("errorMessage", ex.getMessage());
			return "don-thuoc/add";
		}
	}

	@PostMapping("/don-thuoc/delete/{id}")
	public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
		donThuocService.delete(id);
		redirectAttributes.addFlashAttribute("successMessage", "Da xoa don thuoc");
		return "redirect:/don-thuoc";
	}

	@GetMapping("/don-thuoc/search")
	public String search(@RequestParam(name = "maBenhNhan", required = false) String maBenhNhan, Model model) {
		model.addAttribute("pageTitle", "Tim kiem don thuoc");
		model.addAttribute("keyword", maBenhNhan == null ? "" : maBenhNhan);
		model.addAttribute("searchResults", donThuocService.searchByMaBenhNhan(maBenhNhan));
		return "don-thuoc/search";
	}

	private void loadMasterData(Model model) {
		model.addAttribute("benhNhans", benhNhanService.getAll());
		model.addAttribute("thuocs", thuocService.getAll());
	}

	private void validateForm(DonThuocForm form, BindingResult bindingResult) {
		if (form.getBenhNhanId() == null) {
			bindingResult.rejectValue("benhNhanId", "required", "Ban phai chon benh nhan");
		}
		if (form.getThuocId() == null) {
			bindingResult.rejectValue("thuocId", "required", "Ban phai chon thuoc");
		}
		if (form.getSoLuong() == null) {
			bindingResult.rejectValue("soLuong", "required", "So luong khong duoc de trong");
		} else if (form.getSoLuong() < 0) {
			bindingResult.rejectValue("soLuong", "min", "So luong khong duoc am");
		}
		if (form.getNgayKe() == null) {
			bindingResult.rejectValue("ngayKe", "required", "Ngay ke khong duoc de trong");
		}
	}
}
