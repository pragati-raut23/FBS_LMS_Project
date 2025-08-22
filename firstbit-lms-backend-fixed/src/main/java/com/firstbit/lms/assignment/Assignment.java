
package com.firstbit.lms.assignment;

import com.firstbit.lms.batch.Batch;
import com.firstbit.lms.session.Session;
import jakarta.persistence.*;

@Entity @Table(name="assignments")
public class Assignment {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable=false) private String title;
  @ManyToOne @JoinColumn(name="batch_id") private Batch batch;
  @ManyToOne @JoinColumn(name="session_id") private Session session;
  @Column(nullable=false) private boolean unlocked = false;

  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public String getTitle(){ return title; }
  public void setTitle(String title){ this.title = title; }
  public Batch getBatch(){ return batch; }
  public void setBatch(Batch batch){ this.batch = batch; }
  public Session getSession(){ return session; }
  public void setSession(Session session){ this.session = session; }
  public boolean isUnlocked(){ return unlocked; }
  public void setUnlocked(boolean unlocked){ this.unlocked = unlocked; }
}
