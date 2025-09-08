package com.example.bmicalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.nio.file.WatchEvent
import com.example.bmicalculator.ui.theme.BmiCalculatorTheme




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BmiCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.padding(it)){
                        BMIScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun  BMIScreen () {
    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }
    var bmi by remember { mutableStateOf("") }
    var weightError by remember { mutableStateOf(false) }
    var heightError by remember { mutableStateOf(false) }
    var bmishow by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = "BMI Calculator", fontSize = 24.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Image(
            modifier = Modifier.size(128.dp),
            painter = painterResource(id = R.drawable.bmi1),
            contentDescription = "BMI",
        )
        OutlinedTextField(
            isError = weightError,
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Weight (kg)") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            isError = heightError,
            leadingIcon = { Icon(Icons.Default.Check, contentDescription = null) },
            value = height,
            onValueChange = { height = it },
            label = { Text("Height (cm)") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button (
            onClick = {
                if (weight.isBlank() || weight.toFloatOrNull()==null) {
                    weightError = true
                } else if (height.isBlank() || height.toFloatOrNull()==null) {
                    weightError = false
                    heightError = true
                } else {
                    weightError = false ; heightError = false
                    val weightValue = weight.toFloat()
                    val heightValue = height.toFloat() / 100
                    bmi = (weightValue / (heightValue * heightValue)).toString()
                    bmishow = Bmishow(weightValue / (heightValue * heightValue))
                }

            },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Icon(Icons.Filled.Search, contentDescription = null)
            Spacer(modifier = Modifier.size(4.dp))
            Text("Calculate BMI")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Your BMI is $bmi",
            fontSize = 24.sp,
            color = Color.Blue,
        )
        Text(
            text = bmishow,
            fontSize = 24.sp,
            color = Color.White,
        )


    }

}
fun Bmishow (bmi: Float): String {
    return when {
        bmi < 18.5 -> "น้ำหนักต่ำกว่าเกณฑ์มาตรฐาน"
        bmi <= 22.9 -> "ปกติ (สุขภาพดี)"
        bmi <= 24.9 -> "น้ำหนักเกิน"
        bmi <= 29.9 -> "อ้วนระดับ 1"
        else -> "อ้วนระดับ 2"
    }
}


