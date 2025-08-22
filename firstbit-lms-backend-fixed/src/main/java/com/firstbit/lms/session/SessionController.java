
package com.firstbit.lms.session;

import com.firstbit.lms.batch.BatchRepository;
import com.firstbit.lms.session.dto.SessionCreateDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

  private final SessionRepository sessions;
  private final BatchRepository batches;

  public SessionController(SessionRepository sessions, BatchRepository batches) { this.sessions = sessions; this.batches = batches; }

  @PostMapping
  public ResponseEntity<Session> create(@RequestBody SessionCreateDto dto){
    Session s = new Session();
    s.setTitle(dto.getTitle());
    if (dto.getBatchId()!=null) batches.findById(dto.getBatchId()).ifPresent(s::setBatch);
    if (dto.getStartAt()!=null && !dto.getStartAt().isBlank()) s.setStartAt(Instant.parse(dto.getStartAt()));
    if (dto.getEndAt()!=null && !dto.getEndAt().isBlank()) s.setEndAt(Instant.parse(dto.getEndAt()));
    s.setMeetingLink(dto.getMeetingLink());
    return ResponseEntity.ok(sessions.save(s));
  }

  @GetMapping
  public List<Session> list(@RequestParam Long batchId){ return sessions.findByBatchId(batchId); }
}
