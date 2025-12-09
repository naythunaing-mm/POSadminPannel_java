package com.jdc.mkt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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
}
