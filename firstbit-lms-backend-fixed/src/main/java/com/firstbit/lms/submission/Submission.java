
package com.firstbit.lms.submission;

import com.firstbit.lms.assignment.Assignment;
import com.firstbit.lms.user.User;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="submissions")
public class Submission {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne @JoinColumn(name="assignment_id")
  private Assignment assignment;

  @ManyToOne @JoinColumn(name="student_id")
  private User student;

  private String language;

  @Column(columnDefinition = "text")
  private String code;

  @Column(columnDefinition = "text")
  private String result;

  private Instant submittedAt;

  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public Assignment getAssignment(){ return assignment; }
  public void setAssignment(Assignment assignment){ this.assignment = assignment; }
  public User getStudent(){ return student; }
  public void setStudent(User student){ this.student = student; }
  public String getLanguage(){ return language; }
  public void setLanguage(String language){ this.language = language; }
  public String getCode(){ return code; }
  public void setCode(String code){ this.code = code; }
  public String getResult(){ return result; }
  public void setResult(String result){ this.result = result; }
  public Instant getSubmittedAt(){ return submittedAt; }
  public void setSubmittedAt(Instant submittedAt){ this.submittedAt = submittedAt; }
}
