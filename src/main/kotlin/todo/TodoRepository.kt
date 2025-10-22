package com.example.todo

object TodoRepository {
    private val todos = mutableListOf<Todo>(
        Todo("cleaning", "Clean the house", Priority.Low),
        Todo("gardening", "Mow the lawn", Priority.Medium),
        Todo("shopping", "Buy the groceries", Priority.High),
        Todo("painting", "Paint the fence", Priority.Medium)
    )

    fun allTodos(): List<Todo> = todos

    fun  todosByPriority(priority: Priority) = todos.filter { it.priority == priority }

    fun todoByName(name: String) = todos.find {it.name.equals(name, ignoreCase = true)}

    fun addTodo(todo: Todo) {
        if(todoByName(todo.name) != null) {
            throw IllegalArgumentException("Task already exists")
        }
        todos.add(todo)
    }
}

