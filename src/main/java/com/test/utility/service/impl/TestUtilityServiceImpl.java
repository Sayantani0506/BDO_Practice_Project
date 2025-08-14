package com.test.utility.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.utility.exception.MandatoryFieldBlankException;
import com.test.utility.model.UserDetails;
import com.test.utility.model.UserDetailsList;
import com.test.utility.service.TestUtilityService;
import com.utility.feign.GenericFeignClient;
import com.utility.util.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class TestUtilityServiceImpl implements TestUtilityService {

    @Autowired
    private GenericFeignClient genericFeignClient;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private Util util;

    @Value("${base.url}")
    private String baseUrl;

    @Value("${get.url}")
    private String getUrl;

    @Value("${get.all.url}")
    private String getAllUrl;

    @Value("${post.user.return.object.url}")
    private String postUserWithReturnObject;



    @Override
    public UserDetails get(final Map<String, Object> headers, Map<String, Object> keys) {
        UserDetails userDetails = null;
        final Optional<ResponseEntity<Object>> response = genericFeignClient.get(URI.create(baseUrl + getUrl), headers, keys);
        if (response.isPresent()) {
            Object responseBody = response.get().getBody();
            userDetails = objectMapper.convertValue(responseBody, UserDetails.class);
        }
       // throw new InvalidAgeException("Error fetching user details"); // Handle error appropriately
        return userDetails;
    }

    @Override
    public UserDetailsList getAll(final Map<String, Object> headers) {
        UserDetailsList userDetailsList = null;
        final Optional<ResponseEntity<Object>> response = genericFeignClient.get(URI.create(baseUrl + getAllUrl), headers, new HashMap<>());
        if (response.isPresent()) {
            Object responseBody = response.get().getBody();
            userDetailsList = objectMapper.convertValue(responseBody, UserDetailsList.class);
            util.printLog(userDetailsList);
        }
        return userDetailsList;
    }

    @Override
    public UserDetails postUserWithReturnObject(final Map<String, Object> headers, UserDetails user) {
        UserDetails userDetails = null;
        if(user.getUser()!=null && user.getUser().getName()!=null &&
                !user.getUser().getName().isBlank() &&
                 user.getUser().getEmail()!=null &&
                !user.getUser().getEmail().isBlank()){
            final Optional<ResponseEntity<Object>> response = genericFeignClient.postWithReturnObject(URI.create(baseUrl + postUserWithReturnObject), headers, user);
            if (response.isPresent()) {
                Object responseBody = response.get().getBody();
                userDetails = objectMapper.convertValue(responseBody, UserDetails.class);
            }
        }else {
            throw new MandatoryFieldBlankException("Please provide mandatory fields");
        }
        return userDetails;
    }

}
