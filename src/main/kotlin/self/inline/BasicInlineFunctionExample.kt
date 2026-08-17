package self.inline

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

}