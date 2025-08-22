
package com.firstbit.lms.assignment.dto;

public class AssignmentCreateDto {
  private String title;
  private Long batchId;
  private Long sessionId;

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public Long getBatchId() { return batchId; }
  public void setBatchId(Long batchId) { this.batchId = batchId; }
  public Long getSessionId() { return sessionId; }
  public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
}
