package com.example.jetpackcomposemissionandroid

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
import com.example.jetpackcomposemissionandroid.jetpackcompose.AlertDialogExample
import com.example.jetpackcomposemissionandroid.jetpackcompose.ButtonExample
import com.example.jetpackcomposemissionandroid.jetpackcompose.C10_navigation.LoginScreenUI
import com.example.jetpackcomposemissionandroid.jetpackcompose.C10_navigation.NavGraph
import com.example.jetpackcomposemissionandroid.jetpackcompose.C12_Scaffold.MyScreen
import com.example.jetpackcomposemissionandroid.jetpackcompose.C13_Navigation_Bar.MyNavBar
import com.example.jetpackcomposemissionandroid.jetpackcompose.C13_Navigation_Bar.NavBarHomeScreen
import com.example.jetpackcomposemissionandroid.jetpackcompose.C13_Navigation_Bar.NavBarNavigation
import com.example.jetpackcomposemissionandroid.jetpackcompose.LazyColumnExample
import com.example.jetpackcomposemissionandroid.jetpackcompose.LoginScreen
import com.example.jetpackcomposemissionandroid.jetpackcompose.NestedLazyLists
import com.example.jetpackcomposemissionandroid.jetpackcompose.RememberSaveableExample
import com.example.jetpackcomposemissionandroid.jetpackcompose.StateManagementExample
import com.example.jetpackcomposemissionandroid.jetpackcompose.TextFieldExample
import com.example.jetpackcomposemissionandroid.ui.theme.JetpackcomposeMissionAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackcomposeMissionAndroidTheme{

                NavBarNavigation()
                }
            }
        }
    }


