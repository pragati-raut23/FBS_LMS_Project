
package com.firstbit.lms.batch.dto;

import java.util.List;

public class CreateBatchDto {
  private String name;
  private Long trainerId;
  private List<Long> studentIds;

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public Long getTrainerId() { return trainerId; }
  public void setTrainerId(Long trainerId) { this.trainerId = trainerId; }
  public List<Long> getStudentIds() { return studentIds; }
  public void setStudentIds(List<Long> studentIds) { this.studentIds = studentIds; }
}
