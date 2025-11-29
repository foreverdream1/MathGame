package com.example.smallg

import android.os.CountDownTimer
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SecondPage(navController: NavController, category: String) {
    val systemUIController = rememberSystemUiController()

    systemUIController.setStatusBarColor(color = colorResource(R.color.blue))

    val life = remember {
        mutableStateOf(3)
    }
    val score = remember {
        mutableStateOf(0)
    }
    val remainingTimeText = remember {
        mutableStateOf("30")
    }
    val myQuestion = remember {
        mutableStateOf("")
    }
    val myAnswer = remember {
        mutableStateOf("")
    }
    val isEnabled = remember {
        mutableStateOf(true)
    }
    val isNextEnabled=remember {
        mutableStateOf(false)
    }
    val correctAnswer = remember {
        mutableStateOf(0)
    }

    val totalTimeInmillis=remember {
        mutableStateOf(30000L)
    }
    val timer=remember {
        mutableStateOf(
            object :CountDownTimer(totalTimeInmillis.value,1000){
                override fun onFinish() {
                    cancel()
                    myQuestion.value="抱歉，时间到了"
                    life.value-=1
                    isEnabled.value=false
                    isNextEnabled.value=true
                }

                override fun onTick(p0: Long) {
                    remainingTimeText.value=String.format(Locale.getDefault(),"%02d",p0/1000)
                }
            }.start()//启动计时器
        )
    }
    val myContent = LocalContext.current

    LaunchedEffect(key1 = "math", block = {
        val resultList = generateQuestion(category)
        myQuestion.value = resultList[0].toString()
        correctAnswer.value = resultList[1].toString().toInt()

        Log.d("question", myQuestion.value)
    })

//    val resultList=generateQuestion(category)
//    myQuestion.value=resultList[0].toString()
//    correctAnswer.value=resultList[1].toString().toInt()
//
//    Log.d("question",myQuestion.value)

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = "back")
                    }
                },
                title = {
                    Text(
                        text = when (category) {
                            "add" -> "加法"
                            "sub" -> "减法"
                            "multi" -> "乘法"
                            else -> "除法"
                        },
                        fontSize = 20.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(R.color.blue),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .paint(
                    painter = painterResource(R.drawable.second),
                    contentScale = ContentScale.FillBounds
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(20.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text("生命值：", fontSize = 16.sp, color = Color.Black)
                Text(life.value.toString(), fontSize = 16.sp, color = Color.Black)
                Text("得分：", fontSize = 16.sp, color = Color.Black)
                Text(score.value.toString(), fontSize = 16.sp, color = Color.Black)
                Text("剩余时间：", fontSize = 16.sp, color = Color.Black)
                Text(remainingTimeText.value, fontSize = 16.sp, color = Color.Black)

            }
            Spacer(Modifier.height(30.dp))

            TextForQuestion(text = myQuestion.value)
            Spacer(Modifier.height(15.dp))
            TextFiledForAnswer(text = myAnswer)
            Spacer(Modifier.height(50.dp))
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ButtonOkNext(
                    buttonText = "提交",
                    myOnclick = {
                        isNextEnabled.value=true
                        if (myAnswer.value.isEmpty()) {
                            Toast.makeText(
                                myContent,
                                "请输入答案",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            timer.value.cancel()
                            isEnabled.value = false
                            if (correctAnswer.value == myAnswer.value.toInt()) {
                                score.value += 10
                                myQuestion.value="恭喜，你的答案正确"
                                myAnswer.value=""
                            }
                            else{
                                life.value-=1
                                myQuestion.value="抱歉，你的答案错误"
                            }
                        }
                    },
                    isEnabled = isEnabled.value
                )
                ButtonOkNext(
                    buttonText = "下一题",
                    myOnclick = {
                        isNextEnabled.value=false

                        timer.value.cancel()
                        timer.value.start()

                        if(life.value==0){
                            Toast.makeText(myContent, "游戏结束,你G了", Toast.LENGTH_SHORT).show()
                            isNextEnabled.value=false
                            navController.navigate("ResultPage/${score.value}"){
                                popUpTo("FirstPage"){
                                    inclusive=false//将第二个页面的结果发送到第三个页面，把第二个页面移除
                                }
                            }

                        }
                        else{
                            val newResultList=generateQuestion(category)
                            myQuestion.value=newResultList[0].toString()
                            correctAnswer.value=newResultList[1].toString().toInt()
                            myAnswer.value=""
                            isEnabled.value = true
                        }

                    },
                    isEnabled = isNextEnabled.value
                )
            }
        }
    }
}