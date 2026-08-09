package self.reifiedGenerics


/**
 * Reference:
 * =|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|
 * In Kotlin, standard generics undergo type erasure at runtime, meaning the specific type arguments
 * (like String or Int) are removed after compilation to maintain backward compatibility with Java.
 * A reified type parameter is a special Kotlin feature available only in inline functions that prevents
 * type erasure, allowing you to access the actual type at runtime.
 * =|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|=|
 * My understanding:
 * In Kotlin during runtime, when we use generics the 'type' of a variable gets erased sometimes. So to avoid
 * this situation we use reified.
 *
 * Note:
 * 1. Reified Generics are used only in inline functions.
 *
 * Difference between Standard Generics and Reified Generics
 *** Type Availability: With Standard Generics, the 'Type' of a variable can be erased at runtime but Reified Generics,
 * the 'Type' of a variable can be retained
 *
 * eg:
 * // Works as expected
 * inline fun <reified T> printIfType(item: Any) {
 *     if (item is T) {
 *         println("Match found: $item")
 *     }
 * }
 * When you are calling a Reified Generics you have to define the 'Type' of the variable used.
 * fun main() {
 *     printIfType<String>("Hello") // Outputs: Match found: Hello
 *     printIfType<Int>("Hello")    // Does nothing
 * }
 *
 *** Function Requirements: Standard Generics can be used in any regular functions, classes or interfaces but Reified
 * Generics, can be used only in inline functions.
 *** Type Check (is T): With Standard Generics you cannot use the code `if(item is T)`. It will throw a compile time error.
 * With Reified Generics, you can use the code `if(item is T)`.
 *** Class Token (T::class): With Standard Generics you cannot use the code `T::class.java`. It will throw a compile time error.
 * With Reified Generics, you can use the code `T::class.java`
 *** Java Interoperability: Standard Generics are interoperable with Java. Reified Generics are not interoperable with Java.
 * It can be used only in Kotlin.
 *
 * */
class BasicReifiedExample {
    inline fun <reified T> printLog(message: String) {
        println("${T::class.java.simpleName} :: $message")
    }

}