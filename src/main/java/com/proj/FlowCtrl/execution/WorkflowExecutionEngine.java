package com.proj.FlowCtrl.execution;

import com.proj.FlowCtrl.domain.entity.Task;
import com.proj.FlowCtrl.domain.entity.Workflow;
import com.proj.FlowCtrl.domain.entity.TaskStatus;
import com.proj.FlowCtrl.domain.entity.WorkflowStatus;
import com.proj.FlowCtrl.repository.TaskRepository;
import com.proj.FlowCtrl.repository.WorkflowRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class WorkflowExecutionEngine {

    private final WorkflowRepository workflowRepository;
    private final TaskRepository taskRepository;
    private final TaskExecutorFactory executorFactory;

    public WorkflowExecutionEngine(WorkflowRepository workflowRepository,
                                   TaskRepository taskRepository,
                                   TaskExecutorFactory executorFactory) {
        this.workflowRepository = workflowRepository;
        this.taskRepository = taskRepository;
        this.executorFactory = executorFactory;
    }

    @Transactional
    public void executeWorkflow(UUID workflowId) {
        Workflow workflow = workflowRepository.findById(workflowId)
                .orElseThrow(() -> new IllegalArgumentException("Workflow not found"));

        workflow.setWorkflowStatus(WorkflowStatus.RUNNING);
        workflowRepository.save(workflow);

        List<Task> tasks = workflow.getTasks()
                .stream()
                .sorted(Comparator.comparingInt(Task::getTaskOrder))
                .toList();

        try {
            for (Task task : tasks) {
                executeTask(task);
            }
            workflow.setWorkflowStatus(WorkflowStatus.COMPLETED);
        } catch (Exception e) {
            workflow.setWorkflowStatus(WorkflowStatus.FAILED);
        }

        workflowRepository.save(workflow);
    }

    private void executeTask(Task task) throws Exception {
        task.setTaskStatus(TaskStatus.RUNNING);
        taskRepository.save(task);

        TaskExecutor executor = executorFactory.getExecutor(task.getTasktype());
        executor.execute(task);

        task.setTaskStatus(TaskStatus.COMPLETED);
        taskRepository.save(task);
    }
}
