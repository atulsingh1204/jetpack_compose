package com.atul.jetpackcomposesample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {

            BirthdayGreetingCard("Happy Birthday", "Atul",
                modifier = Modifier
                    .background(Color.Cyan)
                    .shadow( 10.dp, shape = RoundedCornerShape(10.dp))
                    .padding(10.dp)
            )

        }
    }

    @Preview(showBackground = true)
    @Composable
    fun BirthdayGreetingCard(msg: String = "", from: String ="", modifier: Modifier = Modifier){

        Column(modifier = modifier
            )  {

            Text(
                text = msg,
                fontSize = 120.sp,
                color = Color.Black,
                fontFamily = FontFamily.Cursive
            )

            Text(
                text = "From " +from,
                fontSize = 30.sp,
                color = Color.Black,
                fontFamily = FontFamily.Cursive,
            )
        }
    }
}