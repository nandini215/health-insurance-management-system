package com.example.insurance.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;

@Service
public class Webservice {

	public String getfile(String patId) {
		
		System.out.println("getfile() invoked.");

		RestTemplate restTemplate = new RestTemplate();

		String resourceUrl = "http://localhost:3000/listfiles";

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

		// AddCoupon addcoupon=new AddCoupon();
		MultiValueMap<String, String> map = new LinkedMultiValueMap<>();

		map.add("patId", patId);
		// map.add("ipfsHash", ipfsHash);

		HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(map, headers);
		
		System.out.println("request: " + request);

		ResponseEntity<String> response = restTemplate.postForEntity(resourceUrl, request, String.class);

		System.out.println("response" + response.getBody());

		return response.getBody();

	}

	public String pushclaimdata(String test1) throws JsonProcessingException {
		RestTemplate restTemplate = new RestTemplate();

		System.out.println("Python server Called");

		String resourceUrl = "http://localhost:5006/patientinfo";
		System.out.println("entered push claim data");
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON); // Set the content type to JSON

		// Create a JSON object with the 'patid' field

		Map<String, String> requestBody = new HashMap<>();
		requestBody.put("test", test1);
		// requestBody.put("test", "test");
		// HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(map,
		// headers);
		HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);
		ResponseEntity<String> response = restTemplate.postForEntity(resourceUrl, requestEntity, String.class);
		System.out.println("exit push claim data");
		return response.getBody();

	}

	public String pushresultdata(String patid, String status) {
		RestTemplate restTemplate = new RestTemplate();

		String resourceUrl = "http://localhost:7777/admin/discharge";

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON); // Set the content type to JSON

		Map<String, String> requestBody = new HashMap<>();
		requestBody.put("patid", patid);
		requestBody.put("status", status);
		// HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(map,
		// headers);
		HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);
		ResponseEntity<String> response = restTemplate.postForEntity(resourceUrl, requestEntity, String.class);

		return response.getBody();

	}

}
