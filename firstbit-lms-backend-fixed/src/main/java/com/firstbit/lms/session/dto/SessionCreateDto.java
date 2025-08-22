
package com.firstbit.lms.session.dto;

public class SessionCreateDto {
  private String title;
  private Long batchId;
  private String startAt;
  private String endAt;
  private String meetingLink;

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public Long getBatchId() { return batchId; }
  public void setBatchId(Long batchId) { this.batchId = batchId; }
  public String getStartAt() { return startAt; }
  public void setStartAt(String startAt) { this.startAt = startAt; }
  public String getEndAt() { return endAt; }
  public void setEndAt(String endAt) { this.endAt = endAt; }
  public String getMeetingLink() { return meetingLink; }
  public void setMeetingLink(String meetingLink) { this.meetingLink = meetingLink; }
}
