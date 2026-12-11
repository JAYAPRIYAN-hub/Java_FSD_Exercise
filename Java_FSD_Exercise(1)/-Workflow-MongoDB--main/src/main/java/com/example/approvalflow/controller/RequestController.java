package com.example.approvalflow.controller;
import com.example.approvalflow.dto.*;
import com.example.approvalflow.dto.RequestDtos.*;
import com.example.approvalflow.model.ApprovalRequest;
import com.example.approvalflow.service.RequestService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/requests")
public class RequestController {
 private final RequestService service;
 public RequestController(RequestService s){service=s;}
 @PostMapping public ResponseEntity<ApiResponse<ApprovalRequest>> create(@Valid @RequestBody CreateRequest d){
  return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Request created",service.create(d)));
 }
 @GetMapping public ApiResponse<List<ApprovalRequest>> all(){return ApiResponse.ok("Requests fetched",service.all());}
 @GetMapping("/{id}") public ApiResponse<ApprovalRequest> get(@PathVariable String id){return ApiResponse.ok("Request fetched",service.get(id));}
 @GetMapping("/by-user/{userId}") public ApiResponse<List<ApprovalRequest>> byUser(@PathVariable String userId){return ApiResponse.ok("User requests fetched",service.byUser(userId));}
 @PostMapping("/{id}/submit") public ApiResponse<ApprovalRequest> submit(@PathVariable String id,@Valid @RequestBody SubmitRequest d){return ApiResponse.ok("Request submitted",service.submit(id,d));}
 @PostMapping("/{id}/approve") public ApiResponse<ApprovalRequest> approve(@PathVariable String id,@Valid @RequestBody DecisionRequest d){return ApiResponse.ok("Request approved",service.decide(id,d,true));}
 @PostMapping("/{id}/reject") public ApiResponse<ApprovalRequest> reject(@PathVariable String id,@Valid @RequestBody DecisionRequest d){return ApiResponse.ok("Request rejected",service.decide(id,d,false));}
 public record ActorAction(String actorUserId){}
 @PostMapping("/{id}/escalate") public ApiResponse<ApprovalRequest> escalate(@PathVariable String id,@RequestBody ActorAction d){return ApiResponse.ok("Request escalated",service.escalate(id,d.actorUserId()));}
 @PostMapping("/{id}/close") public ApiResponse<ApprovalRequest> close(@PathVariable String id,@RequestBody ActorAction d){return ApiResponse.ok("Request closed",service.close(id,d.actorUserId()));}
 @PostMapping("/{id}/archive") public ApiResponse<ApprovalRequest> archive(@PathVariable String id){return ApiResponse.ok("Request archived",service.archive(id));}
 @DeleteMapping("/{id}") public ApiResponse<ApprovalRequest> delete(@PathVariable String id){return ApiResponse.ok("Request soft-deleted",service.softDelete(id));}
}
