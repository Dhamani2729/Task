package com.admin.service;


import java.util.*;

import com.admin.bindingplan.PlanRequest;
import com.admin.bindingplan.PlanResponce;
import com.admin.daoentity.Plan;

public interface PlanService {
	
	public PlanRequest createPlan(PlanRequest p);
	public List<Plan> veiwPlan();
	public Plan updatePlan(Integer Id,Plan p);
	public Plan deleteSoft(Integer i);
	public boolean deleteHard(Integer id);
	
}
