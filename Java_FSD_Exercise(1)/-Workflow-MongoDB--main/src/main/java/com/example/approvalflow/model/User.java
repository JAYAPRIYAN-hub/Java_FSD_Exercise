package com.example.approvalflow.model;
import com.example.approvalflow.enums.Role;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document(collection="users")
public class User {
 @Id private String id;
 private String name;
 @Indexed(unique=true) private String email;
 private String passwordHash;
 private Role role;
 private boolean active=true;
 private int activeRequestCount;
 private Instant lastLoginAt, createdAt, updatedAt;
 private int version;
 public User() {}
 public User(String name,String email,String passwordHash,Role role) {
  this.name=name;this.email=email;this.passwordHash=passwordHash;this.role=role;
  this.createdAt=Instant.now();this.updatedAt=this.createdAt;
 }
 public String getId(){return id;} public void setId(String v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;}
 public Role getRole(){return role;} public void setRole(Role v){role=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
 public int getActiveRequestCount(){return activeRequestCount;} public void setActiveRequestCount(int v){activeRequestCount=v;}
 public Instant getLastLoginAt(){return lastLoginAt;} public void setLastLoginAt(Instant v){lastLoginAt=v;}
 public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
 public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant v){updatedAt=v;}
 public int getVersion(){return version;} public void setVersion(int v){version=v;}
}
