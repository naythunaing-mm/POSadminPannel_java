package com.jdc.mkt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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
}
