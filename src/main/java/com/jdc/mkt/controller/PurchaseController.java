package com.jdc.mkt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/purchase")
public class PurchaseController {

	@GetMapping("/form")
	String purchaseForm() {
		return "purchase/form";
	}

	@GetMapping("/list")
	String purchaseList() {
		return "purchase/list";
	}

	@GetMapping("/detail")
	String purchaseDetail() {
		return "purchase/detail";
	}
}
