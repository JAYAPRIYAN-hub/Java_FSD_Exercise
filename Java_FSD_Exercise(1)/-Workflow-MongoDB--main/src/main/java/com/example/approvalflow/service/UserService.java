package com.example.approvalflow.service;
import com.example.approvalflow.dto.UserDtos.*;
import com.example.approvalflow.exception.*;
import com.example.approvalflow.model.User;
import com.example.approvalflow.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
@Service
public class UserService {
 private final UserRepository repo;
 public UserService(UserRepository repo){this.repo=repo;}
 public User requireActive(String id){
  User u=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found: "+id));
  if(!u.isActive())throw new BadRequestException("User is inactive");
  return u;
 }
 public UserResponse create(CreateUser d){
  if(repo.existsByEmail(d.email()))throw new BadRequestException("Email already exists");
  User u=new User(d.name(),d.email(),d.passwordHash(),d.role()); return response(repo.save(u));
 }
 public List<UserResponse> all(){return repo.findAll().stream().map(this::response).toList();}
 public UserResponse get(String id){return response(repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found")));}
 public UserResponse active(String id,boolean active){
  User u=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found"));
  u.setActive(active);u.setUpdatedAt(Instant.now());u.setVersion(u.getVersion()+1);return response(repo.save(u));
 }
 private UserResponse response(User u){return new UserResponse(u.getId(),u.getName(),u.getEmail(),u.getRole(),u.isActive(),u.getActiveRequestCount());}
}
