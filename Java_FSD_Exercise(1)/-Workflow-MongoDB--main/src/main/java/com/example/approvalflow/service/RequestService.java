package com.example.approvalflow.service;
import com.example.approvalflow.dto.RequestDtos.*;
import com.example.approvalflow.enums.*;
import com.example.approvalflow.exception.*;
import com.example.approvalflow.model.*;
import com.example.approvalflow.model.ApprovalRequest.*;
import com.example.approvalflow.repository.*;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;
@Service
public class RequestService {
 private final RequestRepository requests; private final UserRepository users;
 public RequestService(RequestRepository r,UserRepository u){requests=r;users=u;}
 public ApprovalRequest create(CreateRequest d){
  User creator=active(d.createdByUserId());
  ApprovalRequest r=new ApprovalRequest();
  r.setRequestNo("REQ-"+java.time.Year.now()+"-"+UUID.randomUUID().toString().substring(0,8).toUpperCase());
  r.setTitle(d.title());r.setDescription(d.description());r.setCategory(d.category());r.setPriority(d.priority());
  r.setStatus(RequestStatus.DRAFT);r.setCreatedBy(new UserSnapshot(creator.getId(),creator.getName()));
  Instant now=Instant.now();r.setCreatedAt(now);r.setUpdatedAt(now);
  r.getHistory().add(new HistoryEntry("CREATED",null,RequestStatus.DRAFT,actor(creator), "Request created",now));
  return requests.save(r);
 }
 public List<ApprovalRequest> all(){return requests.findByDeletedFalseAndArchivedFalse();}
 public ApprovalRequest get(String id){return requests.findById(id).filter(x->!x.isDeleted()).orElseThrow(()->new ResourceNotFoundException("Request not found"));}
 public List<ApprovalRequest> byUser(String id){return requests.findByCreatedByUserIdAndDeletedFalse(id);}
 public ApprovalRequest submit(String id,SubmitRequest d){
  ApprovalRequest r=get(id); requireStatus(r,RequestStatus.DRAFT);
  User reviewer=active(d.reviewerUserId());
  if(reviewer.getRole()!=Role.REVIEWER && reviewer.getRole()!=Role.ADMIN)throw new BadRequestException("Assigned user must be a REVIEWER or ADMIN");
  transition(r,RequestStatus.PENDING,"SUBMITTED",reviewer,"Request submitted");
  r.setAssignedReviewer(new UserSnapshot(reviewer.getId(),reviewer.getName()));r.setSubmittedAt(Instant.now());
  r.setSla(new SlaInfo(Instant.now().plusSeconds(d.slaHours()*3600L)));
  return requests.save(r);
 }
 public ApprovalRequest decide(String id,DecisionRequest d,boolean approve){
  ApprovalRequest r=get(id);
  if(r.getStatus()!=RequestStatus.PENDING && r.getStatus()!=RequestStatus.ESCALATED)throw new BadRequestException("Only PENDING or ESCALATED requests can be decided");
  User reviewer=active(d.reviewerUserId());
  if(reviewer.getRole()!=Role.REVIEWER && reviewer.getRole()!=Role.ADMIN)throw new BadRequestException("Only REVIEWER or ADMIN can decide requests");
  if(r.getAssignedReviewer()!=null && !reviewer.getRole().equals(Role.ADMIN) && !r.getAssignedReviewer().getUserId().equals(reviewer.getId()))
   throw new BadRequestException("Request is assigned to another reviewer");
  RequestStatus target=approve?RequestStatus.APPROVED:RequestStatus.REJECTED;
  RequestStatus from=r.getStatus();Instant now=Instant.now();
  r.setStatus(target);r.setDecision(new Decision(approve?"APPROVED":"REJECTED",actor(reviewer),d.reason(),now));
  r.getHistory().add(new HistoryEntry(approve?"APPROVED":"REJECTED",from,target,actor(reviewer),d.reason(),now));
  r.setUpdatedAt(now);r.setVersion(r.getVersion()+1);return requests.save(r);
 }
 public ApprovalRequest escalate(String id,String actorId){
  ApprovalRequest r=get(id);if(r.getStatus()!=RequestStatus.PENDING)throw new BadRequestException("Only PENDING requests can be escalated");
  if(r.getSla()==null || r.getSla().getDueAt()==null || Instant.now().isBefore(r.getSla().getDueAt()))throw new BadRequestException("SLA deadline has not passed");
  User actor=active(actorId);if(actor.getRole()==Role.USER)throw new BadRequestException("Only a reviewer or admin can escalate");
  r.getSla().setBreached(true);r.getSla().setBreachedAt(Instant.now());r.setEscalatedAt(Instant.now());
  transition(r,RequestStatus.ESCALATED,"ESCALATED",actor,"SLA breached");return requests.save(r);
 }
 public ApprovalRequest close(String id,String actorId){
  ApprovalRequest r=get(id);if(r.getStatus()!=RequestStatus.APPROVED && r.getStatus()!=RequestStatus.REJECTED)throw new BadRequestException("Only decided requests can be closed");
  User u=active(actorId);transition(r,RequestStatus.CLOSED,"CLOSED",u,"Request closed");r.setClosedAt(Instant.now());return requests.save(r);
 }
 public ApprovalRequest archive(String id){ApprovalRequest r=get(id);r.setArchived(true);r.setArchivedAt(Instant.now());r.setUpdatedAt(Instant.now());return requests.save(r);}
 public ApprovalRequest softDelete(String id){ApprovalRequest r=get(id);r.setDeleted(true);r.setDeletedAt(Instant.now());r.setUpdatedAt(Instant.now());return requests.save(r);}
 private User active(String id){User u=users.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found: "+id));if(!u.isActive())throw new BadRequestException("User is inactive");return u;}
 private DecisionActor actor(User u){return new DecisionActor(u.getId(),u.getName(),u.getRole().name());}
 private void requireStatus(ApprovalRequest r,RequestStatus s){if(r.getStatus()!=s)throw new BadRequestException("Request must be "+s);}
 private void transition(ApprovalRequest r,RequestStatus to,String action,User by,String remarks){
  RequestStatus from=r.getStatus();Instant now=Instant.now();r.setStatus(to);
  r.getHistory().add(new HistoryEntry(action,from,to,actor(by),remarks,now));r.setUpdatedAt(now);r.setVersion(r.getVersion()+1);
 }
}
