package com.exampleapi.api_new.service;

import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exampleapi.api_new.Api;
import com.exampleapi.api_new.repository.ApiRepo;


@Service
public class ApiServiceImpl implements ApiService{

    @Autowired
    private final ApiRepo apiRepo;

    
    public ApiServiceImpl (ApiRepo apiRepo)
    {
        this.apiRepo=apiRepo;
    }



    @Override
    public Api createBlog(Api api) {

      
        // TODO Auto-generated method stub
      
     
        return apiRepo.save(api);
        
    }

    @Override
    public  Optional<Api> updateBlog(Api blog,Long api_id) {
       
        // TODO Auto-generated method stub
        Optional<Api> blog1=apiRepo.findById(api_id);
       
        if(blog1.isPresent())
            {
               Api blog11=blog1.get();
               blog11.setTitle(blog.getTitle());
               blog11.setCategory(blog.getCategory());
               blog11.settags(blog.getTags());
               blog11.setContent(blog.getContent());
             return Optional.of(apiRepo.save(blog11));
            }
            return Optional.empty();

        }

    

    @Override
    public Optional<Api> deleteBlog(Long api_id) {
        // TODO Auto-generated method stub
        Optional<Api> blog1=apiRepo.findById(api_id);
        if(blog1.isPresent())
            {
        apiRepo.deleteById(api_id);
        return Optional.empty();
            }
            return null;
           
        //throw new UnsupportedOperationException("Unimplemented method 'deleteBlog'");
    }

    @Override
    public Api fetchBlog(Long api_id) {
        // TODO Auto-generated method stub
        Optional<Api> Blog1=apiRepo.findById(api_id);
        if(Blog1.isPresent())
            {
                Api Blog=Blog1.get();
                return Blog;
            }
            return null;

        //throw new UnsupportedOperationException("Unimplemented method 'fetchBlog'");
    }

    @Override
    public List<Api> fetchAllBlog() {
        // TODO Auto-generated method stub
        return (List<Api>) apiRepo.findAll();
        //throw new UnsupportedOperationException("Unimplemented method 'fetchAllBlog'");
    }

    @Override
    public List<Api> fetchPartBlog(String word) {

        List<Api>blog1=apiRepo.findBytitleIgnoreCaseContaining(word);
        List<Api>blog2=apiRepo.findByContentIgnoreCaseContaining(word);
        List<Api>blog3=apiRepo.findByCategoryIgnoreCaseContaining(word);
        Set<Api> blog4=new LinkedHashSet<>(blog1);
        blog4.addAll(blog2);
        blog4.addAll(blog3);
        List<Api>res=new ArrayList<>(blog4);
        return res;

        //throw new UnsupportedOperationException("Unimplemented method 'fetchPartBlog'");
    }

}