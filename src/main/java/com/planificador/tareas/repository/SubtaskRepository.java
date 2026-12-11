package com.planificador.tareas.repository;

import java.util.List;
import com.planificador.tareas.entity.Subtask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubtaskRepository extends JpaRepository<Subtask, Long>{
    List<Subtask> findByTask_IdOrderByPositionAscIdAsc(Long taskId);
}
