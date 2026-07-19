package com.example.insurance.controller;

import java.security.Principal;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.boot.json.JsonParser;
import org.springframework.boot.json.JsonParserFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.insurance.Repository.ClaimRepo;
import com.example.insurance.Repository.HospitalRepo;
import com.example.insurance.model.Admin;
import com.example.insurance.model.ClaimData;
import com.example.insurance.model.Hospital;
import com.example.insurance.model.Policy;
import com.example.insurance.service.InsuranceServiceImp;
import com.example.insurance.service.Webservice;
import com.fasterxml.jackson.core.JsonProcessingException;

@Controller
@CrossOrigin(origins = "*")
public class InsuranceController {

	private InsuranceServiceImp insuranceServiceImp;
	private HospitalRepo hospitalRepo;
	private ClaimRepo claimRepo;

	public InsuranceController(
			InsuranceServiceImp insuranceServiceImp, 
			HospitalRepo hospitalRepo,
			ClaimRepo claimRepo) {
		super();
		this.insuranceServiceImp = insuranceServiceImp;
		this.hospitalRepo = hospitalRepo;
		this.claimRepo = claimRepo;
	}

	@GetMapping("/")
	public String viewindex() {
		return "index";
	}

	@GetMapping("/about")
	public String viewabout() {
		return "about";
	}

	@GetMapping("/service")
	public String viewservice() {
		return "service";
	}

	@GetMapping("/contact")
	public String viewcontact() {
		return "contact";
	}

	// hospital
	@PostMapping("/register")
	public String register(HttpServletRequest request, Hospital data, Model model) {
		insuranceServiceImp.hospitalRegistration(data);
		System.out.println("User Email" + data.getEmail());

		hospitalRepo.save(data);

		return "hospital/hospitalregister";
	}

	@GetMapping("/register")
	public String viewregister() {
		return "hospital/hospitalregister";
	}

	@GetMapping("/hospital/login")
	public String viewlogin() {
		return "hospital/hospitallogin";
	}

	@GetMapping("/hospital/endpoint")
	public String handleRequest() {
		// Process the request and return a response
		return "hospital/hospitallogin";
	}

	@GetMapping("/hospital/page")
	public String viewhospital() {
		return "hospital/hospitalpage";
	}

	@GetMapping("/claim")
	public String claim() {
		return "hospital/claim";
	}

	// LIST THE IPFS VALUE AND SEND TO MACHINE LEARNING
	@PostMapping("/ipfsgetfile")
	public String valuecheck(Model model, String patId, Principal principal)
			throws JsonProcessingException {
		System.out.println("patId: " + patId);
		System.out.println("getting ipfs file......");
		Webservice web = new Webservice();
		String test = web.getfile(patId);
		System.out.println("testdata=" + "---" + test);

		String test1 = web.pushclaimdata(test);
		System.out.println("test1---- " + test1);

		model.addAttribute("test", test);
		System.out.println("-----First Execution---------");
		
		return "redirect:/hospital/claimsuccess?patId=" + patId;
	}

	@GetMapping("/hospital/processClaim")
	public String processClaim() {
		// Process claim logic
		return "redirect:/hospital/claimResult";
	}

	@GetMapping("/hospital/processPayment")
	public String processPayment() {
		// Process payment logic
		return "redirect:/hospital/paymentResult";
	}

	@GetMapping("/hospital/claimResult")
	public String claimResult(Model model) {
		// Add claim result data to the model
		model.addAttribute("result", "Claim processed successfully");
		return "hospital/claimsuccess";
	}

	@GetMapping("/hospital/paymentResult")
	public String paymentResult(Model model) {
		// Add payment result data to the model
		model.addAttribute("result", "Payment processed successfully");
		return "hospital/claimfaild";
	}

	// GET MACHINE RETURN VALUE
	@PostMapping("/getvalue")
	public String getclaimvalue(HttpServletRequest request, 
			@RequestBody String returnstatus, ClaimData claimdata,
			Model model) {
		System.out.println("request" + "----" + returnstatus);
		System.out.println("-----Second Execution---------");

		String patId = "";
		String status = "";

		try {
			JsonParser springParser = JsonParserFactory.getJsonParser();
			Map<String, Object> map = springParser.parseMap(returnstatus);

			for (Map.Entry<String, Object> entry : map.entrySet()) {
				if ("patId".equals(entry.getKey())) {
					patId = entry.getValue().toString();
				} else {
					status = entry.getValue().toString();
				}
			}

			System.out.println("patId: " + patId);
			System.out.println("status: " + status);

			char s = status.charAt(1);
			String ss = String.valueOf(s);

			claimdata.setPatientid(patId);
			claimdata.setStatus(ss);
			claimRepo.save(claimdata);

			model.addAttribute("status", status); // Add status to the model
			model.addAttribute("error", ""); // Reset error message

			if (ss.equals("1") || ss.equals("0")) {
				System.out.println("Check1 " + ss);
				status = ss; // Reassign status variable
				System.out.println("Status1---------" + status);
				model.addAttribute("status", status); // Add status to the model
				System.out.println("status--------------" + status + " " + model.getAttribute("status"));
				System.out.println("PatId " + patId);
				model.addAttribute("patId", patId);
				// Pass patId as a query parameter in the redirect URL
				return "redirect:/hospital/claimsuccess?patId=" + patId;
			}

		} catch (Exception e) {
			e.printStackTrace();
			// Handle the exception if JSON parsing fails
			model.addAttribute("error", "Failed to process claim");
			return "hospital/claimsuccess";
		}

		model.addAttribute("error", "Invalid status"); // Handle invalid status
		return "hospital/claimsuccess";
	}

	@GetMapping("/hospital/claimsuccess")
	public String succe(@RequestParam(required = false) String patId, Model model) {
		System.out.println("-----Third Execution---------");

		System.out.println("id,,,,,,,,,,,,," + patId);
		// ClaimData claimData = claimRepo.findByPatientid(patId);
		ClaimData claimData = claimRepo.findTopByPatientidOrderByIdDesc(patId);

		if (claimData != null) {
			String status = claimData.getStatus();
			System.out.println("status,,,,,,,,,,,,," + status);
			model.addAttribute("patId", patId);
			model.addAttribute("status", status);

			if ("1".equals(status)) {
				model.addAttribute("result", "Claim Processed Successfully!!!!!");
				return "hospital/one"; // Return one.html page
			} else if ("0".equals(status)) {
				model.addAttribute("result", "Claim ProcessFailed!!! Fraud!!!!!");
				return "hospital/two"; // Return two.html page
			}
		} else {
			model.addAttribute("error", "No claim data found for the provided patId");
		}

		return "hospital/claimsuccess";
	}

	// insuranceadmin
	@GetMapping("/adminregister")
	public String register() {
		return "admin/adminregister";
	}

	@GetMapping("/admin/adminlogin")
	public String login() {
		return "admin/adminlogin";
	}

	@GetMapping("/admin/insurance")
	public String ins() {
		return "admin/insurance";
	}

	@GetMapping("/addinsurance")
	public String inss() {
		return "admin/addinsurance";
	}

	@PostMapping("/addinsurance")
	public String addins(HttpServletRequest request, Policy data, Model model) {
		insuranceServiceImp.addpolicy(data);

		return "admin/addinsurance";
	}

	@PostMapping("/adminregister")
	public String adminsignup(HttpServletRequest request, Admin data, Model model) {
		insuranceServiceImp.adminRegistration(data);

		return "admin/adminregister";
	}

}
