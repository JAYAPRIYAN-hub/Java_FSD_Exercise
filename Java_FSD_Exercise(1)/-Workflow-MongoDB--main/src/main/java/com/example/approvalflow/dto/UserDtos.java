package com.example.approvalflow.dto;
import com.example.approvalflow.enums.Role;
import jakarta.validation.constraints.*;
public class UserDtos {
 public record CreateUser(@NotBlank String name,@Email @NotBlank String email,@NotBlank String passwordHash,@NotNull Role role) {}
 public record UserResponse(String id,String name,String email,Role role,boolean active,int activeRequestCount) {}
}
