package com.example.insurance.Repository;

import org.springframework.data.repository.CrudRepository;

import com.example.insurance.model.Policy;


public interface PolicyRepo extends CrudRepository<Policy, String> {

}
