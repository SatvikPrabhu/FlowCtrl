package com.proj.FlowCtrl.service.impl;

import com.proj.FlowCtrl.execution.WorkflowExecutionEngine;
import com.proj.FlowCtrl.service.WorkflowExecutionService;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class WorkflowExecutionServiceImpl implements WorkflowExecutionService {

    private final WorkflowExecutionEngine executionEngine;

    public WorkflowExecutionServiceImpl(WorkflowExecutionEngine executionEngine) {
        this.executionEngine = executionEngine;
    }

    @Async
    @Override
    public void triggerWorkflow(UUID workflowId) {
        executionEngine.executeWorkflow(workflowId);
    }
}
