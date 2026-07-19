package com.exam.InsuranceService.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.exam.InsuranceService.model.ShortlistedItem;


@Repository

public interface ShortlistedItemRepository extends CrudRepository<ShortlistedItem, Long> {
    List<ShortlistedItem> findByShortlistedDate(LocalDate shortlistedDate);

}
