package com.proj.FlowCtrl.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "TaskType", nullable = false)
    private TaskType tasktype;

    @Column(name = "TaskStatus", nullable = false)
    private TaskStatus taskStatus;

    @Column(name = "taskOrder", nullable = false)
    private Integer taskOrder;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workflow_id", nullable = false)
    private Workflow workflow;

    @Column(columnDefinition = "TEXT")
    private String payload;


    public Task(UUID id, String title, TaskType taskType, TaskStatus taskStatus, Integer integer, String payload) {
    }
}
