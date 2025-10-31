import java.io.File

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
   val input=File("C:\\Users\\mesfin\\Downloads\\firstTrial.txt").readText()
       .split(",")
       .map{it.trim().toInt()}

   val sum= input.sum()

    //val result = ((sum % 360) + 360) % 360 this is the anlterantive way of doing below if else

    var result:Int
    if(sum>=0){
         result=sum%360
    }
    else{
        result=(sum%360)+360
    }
    println("result is $result")







}
