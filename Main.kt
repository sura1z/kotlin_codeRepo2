import java.io.File

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val input= File("input.txt").readText()
    val letters=input.filter { it.isLetter() }.map{it.uppercaseChar()}
    val freq=letters.groupingBy { it }.eachCount()//the amazing thing her is grouby it change the array to mapof<char <iny>>
    val uniqCounter=letters.filter{freq[it]==1}
    val result=uniqCounter.joinToString ("")
    println(result)
}
