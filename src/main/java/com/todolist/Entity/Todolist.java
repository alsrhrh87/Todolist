package com.todolist.Entity;

/**
 * Mapping
 * @param id
 * @param title
 * @param description
 * @param is_Completed
 * @param created_at
 * @param updated_at
 */
public record Todolist(
        Integer id,
        String title,
        String description,
        Boolean is_Completed,
        String created_at,
        String updated_at
) {
}
