package com.example.taskmanager.repositories;

import com.example.taskmanager.entities.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TaskRepository extends JpaRepository<Task, Long> {

    boolean existsByNameOrDescription(String name, String description);

    @Query("SELECT COUNT(t) > 0 FROM Task t " +
            "WHERE (t.name = :name OR t.description = :description) AND t.id <> :id")
    boolean existsDuplicateExcludingId(@Param("name") String name,
                                       @Param("description") String description,
                                       @Param("id") Long id);

    @Override
    @EntityGraph(attributePaths = {"responsible", "creator"})
    Page<Task> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"responsible", "creator"})
    Page<Task> findByNameContainingIgnoreCase(String name, Pageable pageable);

    @EntityGraph(attributePaths = {"responsible", "creator"})
    Page<Task> findByResponsibleId(Long responsibleId, Pageable pageable);
}
