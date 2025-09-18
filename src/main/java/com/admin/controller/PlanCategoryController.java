package com.admin.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admin.service.PlanCategoryService;

@RestController
public class PlanCategoryController {
	@Autowired
	public PlanCategoryService planCategoryService;
	@GetMapping("/plancategory")
	public Map<Integer,String> planCategoryInDb(){
		return planCategoryService.planCategorySelected();
	}
	

}
