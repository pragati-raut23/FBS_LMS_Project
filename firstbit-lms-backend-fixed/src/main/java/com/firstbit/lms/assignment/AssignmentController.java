package com.firstbit.lms.assignment;

import com.firstbit.lms.assignment.dto.AssignmentCreateDto;
import com.firstbit.lms.assignment.dto.UnlockDto;
import com.firstbit.lms.batch.BatchRepository;
import com.firstbit.lms.session.SessionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    private final AssignmentRepository assignments;
    private final BatchRepository batches;
    private final SessionRepository sessions;

    public AssignmentController(AssignmentRepository assignments,
                                BatchRepository batches,
                                SessionRepository sessions) {
        this.assignments = assignments;
        this.batches = batches;
        this.sessions = sessions;
    }

    @PostMapping
    public ResponseEntity<Assignment> create(@RequestBody AssignmentCreateDto dto) {
        Assignment a = new Assignment();
        a.setTitle(dto.getTitle());
        if (dto.getBatchId() != null)
            batches.findById(dto.getBatchId()).ifPresent(a::setBatch);
        if (dto.getSessionId() != null)
            sessions.findById(dto.getSessionId()).ifPresent(a::setSession);
        a.setUnlocked(false);
        return ResponseEntity.ok(assignments.save(a));
    }

    @PatchMapping("/{id}/unlock")
    public ResponseEntity<Assignment> unlock(@PathVariable Long id, @RequestBody UnlockDto dto) {
        Assignment a = assignments.findById(id).orElseThrow();
        a.setUnlocked(dto.isUnlocked());
        return ResponseEntity.ok(assignments.save(a));
    }

    @GetMapping
    public List<Assignment> list(@RequestParam Long batchId) {
        return assignments.findByBatchId(batchId);
    }
}
