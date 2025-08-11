package com.ali.TodoApplication.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TodosDTO {
    private Long Id;
    private String task;
    private boolean isPending;
    private LocalDateTime createdAt;
}
