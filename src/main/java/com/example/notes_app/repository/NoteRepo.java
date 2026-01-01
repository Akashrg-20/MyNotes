package com.example.notes_app.repository;

import com.example.notes_app.entity.Note;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface NoteRepo extends JpaRepository<Note,Long> {

    List<Note>findByTitleContainingIgnoreCase(String title);

    List<Note> findByDateContaining(String date);

    List<Note> findByDateBetween(String start,String end);

}
