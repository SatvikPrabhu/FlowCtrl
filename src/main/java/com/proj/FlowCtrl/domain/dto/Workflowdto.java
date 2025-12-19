package com.proj.FlowCtrl.domain.dto;

import java.util.List;
import java.util.UUID;

public record Workflowdto(
        UUID id,
        String title,
        String description,
        List<Taskdto> tasks

) {
}
