package com.proj.FlowCtrl.service.impl;

import com.proj.FlowCtrl.domain.entity.Task;
import com.proj.FlowCtrl.domain.entity.TaskStatus;
import com.proj.FlowCtrl.domain.entity.TaskType;
import com.proj.FlowCtrl.domain.entity.Workflow;
import com.proj.FlowCtrl.repository.TaskRepository;
import com.proj.FlowCtrl.repository.WorkflowRepository;
import com.proj.FlowCtrl.service.TaskService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final WorkflowRepository workflowRepository;

    @Override
    public List<Task> listTasks(UUID workflow_id) {

        return taskRepository.findByWorkflowid(workflow_id);
    }

    @Transactional
    @Override
    public Task createTask(UUID workflowId, Task task) {

        if (task.getId() != null) {
            throw new IllegalArgumentException("Task already has an Id");
        }

        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task does not have a title");
        }

        if (task.getTasktype() == null) {
            throw new IllegalArgumentException("TaskType is necessary");
        }

        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new IllegalArgumentException("Workflow not found"));

        task.setWorkflow(workflow);
        task.setTaskStatus(TaskStatus.INPROGRESS);
        task.setTaskOrder(workflow.getTasks().size() + 1);

        workflow.getTasks().add(task);

        return taskRepository.save(task);
    }

    @Transactional
    @Override
    public void deleteTask(UUID workflowId, UUID taskId) {

        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new IllegalArgumentException("Workflow not found"));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));

        if (!task.getWorkflow().getId().equals(workflowId)) {
            throw new IllegalArgumentException("Task does not belong to this workflow");
        }

        workflow.getTasks().remove(task);

        int order = 1;
        for (Task t : workflow.getTasks()) {
            t.setTaskOrder(order++);
        }
    }


}
