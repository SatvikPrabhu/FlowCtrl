package com.proj.FlowCtrl.execution.executors;

import com.proj.FlowCtrl.domain.entity.Task;
import com.proj.FlowCtrl.execution.TaskExecutor;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;

@Component
public class FileExportTaskExecutor implements TaskExecutor {

    private static final String BASE_DIR = "/tmp/flowctrl/exports/";

    @Override
    public void execute(Task task) throws Exception {
        File dir = new File(BASE_DIR);
        if (!dir.exists()) dir.mkdirs();

        String fileName = "workflow_" + task.getWorkflow().getId() +
                "_task_" + task.getId() +
                ".csv";

        try (FileWriter writer = new FileWriter(BASE_DIR + fileName)) {
            writer.write("Workflow ID,Task ID,Task Title,Payload,Execution Time\n");
            writer.write(task.getWorkflow().getId() + "," +
                    task.getId() + "," +
                    task.getTitle() + "," +
                    task.getPayload() + "," +
                    LocalDateTime.now() + "\n");
        }
    }
}
