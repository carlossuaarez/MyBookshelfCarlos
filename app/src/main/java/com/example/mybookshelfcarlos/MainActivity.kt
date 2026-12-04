package com.example.mybookshelfcarlos
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mybookshelfcarlos.navigation.NavigationWrapper
import com.example.mybookshelfcarlos.ui.theme.MyBookshelfTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyBookshelfTheme {
                NavigationWrapper()
            }
        }
    }
}
