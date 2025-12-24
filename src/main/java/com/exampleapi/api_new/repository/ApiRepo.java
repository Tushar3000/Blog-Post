package com.exampleapi.api_new.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exampleapi.api_new.Api;
import java.util.List;


public interface ApiRepo extends JpaRepository<Api,Long> {

     List<Api> findByContentIgnoreCaseContaining(String word);
     List<Api> findBytitleIgnoreCaseContaining(String word);
     List<Api> findByCategoryIgnoreCaseContaining(String word);
}