package com.example

import com.example.todo.todoRoute
import io.ktor.server.application.*
import io.ktor.server.http.content.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        todoRoute()
        // Static plugin. Try to access `/static/index.html`
        staticResources("/static", "static")
    }
}
