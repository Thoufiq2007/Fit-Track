package com.fittrack.controller;
import com.fittrack.entity.Trainer;
import com.fittrack.repository.TrainerRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController @RequestMapping("/api/trainers")
public class TrainerController {
  private final TrainerRepository repo;
  public TrainerController(TrainerRepository repo) { this.repo = repo; }

  @GetMapping public List<Trainer> all() { return repo.findAll(); }
  @GetMapping("/{id}") public Trainer one(@PathVariable Long id) {
    return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trainer not found"));
  }
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public Trainer add(@Valid @RequestBody Trainer body) { body.id = null; return repo.save(body); }
  @PutMapping("/{id}") public Trainer update(@PathVariable Long id, @Valid @RequestBody Trainer body) {
    one(id); body.id = id; return repo.save(body);
  }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id) {
    Trainer t = one(id); t.status = "INACTIVE"; repo.save(t);
  }
}
