package com.todolist.controller;

import com.todolist.Entity.Todolist;
import com.todolist.service.TodolistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@Controller
public class TodolistController {

    private final TodolistService todolistService;

    @Autowired
    public TodolistController(TodolistService todolistService) {
        this.todolistService = todolistService;
    }

    /**
     * 初期表示
     * @param model
     * @return
     */
    @GetMapping("/")
    public String home(Model model) {
        //既存のTodoリストを取得して画面に表示する
        List<Todolist> allTodolist = todolistService.searchAllTodolist();

        //画面に表示するため、ViewにTodoリストを渡す
        model.addAttribute("allTodolist", allTodolist);
        return "home";
    }

    /**
     * 画面遷移（Todo登録画面）
     * @return
     */
    @GetMapping("/insert")
    public String moveToInsert() {
        return "insert";
    }

    /**
     * Todo登録
     * @param todo
     * @return
     */
    @PostMapping("/insert/make-todo")
    public String makeTodo(@Valid @ModelAttribute Todolist todo) {
        todolistService.makeTodo(todo);
        return "redirect:/insert";
    }

    /**
     * Todoリストアップデート
     * @param todo
     * @return
     */
    @PutMapping("/{id}")
    public String updateTodo(@ModelAttribute Todolist todo) {
        todolistService.updateTodo(todo);

        return "home";
    }
}
