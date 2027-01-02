package com.todolist.repository;

import com.todolist.Entity.Todolist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.DataClassRowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

@Repository
public class TodolistRepository {
    private final JdbcClient jdbcClient;

    @Autowired
    public TodolistRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    /**
     * 全てのTodoリストを取得
     * @return
     */
    public List<Todolist> searchAllTodolist() {
        List<Todolist> allTodolist = jdbcClient.sql("""
                SELECT
                    id,
                    title,
                    description,
                    is_Completed,
                    created_at,
                    updated_at
                FROM
                    todo
                ORDER BY
                    id ASC                             
                """)
                .query(new DataClassRowMapper<>(Todolist.class))
                .list();
        return allTodolist;
    }

    /**
     * Todoリスト登録
     * @param todo
     */
    public void insertTodolist(Todolist todo) {
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcClient.sql("""
                INSERT INTO todo
                (
                    title,
                    description,
                    is_Completed
                )
                VALUES
                (
                    :title,
                    :description,
                    :is_Completed
                )
                """)
                .param("title", todo.title())
                .param("description", todo.description())
                .param("is_Completed", false)
                .update(keyHolder, "id");
    }

    /**
     * idでTodoアップデート
     * @param id
     */
    public void updateTodoById(Integer id, Todolist todo) {
        LocalTime localTime = LocalTime.now();
        jdbcClient.sql("""
                UPDATE todo
                SET 
                    title = :title,
                    description = :description,
                    updated_at = :updated_at
                WHERE
                    id = :id      
                """)
                .param("title", todo.title())
                .param("description", todo.description())
                .param("updated_at", localTime)
                .param("id", id)
                .update();
    }

    /**
     * idでTodo取得
     * @param id
     * @return
     */
    public Todolist findTodoById(Integer id) {
        Todolist todo = jdbcClient.sql("""
                        SELECT
                            id,
                            title,
                            description,
                            is_Completed,
                            created_at,
                            updated_at
                        FROM
                            todo
                        WHERE
                            id = :id
                        """)
                .param("id", id)
                .query(Todolist.class)
                .single();
        return todo;
    }

    /**
     * todo削除(IDが複数の場合、SpringがINに入れてくれる
     * @param todoIds
     */
    public void deleteTodos(List<Integer> todoIds) {
        jdbcClient.sql("""
                DELETE
                FROM
                    todo
                WHERE
                    id IN (:todoIds)
                """)
                .param("todoIds", todoIds)
                .update();
    }
}
