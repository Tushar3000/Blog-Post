package com.exampleapi.api_new;

import java.util.Collections;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.AttributeConverter;

public class StringListToJsonConverter  implements AttributeConverter<List<String>,String>{
   private final ObjectMapper objectMapper=new ObjectMapper();
    @Override
    public String convertToDatabaseColumn(List<String> attribute) {
        // TODO Auto-generated method stub
        if(attribute==null)
            {
                return null;
            }
            try {
                String json=objectMapper.writeValueAsString(attribute);
                
                return json;
            } catch (JsonProcessingException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        throw new UnsupportedOperationException("Unimplemented method 'convertToDatabaseColumn'");
    }

    @Override
    public List<String> convertToEntityAttribute(String dbData) {
        // TODO Auto-generated method stub
        if(dbData==null)
            {
                return Collections.emptyList();
            }
            try {
                return objectMapper.readValue(dbData, objectMapper.getTypeFactory().constructCollectionType(List.class, String.class));
            } catch (JsonMappingException e) {

                // TODO Auto-generated catch block
                e.printStackTrace();
                return null;
            } catch (JsonProcessingException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                return null;
            }
            
       // throw new UnsupportedOperationException("Unimplemented method 'convertToEntityAttribute'");
    }
    
}
