package com.proj.FlowCtrl.controller;

import com.proj.FlowCtrl.domain.dto.Workflowdto;
import com.proj.FlowCtrl.domain.entity.Workflow;
import com.proj.FlowCtrl.mapper.TaskMapper;
import com.proj.FlowCtrl.mapper.WorkflowMapper;
import com.proj.FlowCtrl.service.WorkflowService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping(path = "/workflows")
public class WorkflowController {

    private final WorkflowService workflowService;
    private final WorkflowMapper workflowMapper;
    private final TaskMapper taskMapper;

    @GetMapping
    public List<Workflowdto> listWorkflows(){
        return workflowService.listWorkflows()
                .stream()
                .map(workflowMapper::toDto)
                .toList();
    }

    @PostMapping
    public Workflowdto createWorkflow(@RequestBody Workflowdto workflowdto){
        Workflow createdWorkflow = workflowService.createWorkflow(
                workflowMapper.fromDto(workflowdto)
        );
        return workflowMapper.toDto(createdWorkflow);
    }

    @GetMapping("/{workflow_id}")
    public Workflowdto getWorkflow(@PathVariable("workflow_id") UUID workflowId) {

        Workflow workflow = workflowService.getWorkflow(workflowId)
                .orElseThrow(() -> new IllegalArgumentException("Workflow not found"));

        return workflowMapper.toDto(workflow);
    }

    @DeleteMapping("/{workflow_id}")
    public void deleteWorkflow(@PathVariable ("workflow_id") UUID workflow_id){
        workflowService.deleteWorkflow(workflow_id);
    }



}
