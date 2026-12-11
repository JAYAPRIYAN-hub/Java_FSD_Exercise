package com.example.approvalflow.model;
import com.example.approvalflow.enums.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
import java.util.*;
@Document(collection="requests")
public class ApprovalRequest {
 @Id private String id;
 @Indexed(unique=true) private String requestNo;
 private String title, description;
 private RequestCategory category;
 private RequestPriority priority;
 private RequestStatus status=RequestStatus.DRAFT;
 private UserSnapshot createdBy, assignedReviewer;
 private Instant submittedAt, escalatedAt, closedAt, archivedAt, deletedAt, createdAt, updatedAt;
 private SlaInfo sla;
 private Decision decision;
 private boolean archived, deleted;
 private List<HistoryEntry> history=new ArrayList<>();
 private int version;
 public ApprovalRequest() {}
 public String getId(){return id;} public void setId(String v){id=v;}
 public String getRequestNo(){return requestNo;} public void setRequestNo(String v){requestNo=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public RequestCategory getCategory(){return category;} public void setCategory(RequestCategory v){category=v;}
 public RequestPriority getPriority(){return priority;} public void setPriority(RequestPriority v){priority=v;}
 public RequestStatus getStatus(){return status;} public void setStatus(RequestStatus v){status=v;}
 public UserSnapshot getCreatedBy(){return createdBy;} public void setCreatedBy(UserSnapshot v){createdBy=v;}
 public UserSnapshot getAssignedReviewer(){return assignedReviewer;} public void setAssignedReviewer(UserSnapshot v){assignedReviewer=v;}
 public Instant getSubmittedAt(){return submittedAt;} public void setSubmittedAt(Instant v){submittedAt=v;}
 public Instant getEscalatedAt(){return escalatedAt;} public void setEscalatedAt(Instant v){escalatedAt=v;}
 public Instant getClosedAt(){return closedAt;} public void setClosedAt(Instant v){closedAt=v;}
 public Instant getArchivedAt(){return archivedAt;} public void setArchivedAt(Instant v){archivedAt=v;}
 public Instant getDeletedAt(){return deletedAt;} public void setDeletedAt(Instant v){deletedAt=v;}
 public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant v){createdAt=v;}
 public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant v){updatedAt=v;}
 public SlaInfo getSla(){return sla;} public void setSla(SlaInfo v){sla=v;}
 public Decision getDecision(){return decision;} public void setDecision(Decision v){decision=v;}
 public boolean isArchived(){return archived;} public void setArchived(boolean v){archived=v;}
 public boolean isDeleted(){return deleted;} public void setDeleted(boolean v){deleted=v;}
 public List<HistoryEntry> getHistory(){return history;} public void setHistory(List<HistoryEntry> v){history=v;}
 public int getVersion(){return version;} public void setVersion(int v){version=v;}
 public static class UserSnapshot {
  private String userId,name;
  public UserSnapshot(){} public UserSnapshot(String id,String name){this.userId=id;this.name=name;}
  public String getUserId(){return userId;} public void setUserId(String v){userId=v;}
  public String getName(){return name;} public void setName(String v){name=v;}
 }
 public static class SlaInfo {
  private Instant dueAt,breachedAt; private boolean breached;
  public SlaInfo(){} public SlaInfo(Instant dueAt){this.dueAt=dueAt;}
  public Instant getDueAt(){return dueAt;} public void setDueAt(Instant v){dueAt=v;}
  public boolean isBreached(){return breached;} public void setBreached(boolean v){breached=v;}
  public Instant getBreachedAt(){return breachedAt;} public void setBreachedAt(Instant v){breachedAt=v;}
 }
 public static class DecisionActor {
  private String userId,name,role;
  public DecisionActor(){} public DecisionActor(String id,String name,String role){this.userId=id;this.name=name;this.role=role;}
  public String getUserId(){return userId;} public void setUserId(String v){userId=v;}
  public String getName(){return name;} public void setName(String v){name=v;}
  public String getRole(){return role;} public void setRole(String v){role=v;}
 }
 public static class Decision {
  private String outcome,reason; private DecisionActor by; private Instant at;
  public Decision(){} public Decision(String outcome,DecisionActor by,String reason,Instant at){this.outcome=outcome;this.by=by;this.reason=reason;this.at=at;}
  public String getOutcome(){return outcome;} public void setOutcome(String v){outcome=v;}
  public String getReason(){return reason;} public void setReason(String v){reason=v;}
  public DecisionActor getBy(){return by;} public void setBy(DecisionActor v){by=v;}
  public Instant getAt(){return at;} public void setAt(Instant v){at=v;}
 }
 public static class HistoryEntry {
  private String action,remarks; private RequestStatus fromStatus,toStatus; private DecisionActor performedBy; private Instant at;
  public HistoryEntry(){} public HistoryEntry(String action,RequestStatus from,RequestStatus to,DecisionActor actor,String remarks,Instant at){this.action=action;this.fromStatus=from;this.toStatus=to;this.performedBy=actor;this.remarks=remarks;this.at=at;}
  public String getAction(){return action;} public void setAction(String v){action=v;}
  public String getRemarks(){return remarks;} public void setRemarks(String v){remarks=v;}
  public RequestStatus getFromStatus(){return fromStatus;} public void setFromStatus(RequestStatus v){fromStatus=v;}
  public RequestStatus getToStatus(){return toStatus;} public void setToStatus(RequestStatus v){toStatus=v;}
  public DecisionActor getPerformedBy(){return performedBy;} public void setPerformedBy(DecisionActor v){performedBy=v;}
  public Instant getAt(){return at;} public void setAt(Instant v){at=v;}
 }
}
