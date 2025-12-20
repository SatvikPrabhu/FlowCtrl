package com.proj.FlowCtrl.controller;

import com.proj.FlowCtrl.domain.dto.Taskdto;
import com.proj.FlowCtrl.domain.entity.Task;
import com.proj.FlowCtrl.mapper.TaskMapper;
import com.proj.FlowCtrl.service.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping(path = "/workflows/{workflow_id}/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    @GetMapping
    public List<Taskdto> listTasks(@PathVariable("workflow_id")UUID workflow_Id){
        return taskService.listTasks(workflow_Id)
                .stream()
                .map(taskMapper::toDto)
                .toList();
    }

    @PostMapping
    public Taskdto createTask(@PathVariable("workflow_id") UUID workflow_id,
                           @RequestBody Taskdto taskdto){
        Task createdTask = taskService.createTask(workflow_id, taskMapper.fromDto(taskdto));
        return taskMapper.toDto(createdTask);
    }

    @DeleteMapping("/{task_id}")
    public void deleteTask(@PathVariable("workflow_id") UUID workflow_id,
                           @PathVariable("task_id") UUID task_id){
        taskService.deleteTask(workflow_id, task_id);
    }
}
