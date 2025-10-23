package com.cloudnotes.cloud_notes.repository;

import com.cloudnotes.cloud_notes.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
}
