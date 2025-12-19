package com.proj.FlowCtrl.mapper;

import com.proj.FlowCtrl.domain.dto.Taskdto;
import com.proj.FlowCtrl.domain.entity.Task;

public interface TaskMapper {

    Task fromDto(Taskdto taskdto);

    Taskdto toDto(Task task);
}
