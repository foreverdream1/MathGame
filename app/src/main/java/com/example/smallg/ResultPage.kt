package com.example.smallg


import android.app.Activity
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController


@Composable
fun ResultPage(navController: NavController, score: Int) {

    val myContent = LocalActivity.current

    val systemUIController = rememberSystemUiController()

    systemUIController.setStatusBarColor(color = colorResource(R.color.ice_blue))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(R.drawable.third),
                contentScale = ContentScale.FillBounds
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(30.dp))
        Text("恭喜", fontSize = 24.sp, color = Color.Red, fontWeight = FontWeight.Bold)//粗体
        Spacer(Modifier.height(30.dp))
        Text("你的分数是：$score", fontSize = 24.sp, color = Color.Red)
        Spacer(Modifier.height(100.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    navController.popBackStack(
                        route = "FirstPage",
                        inclusive = false
                    )//返回到第一个页面，并且销毁除了第一个页面的其余页面
                },
                modifier = Modifier.size(150.dp, 60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(2.dp, color = colorResource(R.color.blue))
            ) {
                Text("再玩一次", fontSize = 20.sp, color = colorResource(R.color.blue))
            }


            Button(
                onClick = {
                    myContent?.finish()
                },
                modifier = Modifier.size(150.dp, 60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(2.dp, color = colorResource(R.color.blue))
            ) {
                Text("退出", fontSize = 20.sp, color = colorResource(R.color.blue))
            }
        }
    }
}