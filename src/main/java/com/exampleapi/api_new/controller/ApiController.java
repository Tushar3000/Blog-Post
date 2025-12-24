package com.exampleapi.api_new.controller;

import java.util.List;
import java.util.Optional;

import org.apache.tomcat.util.http.parser.HttpParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.exampleapi.api_new.Api;
import com.exampleapi.api_new.service.ApiService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class ApiController {
    
    @Autowired
    private ApiService apiService;

    @PostMapping("/create")
    public ResponseEntity<Api> createBlog(@RequestBody Api api)
    {
        
        System.out.println(api.getTags());
        
        return new ResponseEntity<>(apiService.createBlog(api),HttpStatus.CREATED);

    }
    @GetMapping("fetchAll")
    public List<Api> fetchAllBlog(){
        return apiService.fetchAllBlog();
    }
    @PutMapping("update/{id}")
    public ResponseEntity<Api> updateBlog(@RequestBody Api api,@PathVariable("id") Long id)
    {
        Optional<Api>api1=apiService.updateBlog(api, id);
        if(api1.isEmpty())
            {
                return ResponseEntity.of(api1);
            }
            return new ResponseEntity<>(api1.get(),HttpStatus.OK);
    }        

 @DeleteMapping("/delete/{id}")
    public ResponseEntity<Api> deleteBlog(@PathVariable("id") Long id)
    {
        Optional<Api> api1=apiService.deleteBlog(id);
        if(api1==null)
            {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
      
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);  
    }
@GetMapping("/fetch/{id}")

    public ResponseEntity<Api> fetchBlog(@PathVariable Long id)
    {
        Api api=apiService.fetchBlog(id);
        if(api==null)
            {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        return new ResponseEntity<>(api,HttpStatus.OK);

    }       
    @GetMapping("/fetchPart/{word}")

    public ResponseEntity<List<Api>> fetchPartBlog(@PathVariable String word)
    {
        List<Api> api=apiService.fetchPartBlog(word);
        if(api==null)
            {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        return new ResponseEntity<>(api,HttpStatus.OK);

    }   
    
}

