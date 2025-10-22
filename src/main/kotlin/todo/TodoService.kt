package com.example.todo

class TodoService(
    private val todoRepository: TodoRepository
) {
    fun getAllTodos(): List<Todo> {
        return todoRepository.allTodos()
    }

    fun getTodoByName(name: String): Todo? {
        return todoRepository.todoByName(name)
    }

    fun getTodoByPriority(priority: Priority): List<Todo> {
        return todoRepository.todosByPriority(priority)
    }

    fun postTodo(todo: Todo) {
        todoRepository.addTodo(todo)
    }
}