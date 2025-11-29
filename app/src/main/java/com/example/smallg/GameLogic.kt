package com.example.smallg

import kotlin.random.Random

fun generateQuestion(selectedCategory: String) : ArrayList<Any>{
    var num1 = Random.nextInt(0, 100)
    var num2 = Random.nextInt(0, 100)
    val textQuestion: String
    val correctAnswer: Int
    when (selectedCategory) {
        "add" -> {
            textQuestion = "$num1 + $num2"
            correctAnswer=num1+num2
        }
        "sub"->{
            if(num1>=num2){
                textQuestion="$num1 - $num2"
                correctAnswer=num1-num2
            }
            else{
                textQuestion="$num2 - $num1"
                correctAnswer=num2-num1
            }
        }
        "multi"->{
            num1=Random.nextInt(0,16)
            num2=Random.nextInt(0,16)
            textQuestion="$num1 * $num2"
            correctAnswer=num1*num2
        }
        else -> {
            if(num1==0||num2==0){
                textQuestion="0/1"
                correctAnswer=0
            }
            else if(num1>=num2){
                val newBignumber=num1-(num1%num2)
                textQuestion="$newBignumber/$num2"
                correctAnswer=newBignumber/num2

            }
            else{
                val newBignumber=num2-(num2%num1)
                textQuestion="$newBignumber/$num1"
                correctAnswer=newBignumber/num1
            }
        }

    }
    val gameResultList= ArrayList<Any>()
    gameResultList.add(textQuestion)
    gameResultList.add(correctAnswer)
    return gameResultList
}