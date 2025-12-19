package com.proj.FlowCtrl.repository;

import com.proj.FlowCtrl.domain.entity.Workflow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkflowRepository extends JpaRepository<UUID, Workflow> {
}
