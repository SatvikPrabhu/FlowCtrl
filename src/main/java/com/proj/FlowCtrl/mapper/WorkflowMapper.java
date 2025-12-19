package com.proj.FlowCtrl.mapper;

import com.proj.FlowCtrl.domain.dto.Workflowdto;
import com.proj.FlowCtrl.domain.entity.Workflow;

public interface WorkflowMapper {

    Workflow fromDto(Workflowdto workflowdto);

    Workflowdto toDto(Workflow workflow);
}
