package self.lamda

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.util.concurrent.TimeUnit

class BasicLambdaFunctionExample {

    fun simpleAddFunction(
        a: Int,
        b: Int,
        add: (result: Int) -> Unit
    ) {
        add.invoke(a + b)
    }

    fun doubleNestedAddMultiplyFunction(
        a: Int,
        b: Int,
        multiple: Int ,
        multiply: (
            add: () -> Int,
            multiple: Int) -> Unit
    ) {
        val addOperation: () -> Int = runBlocking {
            delay(TimeUnit.SECONDS.toMillis(10))
            ({ a + b })
        }
        multiply.invoke(addOperation, multiple)
    }

    fun tripleNestedAddMultiplyDivideFunctionV1(a: Int, b: Int, quotient: Int, divide: (multiply:(add: () -> Int, multiple: Int) -> Int, quotient: Int) -> Unit) {
        val addOperation: () -> Int = runBlocking {
            delay(TimeUnit.SECONDS.toMillis(10))
            ({a + b})
        }
        val multiplyOperation: (add: () -> Int, multiple: Int) -> Int = runBlocking {
            delay(TimeUnit.SECONDS.toMillis(10))
            ({ _, multiple: Int -> addOperation() * multiple })
        }
        divide.invoke(multiplyOperation, quotient)
    }

    fun tripleNestedAddMultiplyDivideFunctionV2(
        a: Int,
        b: Int,
        quotient: Int,
        divide: (
            multiply:(add: () -> Int, multiple: Int) -> Int,
            quotient: Int) -> Unit) {
        val operationScope = CoroutineScope(Dispatchers.IO + SupervisorJob() + CoroutineExceptionHandler{ _, e ->
            println("${javaClass.simpleName} :: tripleNestedAddMultiplyDivideFunctionV2 :: e.message : ${e.message}")
        })
        operationScope.launch {
            val addOperation: () -> Int = operationScope.async {
                delay(TimeUnit.SECONDS.toMillis(10))
                ({a + b})
            }.await()
            val multiplyOperation: (add: () -> Int, multiple: Int) -> Int = operationScope.async {
                delay(TimeUnit.SECONDS.toMillis(10))
                ({ _ : () -> Int, multiple: Int -> addOperation() * multiple })
            }.await()
            divide.invoke(multiplyOperation, quotient)
        }
    }

    fun tripleNestedAddMultiplyDivideFunctionV3(
        a: Int,
        b: Int,
        quotient: Int,
        divide: (
                multiply: (
                        add:() -> Int,
                        multiple: Int
                        ) -> Int,
                quotient: Int
                ) -> Int)
    {
        val operationScope = CoroutineScope(Dispatchers.IO + SupervisorJob() + CoroutineExceptionHandler {_, _ ->  })
        operationScope.launch {
            runCatching {
                delay(TimeUnit.SECONDS.toMillis(10))
            }
        }

    }


}