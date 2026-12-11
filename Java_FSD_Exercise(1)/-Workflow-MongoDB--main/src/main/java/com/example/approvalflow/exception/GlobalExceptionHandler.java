package com.example.approvalflow.exception;
import com.example.approvalflow.dto.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class)
 ResponseEntity<ApiErrorResponse> notFound(Exception e,HttpServletRequest r){return build(e.getMessage(),404,r,Map.of());}
 @ExceptionHandler({BadRequestException.class,IllegalArgumentException.class})
 ResponseEntity<ApiErrorResponse> bad(Exception e,HttpServletRequest r){return build(e.getMessage(),400,r,Map.of());}
 @ExceptionHandler(DuplicateKeyException.class)
 ResponseEntity<ApiErrorResponse> duplicate(Exception e,HttpServletRequest r){return build("A record with this unique value already exists",409,r,Map.of());}
 @ExceptionHandler(MethodArgumentNotValidException.class)
 ResponseEntity<ApiErrorResponse> validation(MethodArgumentNotValidException e,HttpServletRequest r){
  Map<String,String> errors=new LinkedHashMap<>();
  e.getBindingResult().getFieldErrors().forEach(x->errors.put(x.getField(),x.getDefaultMessage()));
  return build("Validation failed",400,r,errors);
 }
 @ExceptionHandler(Exception.class)
 ResponseEntity<ApiErrorResponse> other(Exception e,HttpServletRequest r){return build("An unexpected server error occurred",500,r,Map.of());}
 private ResponseEntity<ApiErrorResponse> build(String m,int s,HttpServletRequest r,Map<String,String> f){
  return ResponseEntity.status(s).body(new ApiErrorResponse(false,m,s,r.getRequestURI(),Instant.now(),f));
 }
}
