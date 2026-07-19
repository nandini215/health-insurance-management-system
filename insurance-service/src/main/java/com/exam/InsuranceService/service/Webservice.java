package com.exam.InsuranceService.service;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@Service
public class Webservice {

	public String fileupload(MultipartFile file , String patId) {

		RestTemplate restTemplate = new RestTemplate();

        String resourceUrl = "http://localhost:3000/file";
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        System.out.println("file"+file);      // AddCoupon addcoupon=new AddCoupon();
	    MultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
	    //String uri = "http://localhost:8080/student";
	    map.add("file",  new FileSystemResource("E:/project.txt"));
	    
/*	    new HttpEntity<>(file.getResource(), getHttpHeadersForFile(file))
*/	    // Include the file as part of the request
	    map.add("patId", patId);

	    HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(map, headers);
  
        ResponseEntity<String> response = restTemplate.postForEntity(resourceUrl, request , String.class); 

        return response.getBody();
	}
	
	private HttpHeaders getHttpHeadersForFile(MultipartFile file) {
	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentType(MediaType.parseMediaType(file.getContentType()));
	    headers.setContentDispositionFormData("file", file.getOriginalFilename());
	    return headers;
	}
}
