package com.proj.FlowCtrl.service;

import com.proj.FlowCtrl.domain.entity.Workflow;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WorkflowService {

    List<Workflow> listWorkflows();

    Workflow createWorkflow(Workflow workflow);

    Optional<Workflow> getWorkflow(UUID workflowId);

    void deleteWorkflow(UUID workflowId);
}
