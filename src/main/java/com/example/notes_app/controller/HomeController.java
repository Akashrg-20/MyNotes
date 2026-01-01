package com.example.notes_app.controller;

import com.example.notes_app.entity.Note;
import com.example.notes_app.exception.NoteNotFoundException;
import com.example.notes_app.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private NoteService noteService;

    // INDEX

    @GetMapping({"","/","/home"})
    public String showIndexPage(Model model) {
        List<Note> recentNotes = noteService.getRecentNotes();
        model.addAttribute("title","Home");
        model.addAttribute("headline","Recent Notes");
        if (!recentNotes.isEmpty()){
            model.addAttribute("notes",recentNotes);
        }else{
            model.addAttribute("message","Not notes available");
        }
        return "index";
    }


    // CREATE NEW NOTE

    @GetMapping({"/new-note"})
    public String showNewNotePage(Model model){
        model.addAttribute("title","New Note");
        model.addAttribute("note",new Note());
        return "new_note";
    }



    //  SAVE NEW NOTE

    @PostMapping("/save-note")
    public String saveNote(@ModelAttribute Note note,Model model){
        noteService.saveNote(note);
        return "redirect:/new-note";
    }


    // SEARCH NOTE

    @GetMapping("/search")
    public String showSearchedNote(Model model,@RequestParam String title) throws NoteNotFoundException {
        List<Note> byTitle = noteService.getByTitle(title);
        if (!byTitle.isEmpty()){
            model.addAttribute("notes",byTitle);
        }else{
            model.addAttribute("message","Not found");
        }
        return "searchedNote";
    }



    // VIEW ALL NOTE

    @GetMapping("/view-notes")
    public String showViewAllPage(Model model){
        model.addAttribute("notes", noteService.getNotes());
        return "view_notes";
    }


    // VIEW SPECIFIC NOTE

    @GetMapping("/view-note/{id}")
    public String onTapNotePage(@PathVariable Long id,Model model) throws Exception {
        model.addAttribute("title","Edit Note");
        model.addAttribute("btnName","Update");
        model.addAttribute("note",noteService.getNote(id));
        return "new_note";
    }


    @GetMapping("/notes")
    public String showNotesOf(Model model,@RequestParam(required = true,defaultValue = "recent") String keyword) throws Exception {

        List<Note> notes=null;
        LocalDate today = LocalDate.now();

        switch (keyword) {
            case "recent" ->{
                notes = noteService.getRecentNotes();
                model.addAttribute("headline","Recent Notes");
            }

            case "today" -> {
                notes = noteService.getTodayNotes(String.valueOf(today));
                model.addAttribute("headline","Today's Notes");
            }
            case "this-week" -> {
                LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);
                LocalDate endOfWeek = today.with(DayOfWeek.SUNDAY);
                notes = noteService.getNotesInRange(String.valueOf(startOfWeek), String.valueOf(endOfWeek));
                model.addAttribute("headline","This Week Notes");
            }
            case "this-month" -> {
                LocalDate startOfMonth = today.withDayOfMonth(1);
                LocalDate endOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());
                notes = noteService.getNotesInRange(String.valueOf(startOfMonth), String.valueOf(endOfMonth));
                model.addAttribute("headline","This Month Notes");
            }
        }

        if (!notes.isEmpty()) {
            model.addAttribute("notes", notes);
        } else {
            model.addAttribute("message", "No Notes Available");
        }

        return "index";
    }


    // DELETE NOTE BY ID

    @GetMapping("/delete/{id}")
    public String deleteNoteById(@PathVariable Long id){
        noteService.deleteById(id);
        return "redirect:/view-notes";
    }



}



