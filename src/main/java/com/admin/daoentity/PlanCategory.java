package com.admin.daoentity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PlanCategory {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer planCategoryId;
	private String planCategoryName;
	private String activeSw;
	private String createdBy;
	private String updatedBy;
	@Column(name="InsertedTime",updatable=false)
	@CreationTimestamp
	private LocalDate createdDate;
	@UpdateTimestamp
	@Column(name="UpdateTime",insertable=false)
	private LocalDate updatedDate;
	public Integer getPlanCategoryId() {
		return planCategoryId;
	}
	public void setPlanCategoryId(Integer planCategoryId) {
		this.planCategoryId = planCategoryId;
	}
	public String getPlanCategoryName() {
		return planCategoryName;
	}
	public void setPlanCategoryName(String planCategoryName) {
		this.planCategoryName = planCategoryName;
	}
	public String getActiveSw() {
		return activeSw;
	}
	public void setActiveSw(String activeSw) {
		this.activeSw = activeSw;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	
}