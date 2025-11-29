package com.example.smallg

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FirstPage(navController: NavController) {

    val systemUIController = rememberSystemUiController()

    systemUIController.setStatusBarColor(color = colorResource(R.color.green))

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("数学游戏", fontSize = 20.sp) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(R.color.green),
                    titleContentColor = Color.White
                )
            )
        },

        ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .paint(
                    painter = painterResource(R.drawable.first),
                    contentScale = ContentScale.FillBounds
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    navController.navigate("SecondPage/add")
                }, colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.green)
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.size(250.dp, 100.dp)
            ) {
                Text("加法", color = Color.White, fontSize = 24.sp)
            }
            Button(
                onClick = {
                    navController.navigate("SecondPage/sub")
                }, colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.green)
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.size(250.dp, 100.dp)
            ) {
                Text("减法", color = Color.White, fontSize = 24.sp)
            }
            Button(
                onClick = {
                    navController.navigate("SecondPage/multi")
                }, colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.green)
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.size(250.dp, 100.dp)
            ) {
                Text("乘法", color = Color.White, fontSize = 24.sp)
            }
            Button(
                onClick = {
                    navController.navigate("SecondPage/div")
                }, colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.green)
                ),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.size(250.dp, 100.dp)
            ) {
                Text("除法", color = Color.White, fontSize = 24.sp)
            }

        }
    }
}