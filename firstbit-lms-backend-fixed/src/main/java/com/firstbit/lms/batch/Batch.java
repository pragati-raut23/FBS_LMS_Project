
package com.firstbit.lms.batch;

import com.firstbit.lms.user.User;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity @Table(name="batches")
public class Batch {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable=false) private String name;

  @ManyToOne @JoinColumn(name="trainer_id")
  private User trainer;

  @ManyToMany
  @JoinTable(name="batch_students",
    joinColumns=@JoinColumn(name="batch_id"),
    inverseJoinColumns=@JoinColumn(name="student_id"))
  private Set<User> students = new HashSet<>();

  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public String getName(){ return name; }
  public void setName(String name){ this.name = name; }
  public User getTrainer(){ return trainer; }
  public void setTrainer(User trainer){ this.trainer = trainer; }
  public Set<User> getStudents(){ return students; }
  public void setStudents(Set<User> students){ this.students = students; }
}
