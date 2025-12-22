package com.proj.FlowCtrl.domain.dto;

import com.proj.FlowCtrl.domain.entity.TaskStatus;
import com.proj.FlowCtrl.domain.entity.TaskType;

import java.util.UUID;

public record Taskdto(
        UUID id,
        String title,
        TaskType taskType,
        TaskStatus taskStatus,
        Integer taskOrder,
        String payload
) {

}
