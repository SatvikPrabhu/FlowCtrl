package com.proj.FlowCtrl.execution;

import com.proj.FlowCtrl.domain.entity.Task;

public interface TaskExecutor {
    void execute(Task task) throws Exception;
}
