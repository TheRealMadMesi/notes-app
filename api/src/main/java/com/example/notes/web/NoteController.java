package com.example.notes.web;

import com.example.notes.dto.NoteCreateReq;
import com.example.notes.dto.NoteRes;
import com.example.notes.dto.NoteUpdateReq;
import com.example.notes.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

  private final NoteService service;

  @GetMapping
  public Page<NoteRes> list(@RequestParam Optional<String> query, Pageable pageable) {
    return service.list(query.orElse(null), pageable);
  }

  @GetMapping("/{id}")
  public NoteRes get(@PathVariable Long id) {
    return service.get(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public NoteRes create(@Valid @RequestBody NoteCreateReq req) {
    return service.create(req);
  }

  @PatchMapping("/{id}")
  public NoteRes patch(@PathVariable Long id, @RequestBody NoteUpdateReq req) {
    return service.patch(id, req);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    service.delete(id);
  }
}
