package com.proj.FlowCtrl.repository;

import com.proj.FlowCtrl.domain.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TaskRepository extends JpaRepository<UUID, Task> {

}
