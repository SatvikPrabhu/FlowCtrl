package com.proj.FlowCtrl.execution;

import com.proj.FlowCtrl.domain.entity.TaskType;
import com.proj.FlowCtrl.execution.executors.FileExportTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class TaskExecutorFactory {

    private final Map<TaskType, TaskExecutor> executorMap;

    public TaskExecutorFactory(FileExportTaskExecutor fileExportTaskExecutor) {
        this.executorMap = Map.of(TaskType.FILE_EXPORT, fileExportTaskExecutor);
    }

    public TaskExecutor getExecutor(TaskType type) {
        TaskExecutor executor = executorMap.get(type);
        if (executor == null) {
            throw new IllegalArgumentException("No executor for task type: " + type);
        }
        return executor;
    }
}
