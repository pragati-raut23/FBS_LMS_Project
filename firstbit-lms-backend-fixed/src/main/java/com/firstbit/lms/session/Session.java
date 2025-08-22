
package com.firstbit.lms.session;

import com.firstbit.lms.batch.Batch;
import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="sessions")
public class Session {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable=false) private String title;

  @ManyToOne @JoinColumn(name="batch_id")
  private Batch batch;

  private Instant startAt;
  private Instant endAt;
  private String meetingLink;

  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public String getTitle(){ return title; }
  public void setTitle(String title){ this.title = title; }
  public Batch getBatch(){ return batch; }
  public void setBatch(Batch batch){ this.batch = batch; }
  public Instant getStartAt(){ return startAt; }
  public void setStartAt(Instant startAt){ this.startAt = startAt; }
  public Instant getEndAt(){ return endAt; }
  public void setEndAt(Instant endAt){ this.endAt = endAt; }
  public String getMeetingLink(){ return meetingLink; }
  public void setMeetingLink(String meetingLink){ this.meetingLink = meetingLink; }
}
