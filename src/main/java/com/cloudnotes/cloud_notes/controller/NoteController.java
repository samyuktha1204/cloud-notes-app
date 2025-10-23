package com.cloudnotes.cloud_notes.controller;

import com.cloudnotes.cloud_notes.model.Note;
import com.cloudnotes.cloud_notes.repository.NoteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
@CrossOrigin(origins = "*") // allow frontend access
public class NoteController {

    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @GetMapping
    public List<Note> getNotes() {
        return noteRepository.findAll();
    }

    @PostMapping
    public Note addNote(@RequestBody Note note) {
        return noteRepository.save(note);
    }

    @PutMapping("/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody Note note) {
        return noteRepository.findById(id).map(existing -> {
            existing.setTitle(note.getTitle());
            existing.setContent(note.getContent());
            return noteRepository.save(existing);
        }).orElseGet(() -> noteRepository.save(note));
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteRepository.deleteById(id);
    }
}
