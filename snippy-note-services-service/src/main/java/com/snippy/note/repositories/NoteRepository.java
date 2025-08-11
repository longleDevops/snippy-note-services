package com.snippy.note.repositories;

import com.snippy.note.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    @Modifying
    @Transactional
    @Query("delete from Note n where n.id = :id")
    int deleteNoteByIdReturnCount(@Param("id") Long id);
}
