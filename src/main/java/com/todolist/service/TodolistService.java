package com.todolist.service;

import com.todolist.Entity.Todolist;
import com.todolist.repository.TodolistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class TodolistService {

    private final TodolistRepository todolistRepository;

    @Autowired
    public TodolistService(TodolistRepository todolistRepository) {
        this.todolistRepository = todolistRepository;
    }

    /**
     * 全てのTodoリスト取得
     * @return
     */
    public List<Todolist> searchAllTodolist() {
        List<Todolist> allTodolist = todolistRepository.searchAllTodolist();
        return allTodolist;
    }

    /**
     * Todo作成処理
     * @param todo
     */
    public void makeTodo(Todolist todo) {

        todolistRepository.insertTodolist(todo);
    }

    /**
     * Todoアップデート
     * @param todo
     */
    public void updateTodo(Todolist todo) {
        Todolist getTodoFromDB = todolistRepository.findTodoById(todo.id());

        //データが存在しない場合、アップデート処理を行わない
        if (getTodoFromDB.title().isBlank()) {
            return;
        }

        //題目や内容が変更されてない場合、アップデート処理を行わない
        if (getTodoFromDB.title().equals(todo.title()) && Objects.equals(getTodoFromDB.description(), todo.description())) {
            return;
        }

        // Todoのアップデート処理
        todolistRepository.updateTodoById(todo, getTodoFromDB.id());

    }
}
