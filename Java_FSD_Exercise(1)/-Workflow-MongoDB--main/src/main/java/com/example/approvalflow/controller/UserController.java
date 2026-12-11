package com.example.approvalflow.controller;
import com.example.approvalflow.dto.*;
import com.example.approvalflow.dto.UserDtos.*;
import com.example.approvalflow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/users")
public class UserController {
 private final UserService service;
 public UserController(UserService s){service=s;}
 @PostMapping public ResponseEntity<ApiResponse<UserResponse>> create(@Valid @RequestBody CreateUser d){
  return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("User created",service.create(d)));
 }
 @GetMapping public ApiResponse<List<UserResponse>> all(){return ApiResponse.ok("Users fetched",service.all());}
 @GetMapping("/{id}") public ApiResponse<UserResponse> get(@PathVariable String id){return ApiResponse.ok("User fetched",service.get(id));}
 public record ActiveUpdate(boolean active){}
 @PatchMapping("/{id}/active") public ApiResponse<UserResponse> active(@PathVariable String id,@RequestBody ActiveUpdate d){
  return ApiResponse.ok("User active status updated",service.active(id,d.active()));
 }
}
