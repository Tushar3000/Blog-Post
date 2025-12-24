package com.exampleapi.api_new.service;

import java.util.List;
import java.util.Optional;

import com.exampleapi.api_new.Api;

public interface ApiService {
   Api createBlog(Api api);
   Optional<Api> updateBlog(Api blog,Long api_id);
   Optional<Api> deleteBlog(Long api_id);
   Api fetchBlog(Long api_id);
   List<Api> fetchAllBlog();
   List<Api> fetchPartBlog(String word);    
}
