import common.SingletonClassDemo
import coroutines.self.BasicCoroutines
import coroutines.self.CoroutineScopeAndBuilder
import coroutines.self.CoroutineScopeExamples
import coroutines.self.printWorldExplicitJob
import coroutines.self.suspendCancelableCoroutinePractice.SuspendCancellableCoroutineExample
import dsa.practice.arrays.ArrayQuestion
import dsa.apna_college.PatternQuestion
import interview_practice.dsa.DSAOnString
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import self.anilThombre.CompareShiftSummaryExcelSheet
import self.inline.BasicInlineFunctionExample
import self.interfaceImpl.PayCraftOffice
import self.lamda.BasicLambdaFunctionExample
import self.sequence.BasicSequence
import self.strings.StringFunctionExamples
import utils.ExecutionTime
import kotlin.time.ExperimentalTime
import kotlin.time.TimedValue
import kotlin.time.measureTimedValue

// If required you can suspend the main function.
suspend fun main() {
    // Created for learning purpose
    /*
    val coroutineScope = CoroutineScope(Dispatchers.IO + SupervisorJob() + CoroutineExceptionHandler { _, e ->
        println("Main :: createCoroutineScopeWithException :: Exception: ${e.message}")
    })
    */
    // coroutineScope.launch {} this is allowed in coroutineScope
    // coroutineScope.async {} this is allowed in coroutineScope
    // Created for learning purpose
    // val supervisorScope = supervisorScope {}
    // supervisorScope.launch {} this is not allowed in supervisorScope
    // supervisorScope.async {} this is not allowed in supervisorScope
    // coroutineScope.launch { simulateCoroutineScopeExamples() } // This line is not working
    // runBlocking { simulateCoroutineScopeExamples() } // This line is working
    // simulateCoroutineScopeExamples()
    // simulateStringFunctionExamples()
    // simulateBasicSequence()
    // simulateBasicInlineFunction()
    // simulateBasicLambdaFunction()
    // simulateCompareShiftSummaryExcelSheet()
    // simulatePayCraftOffice()
    simulateSuspendCancellableCoroutineExample()
}

suspend fun simulateCoroutineScopeAndBuilder() {
    val executionTime = ExecutionTime()
    val coroutineScopeAndBuilder = CoroutineScopeAndBuilder()
    coroutineScopeAndBuilder.printWorldCoroutineScopeAndBuilder()
    delay(3000L)
    println(executionTime.getExecutionTime())
    println("Done")
}

suspend fun simulateCoroutineScopeExamples() {
    val coroutineScopeInstance = CoroutineScopeExamples()
    coroutineScopeInstance.asyncPrintWorld()
    //coroutineScopeInstance.syncPrintWorld()
    coroutineScopeInstance.createCoroutineScopeWithException()
}

fun simulateDSAOnString() {
    val dsaOnString = DSAOnString()
    // println(dsaOnString.reverseString("Raaj"))
    println(dsaOnString.countWordInSentence("I have done this question using Kotlin, I am so awesome"))
}

@OptIn(ExperimentalTime::class)
suspend fun simulateExplicitJob() {
    val res: TimedValue<Unit> = measureTimedValue { printWorldExplicitJob() }
    // println("It took ${res.duration.toComponents { seconds, _ -> seconds }}s to calculate ${res.value}")
    println("It took ${res.duration} to calculate ${res.value}")
}

@OptIn(DelicateCoroutinesApi::class)
fun simulateBasicCoroutines()  {
    val basicCoroutines = BasicCoroutines()
    GlobalScope.launch {
        val resultChannel = basicCoroutines.getValueAfterThreeSeconds()
        println("Raj Kanchan Logcat :: simulateBasicCoroutines :: resultChannel : ${resultChannel.consumeAsFlow().flowOn(
            Dispatchers.IO).collect {
                println(it)
        }}")
    }
    Thread.sleep(4000)
}


fun simulateSingletonClassDemo() {
    val demo = SingletonClassDemo.getInstance()
    println(demo.name)
}

fun simulatePatternQuestionMethods() {
    val patterns = PatternQuestion()
    // patterns.printSquarePatternWithSameElement(4)
    // patterns.printSquarePatternWithDifferentElement(3)
    // patterns.printTrianglePatternWithSameElementInAscendingOrder(4)
    patterns.printTrianglePatternWithSameElementInDescendingOrder(4)
}


fun simulateArrayQuestionMethods() {
    val arrayQuestion = ArrayQuestion()
    // arrayQuestion.swapElementOfArray(arrayOf(1,2,3,4,5,6,7,8,9))
    // println("${arrayQuestion.findSmallestElementInArray(arrayOf(1,2,3,4,5,6,7,8,9))}")
    // println("${arrayQuestion.findLargestElementInArray(arrayOf(1,2,3,4,5,6,7,8,9))}")
    // arrayQuestion.reverseArray(arrayOf(1,2,3,4,5,6,7,8,9))
    val result = arrayQuestion.findMaxSumOfConsecutiveBinaryElements(arrayOf(1,0,1,1,0,1,1,1,0))
    println(result)
}

fun simulateStringFunctionExamples() {
    val stringFunctionExamples = StringFunctionExamples()
    val stringVar = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val startLength  = 2
    val endLength  = 3
    // println("stringVar: ${stringFunctionExamples.getMyStringLength(stringVar)}")
    // println("stringVar: ${stringFunctionExamples.getMySubStringLength(stringVar, startLength)}")
    // println("stringVar: ${stringFunctionExamples.getMySubStringLength(stringVar, startLength, endLength)}")
    // println("$stringVar: ${stringFunctionExamples.getMyStringTake(stringVar, startLength)}")
    // println("$stringVar: ${stringFunctionExamples.getMyStringTakeLast(stringVar, startLength)}")
    // println("$stringVar: ${stringFunctionExamples.getMyStringDrop(stringVar, startLength)}")
    // println("$stringVar: ${stringFunctionExamples.getMyStringDropLast(stringVar, startLength)}")
    // println(stringFunctionExamples.getMyStringSplit(delimiter =  ",").joinToString(prefix = "{", postfix = "}", separator = "|"))
    // println(stringFunctionExamples.getMyStringChunk(stringVar, 3))
    // println(stringFunctionExamples.getMyStringWindow(stringVar, 3))
    println("Contains QRS: ${stringFunctionExamples.checkMyStringContains(stringVar, "QRS")}")
    println("Contains QUERY: ${stringFunctionExamples.checkMyStringContains(stringVar, "QUERY")}")
}

fun simulateBasicSequence() {
    val basicSequence = BasicSequence()
    // basicSequence.createSequenceFromSequenceOf()
    // basicSequence.createSequenceFromGenerateWithSeed()
    // basicSequence.createSequenceFromGenerateWithoutSeed()
    // basicSequence.iterateSequence()
    basicSequence.filterAndMapSequence()
}

fun simulateBasicInlineFunction() {
    val basicInlineFunction = BasicInlineFunctionExample()
    // result it the parameter we are passing in the add lambda function
    basicInlineFunction.simpleAddFunctionWithoutInline(5, 5) { result ->
        println("simpleAddFunctionWithoutInline :: result : $result")
    }
    // add and multiple are the parameters we are passing in the multiply lambda function.
    basicInlineFunction.doubleNestedAddMultiplyFunctionInline(5, 5, 2) { add, multiple ->
        val result = add() * multiple
        println("nestedAddMultiplyFunctionInline :: result : $result")
    }
    basicInlineFunction.tripleNestedAddMultiplyDivideFunctionInline(5,5,2,4) { divide, quotient ->
        val result = divide(({5}), 2) /quotient
        println("tripleNestedAddMultiplyDivideFunctionInline :: result : $result")
    }
}

fun simulateBasicLambdaFunction() {
    val basicLambdaFunction = BasicLambdaFunctionExample()
    // result it the parameter we are passing in the add lambda function
    basicLambdaFunction.simpleAddFunction(5, 5) { result ->
        println("simpleAddFunction :: result : $result")
    }
    // add and multiple are the parameters we are passing in the multiply lambda function.
    basicLambdaFunction.doubleNestedAddMultiplyFunction(5, 5, 2) { add, multiple ->
        val result = add() * multiple
        println("doubleNestedAddMultiplyFunction :: result : $result")
    }
    basicLambdaFunction.tripleNestedAddMultiplyDivideFunctionV1(5,5,4) { multiply, quotient ->
        val result = multiply(({5}), 2) /quotient
        println("tripleNestedAddMultiplyDivideFunction :: result : $result")
    }
}

fun simulateCompareShiftSummaryExcelSheet() {
    val compare = CompareShiftSummaryExcelSheet()
    compare.generateCSV()
}

fun simulatePayCraftOffice() {
    val payCraftOffice = PayCraftOffice()
    payCraftOffice.simulatePayCraftOfficeWork()
}

fun simulateSuspendCancellableCoroutineExample() {
    val suspendCancellableCoroutineExample = SuspendCancellableCoroutineExample()
    suspendCancellableCoroutineExample.getUser()
}