package coroutines.self.suspendCancelableCoroutinePractice

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

/**
 * suspendCancellableCoroutine converts a callback-based asynchronous API into a suspending function.
 *
 * */

class SuspendCancellableCoroutineExample {

    private fun getUserFromFirstAPI(userName: String, callback: (name: String) -> Int, onResult: (Int) -> Unit){
        Thread {
            Thread.sleep(4000)
            val getUserResult = callback(userName)
            onResult(getUserResult)
        }.start()
    }

    fun getUser() = runBlocking {
        /*
        getUserFromFirstAPI(userName = "Raj Kanchan", callback = { name ->
            println("${javaClass.simpleName} :: getUserFromTempAPI :: name : $name")
            101
        }) { result ->
            println("${javaClass.simpleName} : $result")
        }
        */
        /*
        getUserFromSecondAPI("Raj Kanchan") { user ->
            println("SuspendCancellableCoroutineExample :: getUserFromSecondAPI :: $user")
        }
        */
        val result = getUserFromThirdAPI("Raj Kanchan")
        println("result: $result")
    }

    private suspend fun getUserFromSecondAPI(userName: String, callback: (user: String) -> Unit) {
        delay(1000)
        callback(userName)
    }

    private suspend inline fun getUserFromThirdAPI(userName: String) = suspendCancellableCoroutine { continuation ->
        continuation.resume(userName)
    }

}