package com.example.todo
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.routing.*
import io.ktor.server.response.*
import kotlinx.serialization.SerializationException

fun Route.todoRoute() {
    val repository = TodoRepository
    val service = TodoService(repository)
    val controller = TodoController(service)

    route("/todos") {
        get {
            val todos = controller.getAllTodos()
            call.respond(todos)
        }

        get("/byName/{name}") {
            val name = call.parameters["name"]
            if(name == "") {
                call.respond(HttpStatusCode.BadRequest)
                return@get
            }
            val todo = controller.getTodoByName(name)
            if(todo == null) {
                call.respond(HttpStatusCode.NotFound)
                return@get
            }
            call.respond(todo)
        }

        get("/byPriority/{priority}") {
            val priority = call.parameters["priority"]
            if(priority == null) {
                call.respond(HttpStatusCode.BadRequest)
            }
            val todo = controller.getTodoByPriority(priority)
            if (todo == null) {
                call.respond(HttpStatusCode.NotFound)
                return@get
            }
            call.respond(todo)
        }

        post {
            try {
                val todo = call.receive<Todo>()
                print(todo)
                controller.postTodo(todo)
                call.respond(HttpStatusCode.Created)
            } catch (ex: IllegalStateException) {
                call.respond(HttpStatusCode.BadRequest)
            } catch(ex: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            } catch (ex: Exception) {
                ex.printStackTrace()
                call.respond(HttpStatusCode.InternalServerError)
            }
        }
    }
}