import java.io.File
import kotlin.io.path.writeLines
import kotlin.random.Random

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//fun main() {
  // 1 --------------------
  //println(greetingFunction("Pietro"))
  // 2 --------------------
  //printCalculatedValue(2,5) { value1, value2 -> value1 + value2 }
  // 3 --------------------
  /*
  printFormattedName("Pietro", "Cesco", basicFormatter)
  printFormattedName("Pietro", "Cesco", fancyFormatter)
  printFormattedName("Pietro", "Cesco") { name1, name2 -> "$name1 and $name2" }
  */
  // 4 --------------------
  /*var someVariable = 5
    when {
        someVariable > 3 -> println("The value was greater than 3")
        someVariable > 2 -> println("The value was greater than 2")
        else -> println("Not greater")
    }
  */
  // 4.1 --------------------
  /*
  var someVariable = 8
    when (someVariable) {
        0, 1 -> println("The value was 0 or 1")
        2 -> println("The value was 2")
        3 -> println("The value was 3")
        in 4..Int.MAX_VALUE -> println("The value was greater than 3")
    }
  */
  // 5 --------------------
  /*
  val message = try {
      throw IllegalStateException()
      "The value is ${10 / 0}"
  } catch (error: ArithmeticException) {
      "Error was thrown"
  } catch (error: java.lang.IllegalStateException) {
      "Error was IllegalStateException"
  }
  println(message)
  */
  // 6 --------------------
  /*
  val aGenericVariable: Any = 5
  val anIntVariable: Int = aGenericVariable as Int
   */
  // 6.1 --------------------
  /*
  val aGenericVariable: Any = 6
  checkType(aGenericVariable)
  */
  // 7 --------------------
  /*
  val readOnlyList = listOf(1, 2 , 3)
  val readOnlySet = setOf(1, 2, 3)
  val readOnlyMap = mapOf(1 to "a", 2 to "b")
  val mutableList = mutableListOf(1, 2 , 3)
  val mutableSet = mutableSetOf(1, 2, 3)
  val mutableMap = mutableMapOf(1 to "a", 2 to "b")
  mutableList.size
  readOnlyMap.size
  mutableSet.isEmpty()
  readOnlyList.isNotEmpty()
  for (element in readOnlySet){
      println(element)
  }
  mutableMap.forEach { key, value -> println(value) }
  readOnlyList.first()
  mutableSet.first()
  mutableList.take(3)
  readOnlySet.take(2)
  mutableMap.filter { entry -> entry.key < 2 }
  readOnlyList.filter { value -> value > 1 }
  val languages = mapOf(
      "kotlin" to 5,
      "java" to 3,
      "javascript" to 4,
      "c++" to 2,
      "python" to 6
  )
  languages.filter { it.value >= 4 }
      .map { it.key }
      .sorted()
      .forEach { println(it) }
  */
  // 8 --------------------
  /*
  val languages = listOf("kotlin", "c++", "java")
      .filter { it.length > 4 }
      .map { it.length }
  val languageSequence = sequenceOf("kotlin", "c++", "java")
  val fromIterable = listOf(1, 2, 3).asSequence()
  languageSequence.filter { it.length > 4 }
      .map { it.length }
      .take(2)
  */
  // Exercise 9: filter a list of data
  /*
  val testScore = mapOf(
      "123abc" to 38.1,
      "123abc" to 38.1,
      "124xyz" to 88.9,
      "345abc" to 82.1,
      "345bbc" to 72.1,
      "34efbc" to 66.1,
      "345abc" to 89.1,
      "385agc" to 62.1,
      "837abc" to 85.7,
      "9459bc" to 94.3,
      "nd2192" to 83.8,
  )
  testScore.toList()
      .sortedBy { pair -> pair.second }
      .map { pair -> pair.first }
      .take(3)
      .forEach { println(it) }
   */

// | -------------------- |
// | 10 COMMAND ARGUMENTS |
// | -------------------- |
// 10.1 --------------------
//fun main(args: Array<String>){
//fun main(vararg args: String){
//    if (args.isEmpty()){
//        println("Please pass at least one argument here: Run -> EditConfigurations -> ProgramArguments")
//        return
//    }
//    println("First arg is ${args[0]}")
//    for (arg in args) println(arg)
// 10.2 --------------------
//fun main() {
//    print("Enter a filename: ")
//    val filename = readLine() ?: ""
//    println("You have entered $filename")
//    val isValidFile = File(filename).isFile
//    if (isValidFile) {
//        println("It is a valid file")
//    }
//    else {
//        println("It is not a valid file")
//    }
// 10.3 --------------------
//fun main(){
//    val scoresFile = File("scores.txt") // seleziona un file già creato
//    scoresFile.forEachLine { rigafile -> println(rigafile) }
//    val sortedLines = scoresFile.readLines().sorted()
//    val outputFile = File("sorted-scores.txt").toPath() // crea il file e seleziona il suo path in modo da fornirgli i comandi
//    outputFile.writeLines(sortedLines)
// FINAL EXERCISE ----------------
fun main(){
    print("Enter the name of the fiile containing scores: ")
    val imputFileName = readLine()

    if (imputFileName.isNullOrEmpty()){
        println("Not a valid filename")
        return
    }

    val imputFile = File(imputFileName)
    if (!imputFile.isFile) return

    val rawScore = imputFile.readLines()
    val parsedScore = rawScore
        .map { lines -> val parsedScore2 = lines.split(":")
            parsedScore2[0] to parsedScore2[1]
        }
    val finalScores = parsedScore
        .sortedByDescending { it.second }
        .take(3)

    val outputPath = File("sorted.txt").toPath()
    val outputScores = finalScores.map { "${it.first}:${it.second}" }

    outputPath.writeLines(outputScores)




}
//______________________________________________________________________________________________________________________
//______________________________________________________________________________________________________________________
//______________________________________________________________________________________________________________________

// 8 Sequences Collections

// 7 Collections

// 6.1 Intelligent Cast
/*
fun checkType(imput: Any){
    if (imput is String){
        println("Imput is a String with length ${imput.length}") // <---
    }
    if (imput !is Int){
        println("Imput is not an Int")
    }
}
*/

// 6 Cast

// 5 "Try & Catch"

// 4 "When"

// Exercise 3: as previous point
/*
fun printFormattedName(first: String, last: String, formatterFunction: (String, String) -> String){
    println(formatterFunction(first, last))
}
val basicFormatter: (String, String) -> String = {first, last -> "$first $last"}
val fancyFormatter: (String, String) -> String = {first, last -> "First name is: $first, last name is: $last"}
 */

// 2 Function with function as a parameter
/*
fun printCalculatedValue(value1: Int, value2: Int, calculator: (Int, Int) -> Int){
    println("The value is: ${calculator(value1, value2)}")
}
*/

// 1 Function with defined types of imput
/*
var greetingFunction: (String) -> String = {
    thingToGreet -> "Hello $thingToGreet"
}
*/



