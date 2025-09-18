package com.admin.repository;

import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.admin.daoentity.PlanCategory;

public interface PlanCategoryRepository  extends JpaRepository<PlanCategory, Integer>{
	@Query(value="select * from dummy" ,nativeQuery = true)
	public Map<Integer, String> getplanCategorySelected();

}
