package com.notes.notes.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.notes.notes.entity.Notes;
import com.notes.notes.repos.NotesRepo;

@Service
public class NotesService {
    
    // Inyectamos el repositorio de notas para interactuar con la base de datos
    private final NotesRepo notesRepo;

    // Constructor para inyectar el repositorio
    public NotesService(NotesRepo notesRepo) {
        this.notesRepo = notesRepo;
    }

    // Método para crear una nueva nota
    // Recibe un objeto Notes y lo guarda en la base de datos, devolviendo la nota guardada
    public Notes createNote(Notes note) { 
        return notesRepo.save(note);
    }

    // Metodo para obtener una lista de las notas
    public List<Notes> getNotes(){
        return notesRepo.findAll();
    }

    // Método para obtener una nota por su ID
    // Recibe un ID como parámetro y devuelve la nota correspondiente, o lanza una excepción si no se encuentra
    public Notes getNoteById(String id){
        return notesRepo.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
    }

    // Método para actualizar una nota existente
    // Recibe un ID y un objeto Notes con los datos actualizados, 
    // busca la nota existente, actualiza sus campos y la guarda de nuevo en la base de datos
    public Notes updateNote(String id, Notes note){
        Notes existNote = notesRepo.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
        existNote.setTitle(note.getTitle());
        existNote.setContent(note.getContent());
        return notesRepo.save(existNote);
    }

    // Método para eliminar una nota por su ID
    // Recibe un ID, busca la nota correspondiente, la elimina de la base de datos y devuelve la nota eliminada
    public Notes deleteNote(String id){
        Notes existNote = notesRepo.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
        notesRepo.delete(existNote);
        return existNote;
    }
    
    
    

}
