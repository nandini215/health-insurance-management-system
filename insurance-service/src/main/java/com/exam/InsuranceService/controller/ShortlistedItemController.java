package com.exam.InsuranceService.controller;


import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.exam.InsuranceService.model.Appointment;
import com.exam.InsuranceService.repository.Appointmentrepo;


@Controller
public class ShortlistedItemController {

	
	
	 @Autowired
	 private Appointmentrepo appointmentrepo;
		
	  

	    @GetMapping("/shortlisted")
	    public String showShortlistedItems(Model model) {
	        // Retrieve all shortlisted items
	        Iterable<Appointment> appointments = appointmentrepo.findAll();
	        model.addAttribute("shortlistedItems", appointments);
	        return "doctor/appointmentpatientlist";
	      
	    }
	    
	    @GetMapping("/shortlistedByDate")
	    public String showShortlistedItemsByDate(@RequestParam("date") String date, Model model) {
	        // Retrieve shortlisted items for the specified date
	        List<Appointment> filteredItems = ((Collection<Appointment>) appointmentrepo.findAll())
	            .stream()
	            .filter(item -> date.equals(item.getDate()))
	            .collect(Collectors.toList());

	        model.addAttribute("shortlistedItems", filteredItems);	      	    
	        return "doctor/appointmentpatientlist";
	    }
	    
	    
}
