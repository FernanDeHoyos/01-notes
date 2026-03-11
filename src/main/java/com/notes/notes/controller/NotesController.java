package com.notes.notes.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.notes.notes.entity.Notes;
import com.notes.notes.services.NotesService;

@RestController // Anotación para indicar que esta clase es un controlador REST
@RequestMapping("/api/notes") // Anotación para mapear las solicitudes HTTP a esta ruta base
public class NotesController {
    
public final NotesService notesService; // Inyección del servicio de notas para manejar la lógica de negocio

    // Constructor para inyectar el servicio de notas
    public NotesController(NotesService notesService) {
        this.notesService = notesService;
    }

    // Método para manejar la creación de una nueva nota
    @PostMapping("/create-note") // Anotación para mapear las solicitudes POST a este método
    public Notes createNote(@RequestBody Notes note) { // Recibe un objeto Notes en el cuerpo de la solicitud
        return notesService.createNote(note); // Llama al servicio para crear la nota y devuelve la nota creada
    }

    // Método para manejar la obtención de todas las notas
    @GetMapping("/get-notes")
    public List<Notes> getNotes(){
        return notesService.getNotes();
    }

    // Método para manejar la obtención de una nota por su ID
    // El ID se pasa como parte de la URL, y el método devuelve la nota 
    // correspondiente o lanza una excepción si no se encuentra
    @GetMapping("/get-note/{id}")
    public Notes getNoteById(@PathVariable String id){
        return notesService.getNoteById(id);
    }

    // Método para manejar la actualización de una nota existente
    // El ID de la nota a actualizar se pasa como parte de la URL, 
    // y los datos actualizados se reciben en el cuerpo de la solicitud
    @PostMapping("/update-note/{id}")
    public Notes updateNote(@PathVariable String id, @RequestBody Notes note){
        return notesService.updateNote(id, note);
    }

    // Método para manejar la eliminación de una nota por su ID
    // El ID de la nota a eliminar se pasa como parte de la URL, 
    // y el método devuelve la nota eliminada o lanza una excepción si no se encuentra
    @PostMapping("/delete-note/{id}")
    public Notes deleteNote(@PathVariable String id){
        return notesService.deleteNote(id);
    }
}
