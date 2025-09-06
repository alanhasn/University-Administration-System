package utils

import kotlinx.coroutines.*

fun runAsync(taskName: String = "Task", block: suspend () -> Unit) {
    runBlocking {
        launch {
            println("[$taskName] started on thread: ${Thread.currentThread().name}")
            block()
            println("[$taskName] finished")
        }
    }
}

fun <T> runWithResult(taskName: String = "Task", block: suspend () -> T): T {
    return runBlocking {
        val deferred = async {
            println("[$taskName] started on thread: ${Thread.currentThread().name}")
            block()
        }
        deferred.await().also {
            println("[$taskName] finished with result: $it")
        }
    }
}

fun runParallel(vararg tasks: suspend () -> Unit) {
    runBlocking {
        tasks.forEachIndexed { index, task ->
            launch {
                println("[Task ${index + 1}] started on ${Thread.currentThread().name}")
                task()
                println("[Task ${index + 1}] finished")
            }
        }
    }
}
