package com.example.lab1_compose

import android.os.Bundle
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab1_compose.ui.theme.Lab1composeTheme
import androidx.compose.material3.TextField
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab1composeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding ->
                    Screen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Screen(modifier: Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
        ,horizontalAlignment = Alignment.CenterHorizontally
    ){
        //  TopBar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF00695C))
                .padding(25.dp)
        ) {
            Text(
                text = "Kotlin + Compose",
                color = Color.White,
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        Image(
            painter = painterResource(id = R.drawable.study),
            contentDescription = "Study Image",
            modifier = Modifier
                .size(200.dp)
                .padding(20.dp)
        )

        Spacer(modifier = Modifier.height(40.dp))

        // BUTTONS
        Column(
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(40.dp)) {
                Box(
                    modifier = Modifier
                        .width(120.dp)
                        .fillMaxWidth()
                        .background(Color(0xFFBDBDBD), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text(
                        text = "BUTTON",
                        color = Color.White,
                        fontSize = 20.sp
                    )
                }
                Box(
                    modifier = Modifier
                        .width(120.dp)
                        .fillMaxWidth()
                        .background(Color(0xFFBDBDBD), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text(
                        text = "BUTTON",
                        color = Color.White,
                        fontSize = 20.sp
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(40.dp)) {
                Box(
                    modifier = Modifier
                        .width(120.dp)
                        .fillMaxWidth()
                        .background(Color(0xFFBDBDBD), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text(
                        text = "BUTTON",
                        color = Color.White,
                        fontSize = 20.sp
                    )
                }
                Box(
                    modifier = Modifier
                        .width(120.dp)
                        .fillMaxWidth()
                        .background(Color(0xFFBDBDBD), RoundedCornerShape(8.dp))
                        .padding(10.dp)
                ) {
                    Text(
                        text = "BUTTON",
                        color = Color.White,
                        fontSize = 20.sp
                    )
                }
            }
        }


        Spacer(modifier = Modifier.height(40.dp))



        var text by remember { mutableStateOf("") }
        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Email") }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab1composeTheme {
        Screen( Modifier)
    }
}