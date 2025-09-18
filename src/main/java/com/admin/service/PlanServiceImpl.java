package com.admin.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.admin.bindingplan.PlanRequest;
import com.admin.bindingplan.PlanResponce;
import com.admin.daoentity.Plan;
import com.admin.repository.PlanRepository;
import java.util.*;
@Service
public class PlanServiceImpl implements PlanService {
	
	
	
	@Autowired
	private PlanRepository planRepository;

	@Override
	public PlanRequest createPlan(PlanRequest p) {
		Plan pr=new Plan();
		BeanUtils.copyProperties(p, pr);
		Plan plan=planRepository.save(pr);
		PlanRequest planReq=new PlanRequest();
		BeanUtils.copyProperties(plan, planReq);
	    return planReq;
		
		// TODO Auto-generated method stub
		//return planRepository.save(p);
			//Plan planRepository.save(p);
		

	}

	@Override
	public List<Plan> veiwPlan() {
		// TODO Auto-generated method stub
		return planRepository.findAll();
	}

	@Override
	public Plan updatePlan(Integer Id,Plan p) {
		Optional<Plan> pf=planRepository.findById(Id);
		if(pf.isPresent()) {
			Plan pr=pf.get();
		if(p.getPlanName()!=null)
			   pr.setPlanName(p.getPlanName());
		if(p.getPlanStartDate()!=null)
			pr.setPlanStartDate(p.getPlanStartDate());
		if(p.getPlanEndDate()!=null)
			pr.setPlanEndDate(p.getPlanEndDate());
		if(p.getActiveSw()!=null)
			pr.setActiveSw(p.getActiveSw());
		Plan ps=planRepository.save(pr);
		return ps;
		}
		return null;// you have to throw expection
		
		
	}

	@Override
	public Plan deleteSoft(Integer Id) {
		
		Optional<Plan> pf=planRepository.findById(Id);
		if(pf.isPresent()) {
			Plan pr=pf.get();
			pr.setActiveSw("Activated");
			Plan ps=planRepository.save(pr);
			return ps;
		}
		
		return null;
		
	}

	@Override
	public boolean deleteHard(Integer id) {
		Optional<Plan> pf =planRepository.findById(id);
		if (pf.isPresent()) {
		    planRepository.deleteById(id);
			return true;
		}
		return false;
	}
	

	

}
