package com.proj.FlowCtrl.service;

import java.util.UUID;

public interface WorkflowExecutionService {
    void triggerWorkflow(UUID workflowId);
}
