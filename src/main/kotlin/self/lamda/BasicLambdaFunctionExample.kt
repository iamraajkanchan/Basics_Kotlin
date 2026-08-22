package self.lamda

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import java.util.concurrent.TimeUnit

class BasicLambdaFunctionExample {

    fun simpleAddFunction(a: Int, b: Int, add: (result: Int) -> Unit) {
        add.invoke(a + b)
    }

    fun doubleNestedAddMultiplyFunction(a: Int, b: Int, multiple: Int , multiply: (add: () -> Int, multiple: Int) -> Unit) {
        val addOperation: () -> Int = runBlocking {
            delay(TimeUnit.SECONDS.toMillis(10))
            ({ a + b })
        }
        multiply.invoke(addOperation, multiple)
    }

    fun tripleNestedAddMultiplyDivideFunction(a: Int, b: Int, multiple: Int, quotient: Int, divide: (multiply:(add: () -> Int, multiple: Int) -> Int, quotient: Int) -> Unit) {
        val addOperation: () -> Int = runBlocking {
            delay(TimeUnit.SECONDS.toMillis(10))
            ({a + b})
        }
        val multiplyOperation: (add: () -> Int, multiple: Int) -> Int = runBlocking {
            delay(TimeUnit.SECONDS.toMillis(10))
            ({ _, _ -> addOperation() * multiple })
        }
        divide.invoke(multiplyOperation, quotient)
    }

}