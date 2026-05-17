package com.example.unitconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.unitconverter.ui.theme.UnitConverterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UnitConverterApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun UnitConverterApp(modifier: Modifier = Modifier) {
    var isCelsiusToFahrenheit by remember { mutableStateOf(true) }
    var input by remember { mutableStateOf("") }




    Column(modifier = modifier.padding(20.dp)) {
        val inputValue = input.toDoubleOrNull()
        val result = if (inputValue != null) {
            if (isCelsiusToFahrenheit) {
                (inputValue * 9 / 5) + 32
            } else {
                (inputValue - 32) * 5 / 9

            }
        }else null








        Text(
            text = "Temperature Converter",
            style = MaterialTheme.typography.headlineMedium
        )



        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text(if (isCelsiusToFahrenheit) "Celsius" else "Fahrenheit") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

        )

        Spacer(modifier = Modifier.height(16.dp))



        Text( style = MaterialTheme.typography.titleLarge,
            text = if(result != null) {
                val unit = if (isCelsiusToFahrenheit) "Fahrenheit" else "Celsius"
                "$unit: %.2f".format(result)


            }else {
                "Enter a valid number"

            }

        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { isCelsiusToFahrenheit = !isCelsiusToFahrenheit }) {
            Text(if (isCelsiusToFahrenheit) "Celsius to Fahrenheit" else "Fahrenheit to Celsius")
        }














    }

}









