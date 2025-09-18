package com.admin.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.admin.daoentity.PlanCategory;
import com.admin.repository.PlanCategoryRepository;

@Service
public class PlanCategoryServiceImpl implements PlanCategoryService {
	@Autowired
	public PlanCategoryRepository planCategoryRepository;
	@Override
	public Map<Integer, String> planCategorySelected() {
		List<PlanCategory> categories = planCategoryRepository.findAll();
		Map<Integer, String> categoryMap = new HashMap<Integer, String>();
		categories.forEach(category -> {
			categoryMap.put(category.getPlanCategoryId(), category.getPlanCategoryName());
		});
		
		return categoryMap;
	}

}
