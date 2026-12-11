package com.example.approvalflow.dto;
import com.example.approvalflow.enums.*;
import jakarta.validation.constraints.*;
import java.time.Instant;
import java.util.List;
public class RequestDtos {
 public record CreateRequest(@NotBlank @Size(max=120) String title,@NotBlank @Size(max=2000) String description,
  @NotNull RequestCategory category,@NotNull RequestPriority priority,@NotBlank String createdByUserId) {}
 public record SubmitRequest(@NotBlank String reviewerUserId,@Min(1) @Max(720) int slaHours) {}
 public record DecisionRequest(@NotBlank String reviewerUserId,String reason) {}
 public record RequestResponse(String id,String requestNo,String title,String description,RequestCategory category,
  RequestPriority priority,RequestStatus status,Object createdBy,Object assignedReviewer,Instant submittedAt,
  Object sla,Object decision,boolean archived,boolean deleted,List<?> history,Instant createdAt,Instant updatedAt) {}
}
