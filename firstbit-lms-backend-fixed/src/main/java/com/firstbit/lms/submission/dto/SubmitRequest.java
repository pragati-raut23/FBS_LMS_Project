
package com.firstbit.lms.submission.dto;

public class SubmitRequest {
  private Long assignmentId;
  private String language;
  private String code;

  public Long getAssignmentId() { return assignmentId; }
  public void setAssignmentId(Long assignmentId) { this.assignmentId = assignmentId; }
  public String getLanguage() { return language; }
  public void setLanguage(String language) { this.language = language; }
  public String getCode() { return code; }
  public void setCode(String code) { this.code = code; }
}
