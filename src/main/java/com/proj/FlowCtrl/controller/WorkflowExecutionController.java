package com.proj.FlowCtrl.controller;

import com.proj.FlowCtrl.service.WorkflowExecutionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/workflows")
public class WorkflowExecutionController {

    private final WorkflowExecutionService executionService;

    public WorkflowExecutionController(WorkflowExecutionService executionService) {
        this.executionService = executionService;
    }

    // Trigger workflow execution
    @PostMapping("/{workflowId}/execute")
    public ResponseEntity<Void> executeWorkflow(@PathVariable UUID workflowId) {
        executionService.triggerWorkflow(workflowId);
        return ResponseEntity.accepted().build();
    }
}
