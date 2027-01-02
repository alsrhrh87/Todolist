package com.todolist.service;

import com.todolist.Entity.Todolist;
import com.todolist.repository.TodolistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
     * IdでTodoを取得する
     * @param id
     * @return
     */
    public Todolist findTodoById(Integer id) {
        return todolistRepository.findTodoById(id);
    }

    /**
     * Todoアップデート
     * @param todo
     */
    public void updateTodo(Integer id, Todolist todo) {
        // Todoのアップデート処理
        todolistRepository.updateTodoById(id, todo);
    }

    public void deleteTodos(List<Integer> todoIds) {
        todolistRepository.deleteTodos(todoIds);
    }
}
