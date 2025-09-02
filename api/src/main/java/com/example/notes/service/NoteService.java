package com.example.notes.service;

import com.example.notes.dto.NoteCreateReq;
import com.example.notes.dto.NoteRes;
import com.example.notes.dto.NoteUpdateReq;
import com.example.notes.model.Note;
import com.example.notes.repo.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class NoteService {

  private final NoteRepository repo;

  public Page<NoteRes> list(String query, Pageable pageable) {
    Specification<Note> spec = (root, cq, cb) -> {
      if (query == null || query.isBlank()) return cb.conjunction();
      String like = "%" + query.toLowerCase() + "%";
      return cb.or(
          cb.like(cb.lower(root.get("title")), like),
          cb.like(cb.lower(root.get("content")), like)
      );
    };
    return repo.findAll(spec, pageable).map(this::toRes);
  }

  public NoteRes get(Long id) {
    Note n = repo.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    return toRes(n);
  }

  public NoteRes create(NoteCreateReq req) {
    Note n = new Note();
    n.setTitle(req.title());
    n.setContent(req.content());
    return toRes(repo.save(n));
  }

  public NoteRes patch(Long id, NoteUpdateReq req) {
    Note n = repo.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

    if (req.title() != null) n.setTitle(req.title());
    if (req.content() != null) n.setContent(req.content());

    return toRes(repo.save(n));
  }

  public void delete(Long id) {
    if (!repo.existsById(id)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
    repo.deleteById(id);
  }

  private NoteRes toRes(Note n) {
    return new NoteRes(
        n.getId(),
        n.getTitle(),
        n.getContent(),
        n.getCreatedAt(),
        n.getUpdatedAt()
    );
  }
}
