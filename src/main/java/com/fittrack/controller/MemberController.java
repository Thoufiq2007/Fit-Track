package com.fittrack.controller;
import com.fittrack.entity.Member;
import com.fittrack.repository.MemberRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController @RequestMapping("/api/members")
public class MemberController {
  private final MemberRepository repo;
  public MemberController(MemberRepository repo) { this.repo = repo; }

  @GetMapping public List<Member> all() { return repo.findAll(); }
  @GetMapping("/{id}") public Member one(@PathVariable Long id) {
    return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found"));
  }
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public Member add(@Valid @RequestBody Member body) { body.id = null; return repo.save(body); }
  @PutMapping("/{id}") public Member update(@PathVariable Long id, @Valid @RequestBody Member body) {
    one(id); body.id = id; return repo.save(body);
  }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id) {
    Member m = one(id); m.status = "INACTIVE"; repo.save(m);
  }
}
