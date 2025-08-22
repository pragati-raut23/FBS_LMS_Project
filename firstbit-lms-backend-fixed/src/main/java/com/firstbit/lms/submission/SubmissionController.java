
package com.firstbit.lms.submission;

import com.firstbit.lms.assignment.Assignment;
import com.firstbit.lms.assignment.AssignmentRepository;
import com.firstbit.lms.submission.dto.SubmitRequest;
import com.firstbit.lms.user.User;
import com.firstbit.lms.user.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

  private final SubmissionRepository submissions;
  private final AssignmentRepository assignments;
  private final UserRepository users;

  public SubmissionController(SubmissionRepository submissions, AssignmentRepository assignments, UserRepository users) {
    this.submissions = submissions; this.assignments = assignments; this.users = users;
  }

  @PostMapping("/student/{studentId}")
  public ResponseEntity<Map<String,Object>> submit(@PathVariable Long studentId, @RequestBody SubmitRequest req){
    Assignment a = assignments.findById(req.getAssignmentId()).orElseThrow();
    User u = users.findById(studentId).orElseThrow();
    Submission s = new Submission();
    s.setAssignment(a);
    s.setStudent(u);
    s.setLanguage(req.getLanguage());
    s.setCode(req.getCode());
    s.setResult("{\"status\":\"PENDING\",\"detail\":\"Judge0 integration todo\"}");
    s.setSubmittedAt(Instant.now());
    submissions.save(s);
    Map<String,Object> resp = new HashMap<>();
    resp.put("id", s.getId());
    resp.put("assignmentId", a.getId());
    resp.put("studentId", u.getId());
    resp.put("result", s.getResult());
    return ResponseEntity.ok(resp);
  }

  @GetMapping
  public List<Submission> list(@RequestParam Long assignmentId){ return submissions.findByAssignmentId(assignmentId); }
}
