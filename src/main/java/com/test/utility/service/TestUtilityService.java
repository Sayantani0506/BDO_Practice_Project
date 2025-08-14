package com.test.utility.service;

import com.test.utility.model.UserDetails;
import com.test.utility.model.UserDetailsList;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface TestUtilityService {

    UserDetails get(Map<String, Object> headers, Map<String, Object> keys);

    UserDetailsList getAll(Map<String, Object> headers);

    UserDetails postUserWithReturnObject(Map<String, Object> headers, UserDetails user);

}
