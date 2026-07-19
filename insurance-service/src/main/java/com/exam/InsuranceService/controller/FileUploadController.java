package com.exam.InsuranceService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/uploadfile")
public class FileUploadController {

	@Autowired
	private RestTemplate restTemplate;

	@PostMapping
	public String uploadFileWithParameter(@RequestParam("file") MultipartFile file,
			@RequestParam("patId") String patId) {

		RestTemplate restTemplate = new RestTemplate();

		// Define the target URL for the RESTful service
		String targetUrl = "http://localhost:3000/file"; // Change to the actual URL

		// Create headers for the multipart request
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.MULTIPART_FORM_DATA);

		// Create the request body as a MultiValueMap
		MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
		body.add("file", new HttpEntity<>(file.getResource(), getHttpHeadersForFile(file)));
		body.add("patId", patId);

		// Create the HTTP entity with the request body and headers
		HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

		// Make a POST request to the target URL
		ResponseEntity<String> responseEntity = restTemplate.exchange(targetUrl, HttpMethod.POST, requestEntity,
				String.class);

		// Get the response from the RESTful service
		String response = responseEntity.getBody();
		String styledResponse = "<!DOCTYPE html>" + "<html lang='en'>" + "<head>" + "<meta charset='utf-8' />"
				+ "<meta http-equiv='X-UA-Compatible' content='IE=edge' />"
				+ "<meta name='viewport' content='width=device-width, initial-scale=1, shrink-to-fit=no' />"
				+ "<title>Mico</title>"
				+ "<link href='https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap' rel='stylesheet'>"
				+ "<link rel='stylesheet' type='text/css' href='https://cdnjs.cloudflare.com/ajax/libs/OwlCarousel2/2.3.4/assets/owl.carousel.min.css' />"
				+ "<link href='css/font-awesome.min.css' rel='stylesheet' />"
				+ "<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/jquery-nice-select/1.1.0/css/nice-select.min.css' integrity='sha256-mLBIhmBvigTFWPSCtvdu6a76T+3Xyt+K571hupeFLg4=' crossorigin='anonymous' />"
				+ "<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/bootstrap-datepicker/1.3.0/css/datepicker.css'>"
				+ "<link href='css/style.css' rel='stylesheet' />"
				+ "<link href='css/responsive.css' rel='stylesheet' />" + "<style>"
				+ "body { font-family: 'Roboto', sans-serif; background-color: #f8f9fa; color: #333; padding: 20px; }"
				+ ".container { max-width: 800px; margin: 0 auto; }"
				+ "h1 { font-size: 36px; font-weight: 700; color: #4CAF50; text-align: center; }"
				+ "p { font-size: 18px; line-height: 1.6; color: #555; }"
				+ "a { color: #FF5722; text-decoration: none; }" + "</style>" + "</head>" + "<body>"
				+ "<div class='container'>" + "<h1>Welcome to Mico</h1>" + "<p>" + response + "</p>"
				+ "<b>File Uploaded to IPFS successfully and saved in Blockchain</b>" + "</div>" + "</body>"
				+ "</html>";
		return styledResponse;
	}

	private HttpHeaders getHttpHeadersForFile(MultipartFile file) {
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.parseMediaType(file.getContentType()));
		headers.setContentDispositionFormData("file", file.getOriginalFilename());
		return headers;
	}

}
