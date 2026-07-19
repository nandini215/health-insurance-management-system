package com.exam.InsuranceService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.InsuranceService.utility.PdfGenerator;

@RestController
public class SampleController {

    private final PdfGenerator sampleComponent;

    @Autowired // or @Resource
    public SampleController(PdfGenerator sampleComponent) {
        this.sampleComponent = sampleComponent;
    }

    @GetMapping("/execute")
    public String executeSampleComponent() {
        // Access methods or properties of SampleComponent
       // sampleComponent.generatePdfReport();
        return "SampleComponent executed!";
    }
}
