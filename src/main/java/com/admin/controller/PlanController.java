package com.admin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.admin.bindingplan.PlanRequest;
import com.admin.bindingplan.PlanResponce;
import com.admin.daoentity.Plan;
import com.admin.repository.PlanRepository;
import com.admin.service.PlanService;
import java.util.*;

@RestController
public class PlanController {

    private final PlanRepository planRepository;
	@Autowired
	private PlanService planService;

    PlanController(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }
	@PostMapping("/createplan")
	public PlanRequest createPlanInDb(@RequestBody PlanRequest p) {
		return planService.createPlan(p);
	}
	
	@GetMapping("/veiwplan")
	public List<Plan> veiwPlanInDb(){
		return planService.veiwPlan();
	}
	@PutMapping("/updatename/{Id}")
	public Plan updateNameInDb(@PathVariable ("Id") Integer Id, @RequestBody Plan p) {
		return planService.updatePlan(Id,p);
	}
	@GetMapping("/delete/{i}")
	public Plan deleteActiveSw(@PathVariable("i") Integer i) {
		return planService.deleteSoft(i);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> hardDeleteInDb(@PathVariable("id") Integer id) {
		boolean b=planService.deleteHard(id);
		if(b) {
			return ResponseEntity.ok("Sucessfully deleted the record");
		}
		else 
			return ResponseEntity.ok("Delete id not found");		
	}

}
