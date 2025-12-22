package com.proj.FlowCtrl.repository;

import com.proj.FlowCtrl.domain.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findByWorkflow_Id(UUID workflowId);

    void deleteByWorkflow_IdAndId(UUID workflowId, UUID taskId);
}
