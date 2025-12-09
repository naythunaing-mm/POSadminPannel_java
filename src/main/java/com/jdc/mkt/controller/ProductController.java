package com.jdc.mkt.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping("/product")
public class ProductController {

	@GetMapping("/form")
	String productForm() {
		return "product/form";
	}

	@GetMapping("/list")
	String productList() {
		return "product/list";
	}

	@PostMapping("/import/excel")
	public String importExcel(@RequestParam("file") MultipartFile file) {
		// productService.importExcel(file);
		return "redirect:/product/list";
	}

	@GetMapping("export/excel")
	public void exportExcel(HttpServletResponse response) throws IOException {
		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=products.xlsx");
		// productService.exportExcel(response.getOutputStream());
	}

	@GetMapping("/export/pdf")
	public void exportPdf(HttpServletResponse response) throws IOException {
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "attachment; filename=products.pdf");
		// productService.exportPdf(response.getOutputStream());
	}

}
