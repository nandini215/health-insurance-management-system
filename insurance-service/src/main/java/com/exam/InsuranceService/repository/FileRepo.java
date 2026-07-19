package com.exam.InsuranceService.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.PdfUpload;

@Repository
public interface FileRepo extends CrudRepository <PdfUpload,Long> {
}
