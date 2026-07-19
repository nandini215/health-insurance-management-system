package com.example.insurance.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.insurance.model.MyData;

@Repository
public interface MydataRepo extends CrudRepository<MyData, Long>{



}

