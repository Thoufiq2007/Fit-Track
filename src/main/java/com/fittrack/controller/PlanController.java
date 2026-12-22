package com.fittrack.controller;
import com.fittrack.entity.Plan;
import com.fittrack.repository.PlanRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController @RequestMapping("/api/plans")
public class PlanController {
  private final PlanRepository repo;
  public PlanController(PlanRepository repo) { this.repo = repo; }

  @GetMapping public List<Plan> all() { return repo.findAll(); }
  @GetMapping("/{id}") public Plan one(@PathVariable Long id) {
    return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Plan not found"));
  }
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public Plan add(@Valid @RequestBody Plan body) { body.id = null; return repo.save(body); }
  @PutMapping("/{id}") public Plan update(@PathVariable Long id, @Valid @RequestBody Plan body) {
    one(id); body.id = id; return repo.save(body);
  }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id) {
    repo.delete(one(id));
  }
}
