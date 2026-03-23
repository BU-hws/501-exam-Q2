package com.example.exam_q2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel

class MainActivity : ComponentActivity() {

    // Create the ViewModel in the Activity
    private val counterViewModel: CounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    CounterScreen(counterViewModel)
                }
            }
        }
    }
}

class CounterViewModel : ViewModel() {
    // Store the counter state in the ViewModel
    var count by mutableIntStateOf(0)
        private set

    // Increase the count by 1
    fun incrementCount() {
        count++
    }
}

@Composable
fun CounterScreen(counterViewModel: CounterViewModel) {
    // Read the state from the ViewModel
    val count = counterViewModel.count

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Count: $count")

        Button(
            onClick = {
                // Call the ViewModel function
                counterViewModel.incrementCount()
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Increment")
        }
    }
}