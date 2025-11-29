package com.example.smallg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHost
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.smallg.ui.theme.SmallGTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SmallGTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MyNavigation(modifier: Modifier) {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "FirstPage") {
        composable(
            route = "FirstPage"
        ) {
            FirstPage(navController = navController)
        }
        composable (
            route = "SecondPage/{category}",
            arguments = listOf(
                navArgument ("category"){type= NavType.StringType  }
            )
        ){
            val selectedCategory=it.arguments?.getString("category")

            selectedCategory?.let{
                SecondPage(navController=navController, category = it)
            }
        }
        composable (
            route = "ResultPage/{score}",
            arguments = listOf(
                navArgument ("score"){type= NavType.IntType  }
            )
        ){
            val userScore=it.arguments?.getInt("score")

            userScore?.let{
                ResultPage(navController=navController, score= it)
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SmallGTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            MyNavigation(modifier = Modifier.padding(innerPadding))
        }
    }
}