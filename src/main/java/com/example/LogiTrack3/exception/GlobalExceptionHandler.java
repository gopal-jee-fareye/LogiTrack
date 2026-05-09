//package com.example.LogiTrack3.exception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import java.util.HashMap;
//import java.util.Map;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(InvalidInputException.class)
//    public ResponseEntity<Map<String, String>> handleInvalidInput(InvalidInputException ex) {
//        Map<String, String> errorMap = new HashMap<>();
//        errorMap.put("error", "BAD_REQUEST");
//        errorMap.put("message", ex.getMessage());
//        // This line changes the 500 error to a 400 error in Postman
//        return new ResponseEntity<>(errorMap, HttpStatus.BAD_REQUEST);
//    }
//
//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<Map<String, String>> handleNotFound(ResourceNotFoundException ex) {
//        Map<String, String> errorMap = new HashMap<>();
//        errorMap.put("error", "NOT_FOUND");
//        errorMap.put("message", ex.getMessage());
//        return new ResponseEntity<>(errorMap, HttpStatus.NOT_FOUND);
//    }
//
//    // This catches internal Spring/Hibernate errors that happen during mapping
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<Map<String, String>> handleGeneralError(Exception ex) {
//        Map<String, String> errorMap = new HashMap<>();
//        errorMap.put("error", "INTERNAL_ERROR");
//        errorMap.put("message", "An unexpected error occurred. please reenter unique ID/tracking no");
//        return new ResponseEntity<>(errorMap, HttpStatus.INTERNAL_SERVER_ERROR);
//    }
//
//
//}