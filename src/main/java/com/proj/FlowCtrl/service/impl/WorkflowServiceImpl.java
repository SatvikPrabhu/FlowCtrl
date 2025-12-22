package com.proj.FlowCtrl.service.impl;

import com.proj.FlowCtrl.domain.entity.Workflow;
import com.proj.FlowCtrl.domain.entity.WorkflowStatus;
import com.proj.FlowCtrl.mapper.WorkflowMapper;
import com.proj.FlowCtrl.repository.WorkflowRepository;
import com.proj.FlowCtrl.service.WorkflowService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@Service
public class WorkflowServiceImpl implements WorkflowService {

    private final WorkflowRepository workflowRepository;
    private final WorkflowMapper workflowMapper;


    @Override
    public List<Workflow> listWorkflows() {
        return workflowRepository.findAll();
    }

    @Override
    public Workflow createWorkflow(Workflow workflow) {
        if (workflow.getId() != null) {
            throw new IllegalArgumentException("Workflow already has an Id");
        }

        if (workflow.getTitle() == null || workflow.getTitle().isBlank()) {
            throw new IllegalArgumentException("Workflow MUST have a Title");
        }

        LocalDateTime now = LocalDateTime.now();
        workflow.setTasks(new ArrayList<>());
        workflow.setCreatedAt(now);
        workflow.setUpdatedAt(now);

        workflow.setWorkflowStatus(WorkflowStatus.PENDING);

        return workflowRepository.save(workflow);
    }


    @Override
    public Optional<Workflow> getWorkflow(UUID workflowId) {
        return workflowRepository.findById(workflowId);
    }

    @Transactional
    @Override
    public void deleteWorkflow(UUID workflowId) {

        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new IllegalArgumentException("Workflow not found"));

        workflowRepository.delete(workflow);
    }

}
