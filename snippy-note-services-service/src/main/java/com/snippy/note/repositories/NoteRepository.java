package com.snippy.note.repositories;

import com.snippy.common.interfaces.BaseRepository;
import com.snippy.note.model.Note;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends BaseRepository<Note, Long> {

//    // Find active notes by user
//    @Query("SELECT n FROM Note n WHERE n.userId = :userId AND n.isDeleted = false ORDER BY n.updatedAt DESC")
//    List<Note> findActiveNotesByUserId(@Param("userId") String userId);
//
//    // Find active notes by user with pagination
//    @Query("SELECT n FROM Note n WHERE n.userId = :userId AND n.isDeleted = false ORDER BY n.updatedAt DESC")
//    Page<Note> findActiveNotesByUserId(@Param("userId") String userId, Pageable pageable);
//
//    // Find active note by ID and user
//    @Query("SELECT n FROM Note n WHERE n.id = :id AND n.userId = :userId AND n.isDeleted = false")
//    Optional<Note> findActiveNoteByIdAndUserId(@Param("id") Long id, @Param("userId") String userId);
//
//    // Search notes by title or content
//    @Query("SELECT n FROM Note n WHERE n.userId = :userId AND n.isDeleted = false AND " +
//           "(LOWER(n.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
//           "LOWER(n.content) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) " +
//           "ORDER BY n.updatedAt DESC")
//    List<Note> searchActiveNotesByUserId(@Param("userId") String userId, @Param("searchTerm") String searchTerm);
//
//    // Search notes with pagination
//    @Query("SELECT n FROM Note n WHERE n.userId = :userId AND n.isDeleted = false AND " +
//           "(LOWER(n.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
//           "LOWER(n.content) LIKE LOWER(CONCAT('%', :searchTerm, '%'))) " +
//           "ORDER BY n.updatedAt DESC")
//    Page<Note> searchActiveNotesByUserId(@Param("userId") String userId, @Param("searchTerm") String searchTerm, Pageable pageable);
//
//    // Find notes created after a specific date
//    @Query("SELECT n FROM Note n WHERE n.userId = :userId AND n.isDeleted = false AND n.createdAt >= :fromDate ORDER BY n.createdAt DESC")
//    List<Note> findActiveNotesByUserIdAfterDate(@Param("userId") String userId, @Param("fromDate") LocalDateTime fromDate);
//
//    // Find notes updated after a specific date
//    @Query("SELECT n FROM Note n WHERE n.userId = :userId AND n.isDeleted = false AND n.updatedAt >= :fromDate ORDER BY n.updatedAt DESC")
//    List<Note> findActiveNotesByUserIdUpdatedAfter(@Param("userId") String userId, @Param("fromDate") LocalDateTime fromDate);
//
//    // Count active notes by user
//    @Query("SELECT COUNT(n) FROM Note n WHERE n.userId = :userId AND n.isDeleted = false")
//    long countActiveNotesByUserId(@Param("userId") String userId);
//
//    // Find recently updated notes
//    @Query("SELECT n FROM Note n WHERE n.userId = :userId AND n.isDeleted = false AND n.updatedAt >= :since ORDER BY n.updatedAt DESC")
//    List<Note> findRecentlyUpdatedNotes(@Param("userId") String userId, @Param("since") LocalDateTime since);
//
//    // Soft delete note
//    @Query("UPDATE Note n SET n.isDeleted = true, n.updatedAt = :updatedAt WHERE n.id = :id AND n.userId = :userId")
//    int softDeleteNoteByIdAndUserId(@Param("id") Long id, @Param("userId") String userId, @Param("updatedAt") LocalDateTime updatedAt);
//
//    // Restore soft deleted note
//    @Query("UPDATE Note n SET n.isDeleted = false, n.updatedAt = :updatedAt WHERE n.id = :id AND n.userId = :userId")
//    int restoreNoteByIdAndUserId(@Param("id") Long id, @Param("userId") String userId, @Param("updatedAt") LocalDateTime updatedAt);
//
//    // Find all notes (including deleted) for admin purposes
//    @Query("SELECT n FROM Note n WHERE n.userId = :userId ORDER BY n.updatedAt DESC")
//    List<Note> findAllNotesByUserId(@Param("userId") String userId);
//
//    // Check if note exists and is active
//    @Query("SELECT CASE WHEN COUNT(n) > 0 THEN true ELSE false END FROM Note n WHERE n.id = :id AND n.userId = :userId AND n.isDeleted = false")
//    boolean existsActiveNoteByIdAndUserId(@Param("id") Long id, @Param("userId") String userId);
}
