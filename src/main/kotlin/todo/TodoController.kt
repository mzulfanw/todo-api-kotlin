package com.example.todo

class TodoController(
    private val todoService: TodoService
) {
    fun getAllTodos(): List<Todo> {
        return todoService.getAllTodos()
    }

     fun getTodoByName(name: String?): Todo? {
        if(name.isNullOrBlank()) {
            return null
        }
        return todoService.getTodoByName(name)
    }

    fun getTodoByPriority(priority: String?): List<Todo>? {
        if(priority.isNullOrBlank()) {
            return null
        }
        val validPriority = Priority.entries.find { it.name.equals(priority, ignoreCase = true) }
        if(validPriority == null) {
            return null
        }
        return todoService.getTodoByPriority(validPriority)
    }

    fun postTodo(todo: Todo) {
        todoService.postTodo(todo)
    }
}