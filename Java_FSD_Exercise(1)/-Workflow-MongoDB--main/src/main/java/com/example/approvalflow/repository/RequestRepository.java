package com.example.approvalflow.repository;
import com.example.approvalflow.model.ApprovalRequest;
import com.example.approvalflow.enums.RequestStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.*;
public interface RequestRepository extends MongoRepository<ApprovalRequest,String> {
 Optional<ApprovalRequest> findByRequestNo(String requestNo);
 List<ApprovalRequest> findByDeletedFalseAndArchivedFalse();
 List<ApprovalRequest> findByCreatedByUserIdAndDeletedFalse(String userId);
 List<ApprovalRequest> findByAssignedReviewerUserIdAndStatusAndDeletedFalse(String reviewerId, RequestStatus status);
}
