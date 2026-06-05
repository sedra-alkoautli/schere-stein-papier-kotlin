var myName= ""
var selection= ""
var selectionEnemy= ""
var resultList = mutableListOf<String>()
var myPoints = 0
var enemyPoints = 0

fun main(){
    newGame()
    newRound()

}

fun newRound(){
    computerSelection()
    readUserInput()
    if(selection =="EXIT") {
        println("Spiel wird beendet!\n")
        printResults()

   } else {
        evaluateGame()
   }
}

fun printResults(){
    println("****** ERGEBNISSE ******")
    println("Punkte (du:) $myPoints")
    println("Punkte (Gegner:) $enemyPoints")

    resultList.forEachIndexed(){index, value ->
        var newIndex = index + 1
        println("($newIndex) $value")
    }
}

fun computerSelection(){
    val computerChoice = (1..3).random()
    selectionEnemy = when(computerChoice){
        1 -> "Schere"
        2 -> "Stein"
        3 -> "Papier"
        else -> "Ungültig"
    }
}
fun newGame(){
    println("Bitte geben Sie deinen Name ein: ")
    myName = readln()
    println("Herzlich willkomen zu diesem Spiel")
    println("Heutiger Spieler: $myName \n")
}

fun readUserInput(){
    println("****** Dein Auswahl ******")
    println("1: Schere")
    println("2: Stein")
    println("3: Papier")
    println("9: Spiel beenden")
    var userSelect = readln()

    selection = when(userSelect){
        "1" -> "Schere"
        "2" -> "Stein"
        "3" -> "Papier"
        "9" -> "EXIT"
        else -> "Ungültig"
    }

    if (selection == "Ungültig"){
        println("Falsche Eingabe! \n")
        readUserInput()
    }

}
fun evaluateGame(){
    println("Dein Auswahl: $selection")
    println("Dein gegner: $selectionEnemy")
    if(selection == selectionEnemy){
        println("Unentschieden")
        resultList.add("[Du] $selection [Gegner] $selectionEnemy -> Unentschieden")
    } else {
        if (selection == "Schere"){
            if (selectionEnemy == "Papier"){
                println("Gewonnen!")
                myPoints++
                resultList.add("[Du] $selection [Gegner] $selectionEnemy -> Gewonnen!")

            } else {
                println("Verloren")
                enemyPoints++
                resultList.add("[Du] $selection [Gegner] $selectionEnemy -> Verloren")

            }

        }

        if (selection == "Papier"){
            if (selectionEnemy == "Schere"){
                println("Verloren")
                enemyPoints++
                resultList.add("[Du] $selection [Gegner] $selectionEnemy -> Verloren")

            } else {
                println("Gewonnen!")
                myPoints++
                resultList.add("[Du] $selection [Gegner] $selectionEnemy -> Gewonnen!")

            }

        }

        if (selection == "Stein"){
            if (selectionEnemy == "Schere"){
                println("Gewonnen!")
                myPoints++
                resultList.add("[Du] $selection [Gegner] $selectionEnemy -> Gewonnen!")

            } else {
                println("Verloren")
                enemyPoints++
                resultList.add("[Du] $selection [Gegner] $selectionEnemy -> Verloren")

            }

        }
    }

    newRound()
}