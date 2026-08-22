package self.inline

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import java.util.concurrent.TimeUnit

/**
 * Definition: An inline function in Kotlin is a performance-optimization feature where the compiler copies
 * the function's bytecode and its lambda arguments directly into the call site during compilation, instead
 * of allocating a new call stack frame and creating runtime function objects.
 *
 * Difference between Regular and Inline Function:
 ** Execution Mechanism:
 *** Regular Function: CPU jumps to the function address, creates a stack frame, executes, and returns.
 *** Inline Function: Compiler substitutes the call site directly with the function bytecode/machine code.
 ** Call Overhead:
 *** Regular Function: Introduces overhead (pushing/popping stack frames, register swapping, jumping).
 *** Inline Function: Eliminates function call overhead entirely.
 ** Binary Size:
 *** Regular Function: Keeps binary size smaller; compiled code exists in a single location.
 *** Inline Function: Can cause code bloat if the function is large or called in many places.
 ** Lambda / Closure Impact:
 *** Regular Function: Passing lambdas creates extra object allocations and virtual call overhead.
 *** Inline Function: Inlining lambda arguments prevents object allocation for function instances.
 *** Compilation Speed: Standard compilation times.
 *** Inline Function: Can increase compilation times due to repetitive code expansion.
 ** Best Used For:
 *** Large, complex functions, recursive functions, or code with many call sites.
 *** Short, frequently called functions (1–3 lines) or functions accepting lambdas/higher-order functions.
 **/
class BasicInlineFunctionExample {

    inline fun simpleAddFunctionWithoutInline(a: Int, b: Int, add: (result: Int) -> Unit) {
        add.invoke(a + b)
    }

    inline fun doubleNestedAddMultiplyFunctionInline(a: Int, b: Int, multiple: Int , multiply: (add: () -> Int, multiple: Int) -> Unit) {
        val addOperation: () -> Int = runBlocking {
            delay(TimeUnit.SECONDS.toMillis(10))
            ({ a + b })
        }
        multiply.invoke(addOperation, multiple)
    }

    inline fun tripleNestedAddMultiplyDivideFunctionInline(a: Int, b: Int, multiple: Int, quotient: Int, divide: (multiply:(add: () -> Int, multiple: Int) -> Int, quotient: Int) -> Unit) {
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
