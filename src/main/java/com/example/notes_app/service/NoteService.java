package com.example.notes_app.service;

import com.example.notes_app.entity.Note;
import com.example.notes_app.exception.NoteNotFoundException;
import com.example.notes_app.repository.NoteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    @Autowired
    private NoteRepo noteRepo;

    public void saveNote(Note note) {
        noteRepo.save(note);
    }

    //
    public List<Note> getByTitle(String title) throws NoteNotFoundException {
        return Optional.ofNullable(noteRepo.findByTitleContainingIgnoreCase(title))
                .orElseThrow(()->new NoteNotFoundException("Note with name "+title+" not found"));
    }


    //
    public List<Note> getNotes(){
       return noteRepo.findAll().reversed();
    }


    //
    public List<Note> getRecentNotes(){
       return noteRepo.findAll().reversed().stream().limit(8).toList();
    }


    //
    public Note getNote(Long id) throws Exception {
        return noteRepo.findById(id).orElseThrow(Exception::new);
    }

    //
    public List<Note> getTodayNotes(String date)throws NoteNotFoundException {
        return Optional.of(noteRepo.findByDateContaining(date)).orElseThrow(()->new NoteNotFoundException("Note not found"));
    }

    //
    public List<Note> getNotesInRange(String start, String end) {
        return noteRepo.findByDateBetween(start,end);
    }


    //
    public void deleteById(Long id) {
        noteRepo.deleteById(id);
    }


}
