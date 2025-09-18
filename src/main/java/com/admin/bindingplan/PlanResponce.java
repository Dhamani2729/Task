package com.admin.bindingplan;

import java.time.LocalDate;

public class PlanResponce {
	private String planName;
	private LocalDate planStartDate;
	private LocalDate planEndDate;
	private String activeSw;
	private String planCategoryName;
	public String getPlanName() {
		return planName;
	}
	public void setPlanName(String planName) {
		this.planName = planName;
	}
	public LocalDate getPlanStartDate() {
		return planStartDate;
	}
	public void setPlanStartDate(LocalDate planStartDate) {
		this.planStartDate = planStartDate;
	}
	public LocalDate getPlanEndDate() {
		return planEndDate;
	}
	public void setPlanEndDate(LocalDate planEndDate) {
		this.planEndDate = planEndDate;
	}
	public String getActiveSw() {
		return activeSw;
	}
	public void setActiveSw(String activeSw) {
		this.activeSw = activeSw;
	}
	public String getPlanCategoryName() {
		return planCategoryName;
	}
	public void setPlanCategoryName(String planCategoryName) {
		this.planCategoryName = planCategoryName;
	}
	
}
