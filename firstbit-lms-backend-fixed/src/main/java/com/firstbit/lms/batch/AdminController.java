
package com.firstbit.lms.batch;

import com.firstbit.lms.batch.dto.CreateBatchDto;
import com.firstbit.lms.batch.dto.CreateUserDto;
import com.firstbit.lms.user.Role;
import com.firstbit.lms.user.User;
import com.firstbit.lms.user.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

  private final UserRepository users;
  private final BatchRepository batches;
  private final PasswordEncoder encoder;

  public AdminController(UserRepository users, BatchRepository batches, PasswordEncoder encoder) {
    this.users = users; this.batches = batches; this.encoder = encoder;
  }

  @PostMapping("/users")
  public ResponseEntity<User> createUser(@RequestBody CreateUserDto dto){
    User u = new User();
    u.setName(dto.getName());
    u.setEmail(dto.getEmail());
    u.setMobile(dto.getMobile());
    u.setRole(Role.valueOf(dto.getRole()));
    if (dto.getPassword()!=null && !dto.getPassword().isBlank()) u.setPasswordHash(encoder.encode(dto.getPassword()));
    return ResponseEntity.ok(users.save(u));
  }

  @PostMapping("/batches")
  public ResponseEntity<Batch> createBatch(@RequestBody CreateBatchDto dto){
    Batch b = new Batch();
    b.setName(dto.getName());
    if (dto.getTrainerId()!=null) users.findById(dto.getTrainerId()).ifPresent(b::setTrainer);
    Set<User> studs = new HashSet<>();
    if (dto.getStudentIds()!=null) {
      for (Long sid : dto.getStudentIds()) users.findById(sid).ifPresent(studs::add);
    }
    b.setStudents(studs);
    return ResponseEntity.ok(batches.save(b));
  }

  @GetMapping("/batches")
  public List<Batch> listBatches(){ return batches.findAll(); }
}
