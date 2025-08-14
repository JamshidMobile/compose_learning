package com.example.firstcomposeproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.CombinedModifier
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firstcomposeproject.ui.theme.FirstComposeProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstComposeProjectTheme {
                InstaCard()
            }
        }
    }
}

@Preview(showBackground = true,showSystemUi = true)
@Composable
fun InstaCard() {
    FirstComposeProjectTheme {
            Column {
                Box(modifier = Modifier.size(36.dp)){

                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.background)
                        .padding(16.dp)
                        .border(width = 1.dp, shape = RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp, bottomStart = 4.dp, bottomEnd = 4.dp), color = Color.Black)

                ){
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                    ){
                        Row(
                            modifier = Modifier
                                .padding(all = 16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .background(Color.Green)
                            )
                            repeat(3){
                                Column(
                                    modifier = Modifier
                                        .weight(1f),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ){
                                    Box(modifier = Modifier.size(height = 24.dp, width = 80.dp).background(Color.Cyan).padding(16.dp))
                                    Box(modifier = Modifier.size(height = 8.dp, width = 80.dp).background(Color.White).padding(16.dp))
                                    Box(modifier = Modifier.size(height = 12.dp, width = 60.dp).background(Color.Cyan).padding(16.dp))
                                }
                            }
                        }
                        Box(modifier = CombinedModifier(outer = Modifier.fillMaxWidth(), inner = Modifier.padding(start = 16.dp, end = 16.dp)).size(height = 24.dp, width = 80.dp).background(Color.Cyan).padding(16.dp))
                    }
                }

            }

    }
}