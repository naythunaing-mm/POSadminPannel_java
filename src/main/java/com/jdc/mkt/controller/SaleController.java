package com.jdc.mkt.controller;

import java.io.OutputStream;
import java.util.UUID;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;


import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping("/sale")
public class SaleController {

	@GetMapping("/form")
	String saleForm() {
		return "sale/form";
	}

	@GetMapping("/list")
	String saleList() {
		return "sale/list";
	}

	@GetMapping("/detail")
	String saleDetail() {
		return "sale/detail";
	}
	
	@GetMapping("/print/{id}")
	public void printSaleVoucher(@PathVariable UUID id, HttpServletResponse response) throws Exception {

	    response.setContentType("application/pdf");
	    response.setHeader("Content-Disposition", "attachment; filename=sale_voucher.pdf");

	    OutputStream out = response.getOutputStream();

	    out.write("SALE VOUCHER PDF COMING SOON".getBytes());

	    out.close();
	}
	
	@PostMapping("/upload-excel")
	public String uploadExcel(@RequestParam("file") MultipartFile file) {
	   // saleService.importExcel(file);
	    return "redirect:/sale/list";
	}

	@GetMapping("/export-excel")
	public void exportExcel(HttpServletResponse response) {
	    //saleService.exportExcel(response);
	}

//	@GetMapping("/export-pdf")
//	public void exportPdf(HttpServletResponse response) {
//	    //saleService.exportPdf(response);
//	}
	
	@GetMapping("/sale/export-pdf")
	public void exportPdf(HttpServletResponse response) throws Exception {

	    response.setContentType("application/pdf");
	    response.setHeader("Content-Disposition", "attachment; filename=sales.pdf");

//	    List<SaleOrder> list = saleService.findAll();
//	    salePdfGenerator.generate(list, response.getOutputStream());
	}



}
