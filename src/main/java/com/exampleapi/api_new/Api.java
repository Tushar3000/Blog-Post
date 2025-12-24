package com.exampleapi.api_new;

import java.time.LocalDateTime;
import java.util.List;

import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.fasterxml.jackson.annotation.JsonSubTypes.Type;


import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Converter;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="Post")
public class Api {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long api_id;
    
    private String title;
    private String content;
    private String category;
  @Convert(converter=StringListToJsonConverter.class)
  @Column(name="Tags",columnDefinition = "json")
    private List<String> Tags;
    
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

public Api(){}
public Api(String title,String Content,String category,List<String>Tags,LocalDateTime createdAt,LocalDateTime updatedAt){
    this.title=title;
    this.content=Content;
    this.Tags=Tags;
    this.category=category;
    
}
@PrePersist
public void onCreate()
{
    created_at=LocalDateTime.now();
    updated_at=LocalDateTime.now();
}
@PreUpdate
public void onUpdate()
{
    updated_at=LocalDateTime.now();
}

public Long getId()
{
    return this.api_id;
}
public void setId(Long api_id)
{
    this.api_id=api_id;
}
public String getTitle()
{
    return this.title;
}
public void setTitle(String title)
{
    
    this.title=title;
}
public String getContent()
{
    
    return this.content;
}
public void setContent(String Content)
{
   
    this.content=Content;
}
public List<String> getTags()
{
    return this.Tags;
}
public void settags(List<String> Tags)
{
    
    this.Tags=Tags;
}
public String getCategory()
{
    return this.category;
}
public void setCategory(String category)
{
    
    this.category=category;
}
public LocalDateTime getCreatedAt()
{
    return this.created_at;
}

public LocalDateTime getUpdatedAt()
{
    return this.updated_at;
}


}
/*
{
  "id": 1,
  "title": "My First Blog Post",
  "content": "This is the content of my first blog post.",
  "category": "Technology",
  "tags": ["Tech", "Programming"],
  "createdAt": "2021-09-01T12:00:00Z",
  "updatedAt": "2021-09-01T12:00:00Z"
}
 */