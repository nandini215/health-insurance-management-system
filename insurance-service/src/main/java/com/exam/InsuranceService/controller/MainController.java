package com.exam.InsuranceService.controller;


import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import com.exam.InsuranceService.model.Appointment;
//import com.exam.InsuranceService.model.Doctor;
import com.exam.InsuranceService.model.Patientambulance;
import com.exam.InsuranceService.model.Patientcheckup;
import com.exam.InsuranceService.model.Patientform;
import com.exam.InsuranceService.model.Patientlab;
import com.exam.InsuranceService.model.Patientpharmeasy;
import com.exam.InsuranceService.model.Payment;
import com.exam.InsuranceService.model.Pharmacy;
import com.exam.InsuranceService.repository.Appointmentrepo;
//import com.exam.InsuranceService.repository.Doctorrepo;
import com.exam.InsuranceService.repository.Patientamblcrepo;
import com.exam.InsuranceService.repository.Patientcheckrepo;
import com.exam.InsuranceService.repository.Patientlabrepo;
import com.exam.InsuranceService.repository.Patientpharmrepo;
import com.exam.InsuranceService.repository.Patientrepo;
import com.exam.InsuranceService.repository.PaymentRepo;
import com.exam.InsuranceService.service.HospitalServiceImp;
import com.exam.InsuranceService.utility.PdfGenerator;
//import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
@CrossOrigin(origins = "*")
public class MainController {
	@Autowired
	private HospitalServiceImp hospitalServiceImp;

	@Autowired
	private Patientrepo patientrepo;

	@Autowired
	private Patientlabrepo patientlabrepo;

	@Autowired
	private Patientpharmrepo patientpharmrepo;

	@Autowired
	private Appointmentrepo appointmentrepo;
	
	@Autowired
	private Patientcheckrepo patientcheckrepo;
	
	//@Autowired
//	private Doctorrepo doctorrepo;
	
	@Autowired
	private Patientamblcrepo patientamblcrepo;

	
	//@Autowired
	//private SampleController sampleController;
	
	@Autowired
	private PdfGenerator pdfGenerator;
	
	@Autowired
	private PaymentRepo paymentRepo;
	
//common
	@RequestMapping("/")
	public String viewindex() {
		return "index";
	}

	@RequestMapping("/about")
	public String viewabout() {
		return "about";
	}

	@RequestMapping("/treatment")
	public String viewtreatment() {
		return "treatment";
	}

	@RequestMapping("/contact")
	public String viewcontact() {
		return "contact";
	}

	@RequestMapping("/demo")
	public String viewdemo() {
		return "demo";
	}
//ambulace

	@RequestMapping("/driversignup")
	public String Ambulanceregister() {
		return "ambulanceregister";
	}

	@RequestMapping("/driversignin")
	public String Ambulancelogin() {
		return "ambulancelogin";
	}

	@RequestMapping("/addamblcpatient")
	public String Ambulanceservice() {
		return "patientambulance";
	}
	
	@RequestMapping(value = "/addamblcpatient", method = RequestMethod.POST)
	public String Ambulanceservice(HttpServletRequest request, Model model, Patientambulance patientambulance,
			@ModelAttribute("patientname") String patientname, @ModelAttribute("patientid") String patientid,
			@ModelAttribute("driverid") String driverid, @ModelAttribute("nofservice") String nofservice,
			@ModelAttribute("finalamount") String finalamount) {

		
		model.addAttribute("localDate", LocalDate.now());
		patientambulance.setDate(Calendar.getInstance().getTime());
		hospitalServiceImp.patientAmblc(patientambulance);

		System.out.println("test name....." + patientambulance.getNofservice());
		patientamblcrepo.save(patientambulance);

		return "patientambulance";
	}

	@RequestMapping("/viewambulancelist")

	public String ambulanceview(Patientambulance patientambulance, Model model) {

		List<Patientambulance> list = hospitalServiceImp.getambulance();
		model.addAttribute("list", list);

		return "viewambulance";
	}
	
//Admin

	@RequestMapping("/adminsignup")
	public String adminregister() {
		return "admin/hospitalsignup";
	}

	@RequestMapping("/admin/adminsigin")
	public String adminlogin() {
		return "admin/hospitalsignIn";
	}

	@RequestMapping("/admin/adminview")
	public String adminview() {
		return "admin/hospital";
	}

	
	
	@GetMapping("/admin/patientform")
	public String Patiententry() {
		System.out.println("Hello patient form");
		return "admin/patientform";
	}
		
	 
	
	@RequestMapping("/appointment")
	public String appointment() {
		return "admin/appointment";
	}

	
	@RequestMapping(value = "/appointment", method = RequestMethod.POST)
	public String appointment(HttpServletRequest request, Appointment appointment, Model model) {

		 hospitalServiceImp.patientappointment(appointment);
		 System.out.println("User Email" + appointment.getName());
		//String appUrl = "http://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath();
		 System.out.println(" name....." + appointment.getName());
		 appointmentrepo.save(appointment);
		 
		 return "admin/appointment";
	}
	
	@RequestMapping("/admin/discharge")
	public String patientdischarge() {
		
		return "admin/discharge";
	}

	
//final amount	 
	 @GetMapping("/patients/{patientid}")
	    public String totalshowEntities(@RequestParam String patientid , Model model) {
		 
		   System.out.println("lab received patientid"+patientid);
		   
		  

	        List<Patientambulance> entities1 = hospitalServiceImp.getPatientId(patientid);
	        List<Patientpharmeasy> entities2 = hospitalServiceImp.getpharmPatientId(patientid);
	        List<Patientlab> entities3 = hospitalServiceImp.getlabPatientId(patientid);

	        double sumFinalAmount1 = 0.0;
	        for (Patientambulance entity : entities1) {
	            // Access individual elements of the entity
	           
	            String finalAmount = entity.getFinalamount();	          
	            // Perform operations or print the values as needed	           
	            System.out.println("Final lab  Amount: " + finalAmount);
	           
	            System.out.println("----------------------------------");
	            
	         //   int a=Integer.parseInt(finalAmount);
	            try {
	                double amount = Double.parseDouble(finalAmount);
	                sumFinalAmount1 += amount;
	            } catch (NumberFormatException e) {
	                // Handle the case where finalAmount is not a valid numeric value
	                System.err.println("Invalid lab finalAmount value: " + finalAmount);
	            }
	        }

	        System.out.println("Sum of lab Final Amount: " + sumFinalAmount1);
	        
	         
	        model.addAttribute("ambulance", entities1);
	        model.addAttribute("ambulance1", sumFinalAmount1);

	        
	        double sumFinalAmount2 = 0.0;
	        for (Patientpharmeasy entity : entities2) {
	            // Access individual elements of the entity
	           
	            String finalAmount = entity.getFinalamount();	          
	            // Perform operations or print the values as needed	           
	            System.out.println("Final lab  Amount: " + finalAmount);
	           
	            System.out.println("----------------------------------");
	            
	         //   int a=Integer.parseInt(finalAmount);
	            try {
	                double amount = Double.parseDouble(finalAmount);
	                sumFinalAmount2 += amount;
	            } catch (NumberFormatException e) {
	                // Handle the case where finalAmount is not a valid numeric value
	                System.err.println("Invalid lab finalAmount value: " + finalAmount);
	            }
	        }

	        System.out.println("Sum of lab Final Amount: " + sumFinalAmount2);
	        
	        model.addAttribute("pharmacy", entities2);
	        
	        double sumFinalAmount3 = 0.0;
	        for (Patientlab entity : entities3) {
	            // Access individual elements of the entity
	           
	            String finalAmount = entity.getFinalamount();	          
	            // Perform operations or print the values as needed	           
	            System.out.println("Final lab  Amount: " + finalAmount);
	           
	            System.out.println("----------------------------------");
	            
	         //   int a=Integer.parseInt(finalAmount);
	            try {
	                double amount = Double.parseDouble(finalAmount);
	                sumFinalAmount3 += amount;
	            } catch (NumberFormatException e) {
	                // Handle the case where finalAmount is not a valid numeric value
	                System.err.println("Invalid lab finalAmount value: " + finalAmount);
	            }
	        }

	        System.out.println("Sum of lab Final Amount: " + sumFinalAmount3);
	        
	        model.addAttribute("laboratory", entities3);
	        
	        Double grand = sumFinalAmount1+sumFinalAmount2+sumFinalAmount3;

	        System.out.println("Sum of lab Total Amount: " + grand);
	        // Add data to the model
	        model.addAttribute("sumFinalAmount1", sumFinalAmount1);
	        model.addAttribute("sumFinalAmount2", sumFinalAmount2);
	        model.addAttribute("sumFinalAmount3", sumFinalAmount3);
	        model.addAttribute("patientid", patientid);

	        
	        model.addAttribute("grand", grand);

	      
	    
	        return "admin/discharge";
	    } 

	  @PostMapping("/claimrequest")
	    public ResponseEntity<String> invokeOtherProject() {
		  
		  System.out.println("Request Claiming called");
		  
	        // Create RestTemplate
	        RestTemplate restTemplate = new RestTemplate();

	        
	        String serverUrl = "http://localhost:8080/hospital/endpointt";
		      
	        
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);

	        // Assuming your request body is a JSON string
	        String requestBody = "\"yygg\"";

	        HttpEntity<String> requestEntity = new HttpEntity<>(requestBody, headers);

	        ResponseEntity<String> response = restTemplate.exchange(
	            serverUrl,
	            HttpMethod.POST,
	            requestEntity,
	            String.class
	        );
	      return response; 
	    }
	  
		@RequestMapping(value="/patientpay", method = RequestMethod.POST)
		public String patientpay(HttpServletRequest request, Payment payment, Model model,
				 String patientid,  String ambulance, String pharmacy, String laboratory,
				 String total, String status) {
			
			// Check if patientid already exists
		    boolean patientExists = paymentRepo.existsByPatientid(patientid);

		    if (patientExists) {
		        // Patient already exists, handle accordingly (e.g., display an error message)
		        model.addAttribute("error", "Patient with ID " + patientid + " already exists!");
				System.out.println("Patient with ID " + patientid + "  already exists!");

		        return "admin/paymentfaild";
		    }
		    else
		    {
			System.out.println("test name....." + payment.getTotal());
					payment.setStatus("paid");
					paymentRepo.save(payment);
		 
					return "admin/paymentsucess";
		    }
		    
		}
		
		
		@RequestMapping("/payback")
		public String payback() {
			return "admin/hospital";
		}
		
//laboratory

	@RequestMapping("/laboratorysignup")
	public String Labregister() {
		return "lab/laboratoryregister";
	}

	@RequestMapping("/lab/labusersignin")
	public String Lablogin() {
		return "lab/laboratorylogin";
	}

	@RequestMapping("/lab/laboratory")
	public String Laboratory() {
		return "laboratory";
	}
	
	@RequestMapping("/lab/addlabpatient")
	public String Laboratory1() {
		return "lab/patientlab";
	}
	

	@RequestMapping(value = "/lab/addlabpatient", method = RequestMethod.POST)
	public String labentry(HttpServletRequest request, Model model, Patientlab patientlab,
			@ModelAttribute("patientname") String patientname, @ModelAttribute("patientid") String patientid,
			@ModelAttribute("labguideid") String labguideid, @ModelAttribute("testnme") String testnme,
			@ModelAttribute("finalamount") String finalamount) {

		
		model.addAttribute("localDate", LocalDate.now());
		patientlab.setDate(Calendar.getInstance().getTime());
	//	hospitalServiceImp.patientLab(patientlab);

		System.out.println("test name....." + patientlab.getTestnme());
		try
		{
		hospitalServiceImp.patientLab(patientlab);
		model.addAttribute("submitted", true);
        model.addAttribute("message", "Form submitted successfully!");
		}
		catch(DataAccessException e)
		{
			 model.addAttribute("submitted", true);
		     model.addAttribute("message", "Form Not submitted!");			
		}
		//patientlabrepo.save(patientlab);

		return "lab/patientlab";
	}
	
	@RequestMapping("/viewlablist")

	public String labview(Patientlab patientlab, Model model) {

		List<Patientlab> list = hospitalServiceImp.getlab();
		model.addAttribute("list", list);

		return "lab/viewlab";
	}
//Pharmeasy	

	@RequestMapping("/pharmeasysignup")
	public String Pharmregister() {
		return "pharmacy/pharmeasyregister";
	}

	@RequestMapping("/pharmacy/pharmacysignin")
	public String Pharmlogin() {
		return "pharmacy/pharmeasylogin";
	}

	@RequestMapping("/pharmacy/patientpharm")
	public String Pharm() {
		return "pharmacy/patientpharmeasy";
	}

	@RequestMapping(value = "/pharmacy/patientpharm", method = RequestMethod.POST)
	public String pharmacyentry(HttpServletRequest request, Model model, Patientpharmeasy patientpharmeasy,
			@ModelAttribute("patientname") String patientname, @ModelAttribute("patientid") String patientid,
			@ModelAttribute("technisionid") String technisionid, @ModelAttribute("medicine") String medicine,
			@ModelAttribute("finalamount") String finalamount) {

		model.addAttribute("localDate", LocalDate.now());
		patientpharmeasy.setDate(Calendar.getInstance().getTime());
		
		
		System.out.println("Technisionid....." + patientpharmeasy.getMedicine());
		try
		{
		hospitalServiceImp.patientaddpharm(patientpharmeasy);
		model.addAttribute("submitted", true);
        model.addAttribute("message", "Form submitted successfully!");
		}
		catch(DataAccessException e)
		{
			 model.addAttribute("submitted", true);
		     model.addAttribute("message", "Form Not submitted!");			
		}
	    
		return "pharmacy/patientpharmeasy";
	}

	@RequestMapping("/viewpharmacylist")

	public String pharmacyview(Patientpharmeasy patientpharmeasy, Model model) {

		List<Patientpharmeasy> list = hospitalServiceImp.getpharmacy();
		model.addAttribute("list", list);

		return "pharmacy/viewpharmacy";
	}
	
	
//doctor
	@RequestMapping("/doctorsignup")
	public String doctorregister() {
		return "doctor/doctorSignUp";
	}
	

	
	@RequestMapping("/doctor/doctorsignin")
	public String doctorlogin() {
		System.out.println(".......RUNNING SUCCESSFULLY-doctor.......");
		return "doctor/doctorlogin";
	}

	
	@RequestMapping("/doctor/doctorview")

	public String doctorviewpage(Patientform patient, Model model) {
		System.out.println("Hello");

		List<Patientform> list = hospitalServiceImp.getPatientList();
		model.addAttribute("list", list);

		return "doctor/doctorview";
	}
	
	@RequestMapping("/patientappointment")
	public String patientview( String patientId, HttpServletRequest request, Model model, Principal principal) {
		
		List<Appointment> list = appointmentrepo.findByRole("role");
		   System.out.println("role"+list);

		model.addAttribute("list", list);
		return "doctor/appointmentpatientlist";
	}
	

	// *** PATIENT LIST ACCEPT ***//

	@RequestMapping(value = "/doctoraccept", method = RequestMethod.POST, params = "accept")
	public String accept(@RequestParam("patientId") String patientId, HttpServletRequest request, Model model,
			Principal principal) {

		System.out.println("inside accept..........");
		Patientform patientform = patientrepo.findBypatientId(patientId);
		System.out.println("id........." + patientform.getPatientId());

		patientform.setStatus("Accepted");

		patientrepo.save(patientform);
		model.addAttribute("doctoraccept", patientform);
		model.addAttribute("classActiveEdit", true);

		return "doctor/patientcheckup";

	}

	// *** PATIENT LIST REJECT*** //

	@RequestMapping(value = "/doctorreject", method = RequestMethod.POST, params = "reject")
	public String reject(@RequestParam("patientId") String patientId, HttpServletRequest request, Model model) {

		System.out.println("inside reject..........");
		Patientform patientform = patientrepo.findBypatientId(patientId);
		System.out.println("id........." + patientform.getPatientId());

		patientform.setStatus("Rejected");

		patientrepo.save(patientform);
		model.addAttribute("doctorreject", patientform);
		model.addAttribute("classActiveEdit", true);

		return "doctor/doctorview";

	}

	@RequestMapping(value = "patientcheckup", method = RequestMethod.POST)
	public String checkuppatient(HttpServletRequest request, Patientcheckup data, Model model, Principal principal) {

		hospitalServiceImp.patientcheckup(data);
		System.out.println("User name "+ data.getPatientname());
		
		String pid=data.getPatientid();
		System.out.println("accept Patientid "+pid);
		String appUrl = "http://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath();
		System.out.println("APP URL "+appUrl);
		
		Patientcheckup patientcheckup=patientcheckrepo.save(data);
		
		model.addAttribute("user", data);
		// Retrieve the ID
		Long id = patientcheckup.getId();
		System.out.println("Long id  "+id);
		pdfGenerator.generatePdfReport(pid,id);
		return "doctor/FileUpload";
	}
 
	
	
	
	//APPOINTMENT STATUS
	
	@RequestMapping(value = "/appointmentstatus", method = RequestMethod.POST, params = "opened")
	public String appstatus(@RequestParam("patientid") String patientid, HttpServletRequest request, Model model,
			Principal principal) {

		System.out.println("inside status ..........");
		Appointment appointment = appointmentrepo.findBypatientid(patientid);
		System.out.println("id........." + appointment.getName()+appointment.getPatientid());
		String appUrl = "http://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath();

		appointment.setStatus("Opened");

		appointmentrepo.save(appointment);
		model.addAttribute("doctoropen", appointment);
		model.addAttribute("classActiveEdit", true);

		return "doctor/patientcheckup";

	}
	


		 
}




