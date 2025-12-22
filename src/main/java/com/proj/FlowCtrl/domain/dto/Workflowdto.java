package com.proj.FlowCtrl.domain.dto;

import com.proj.FlowCtrl.domain.entity.WorkflowStatus;

import java.util.List;
import java.util.UUID;

public record Workflowdto(
        UUID id,
        String title,
        String description,
        List<Taskdto> tasks,
        WorkflowStatus workflowStatus

) {
}
