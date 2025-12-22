package com.proj.FlowCtrl.mapper;

import com.proj.FlowCtrl.domain.dto.Taskdto;
import com.proj.FlowCtrl.domain.dto.Workflowdto;
import com.proj.FlowCtrl.domain.entity.Workflow;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@AllArgsConstructor
@Component
public class WorkflowMapperImpl implements WorkflowMapper{

    private final TaskMapper taskMapper;

    @Override
    public Workflow fromDto(Workflowdto workflowdto) {
        return new Workflow(
                workflowdto.id(),
                workflowdto.title(),
                workflowdto.description(),
                workflowdto.workflowStatus(),
                Optional.ofNullable(workflowdto.tasks())
                        .map(tasks ->
                                tasks.stream().map(taskMapper::fromDto)
                                        .toList())
                        .orElse(null),
                null,
                null

        );
    }

    @Override
    public Workflowdto toDto(Workflow workflow) {
        return new Workflowdto(
                workflow.getId(),
                workflow.getTitle(),
                workflow.getDescription(),
                Optional.ofNullable(workflow.getTasks())
                        .map(tasks ->
                                tasks.stream().map(taskMapper::toDto).toList())
                        .orElse(null),
                workflow.getWorkflowStatus()
        );
    }
}
