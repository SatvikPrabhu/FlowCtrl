package com.proj.FlowCtrl.service;

import com.proj.FlowCtrl.domain.dto.Taskdto;
import com.proj.FlowCtrl.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    List<Task> listTasks(UUID workflow_id);

    Task createTask(UUID workflow_id, Task task);

    void deleteTask(UUID workflow_id, UUID task_id);
}
