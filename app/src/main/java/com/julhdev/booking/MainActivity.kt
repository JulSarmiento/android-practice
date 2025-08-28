package com.julhdev.booking

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julhdev.booking.ui.theme.BookingTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      BookingTheme {
        Content()
      }
    }
  }
}

val items = listOf(Color.Red, Color.Green, Color.Blue, Color.Yellow, Color.Cyan, Color.Magenta)
val name: String = "Me gusta"


@Composable
fun Content() {
  var likes: Int by remember { mutableStateOf(0) }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .wrapContentSize(Alignment.Center)
      .padding(horizontal = 5.dp)
  ) {
    TextComponent("Columna1")
    Space()
    TextComponent("Columna2")
    Space()
    TextComponent("Columna3")
    Space()
    LazyRow (
      modifier = Modifier
        .fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,

    ) {
      items(items.size) { index ->
        Circle(items[index])
        Spacer(
          modifier = Modifier
            .height(10.dp)
            .size(10.dp)
        )

      }
    }
    Space()
    Row(
      modifier = Modifier
        .fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center
    ){
      Button(
        onClick = { likes++ },
        modifier = Modifier
          .padding(horizontal = 20.dp)
      ) {
        Text(text = name)
      }
      Spacer(modifier = Modifier.width(10.dp))
      Result(likes = likes)
    }
  }
}

@Composable
fun TextComponent(text: String) {
  var textColor by remember { mutableStateOf(Color.Red) }
  Text(
    text = text,
    color = textColor,
    fontWeight = FontWeight.Bold,
    fontSize = 40.sp,
    textAlign = TextAlign.Center,
    modifier = Modifier
      .background(Color.Black)
      .padding(horizontal = 30.dp)
      .fillMaxWidth()
      .clickable(
        onClick = { textColor = Color.Green }
      )
  )
}

@Composable
fun Circle(color: Color) {
  Box(
    modifier = Modifier
      .size(70.dp)
      .background(color, CircleShape)
  )
}

@Composable
fun Space() {
  Spacer(modifier = Modifier.height(10.dp))
}

@Composable
fun Result( likes: Int ) {
  Text(text = likes.toString(), fontWeight = FontWeight.Bold, fontSize = 50.sp)
}