package com.test.utility.controller;

import com.test.utility.model.UserDetails;
import com.test.utility.model.UserDetailsList;
import com.test.utility.service.TestUtilityService;
import com.utility.util.MethodDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Tag(name = "Mock API", description = "Endpoints for mock user data retrieval")
public class TestingUtilityController {

    @Autowired
    private TestUtilityService testUtilityService;

    @GetMapping(value = "/get")
    @Operation(summary = "Get Single user details", description = "Returns a mock user details")
    @MethodDetails
    public ResponseEntity<UserDetails> get(
            @Parameter(description = "Optional request headers")
            @RequestHeader(required = false) Map<String, Object> headers,
            @Parameter(description = "Optional request parameters")
            @RequestParam(required = false) Map<String, Object> keys) {

        return new ResponseEntity<>(testUtilityService.get(headers, keys), HttpStatus.OK);
    }

    @GetMapping(value = "/getAll")
    @Operation(summary = "Get all user details", description = "Returns a list of mock user details")
    @MethodDetails
    public ResponseEntity<UserDetailsList> getAll(
            @Parameter(description = "Optional request headers")
            @RequestHeader(required = false) Map<String, Object> headers,
            @Parameter(description = "Optional request parameters")
            @RequestParam(required = false) Map<String, Object> keys) {

        return new ResponseEntity<>(testUtilityService.getAll(headers), HttpStatus.OK);
    }

    @PostMapping(value = "/postUserWithReturnObject")
    @Operation(summary = "Add user details", description = "Adds a mock user details and returns the user details as response")
    @MethodDetails
    public ResponseEntity<UserDetails> postUserWithReturnObject(
            @Parameter(description = "Optional request headers")
            @RequestHeader(required = false) Map<String, Object> headers,
            @Parameter(description = "User details to be added")
            @RequestBody UserDetails user) {

        return new ResponseEntity<>(testUtilityService.postUserWithReturnObject(headers, user), HttpStatus.OK);
    }

}
