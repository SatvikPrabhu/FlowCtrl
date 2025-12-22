package com.proj.FlowCtrl.mapper;

import com.proj.FlowCtrl.domain.dto.Taskdto;
import com.proj.FlowCtrl.domain.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper{

    @Override
    public Task fromDto(Taskdto taskdto) {
        return new Task(
                taskdto.id(),
                taskdto.title(),
                taskdto.taskType(),
                taskdto.taskStatus(),
                taskdto.taskOrder(),
                taskdto.payload()
        );
    }

    @Override
    public Taskdto toDto(Task task) {
        return new Taskdto(
                task.getId(),
                task.getTitle(),
                task.getTasktype(),
                task.getTaskStatus(),
                task.getTaskOrder(),
                task.getPayload()
        );
    }
}
