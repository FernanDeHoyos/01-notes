package com.notes.notes.repos;


import org.springframework.data.jpa.repository.JpaRepository;

import com.notes.notes.entity.Notes;

public interface NotesRepo extends JpaRepository<Notes, String> {

}