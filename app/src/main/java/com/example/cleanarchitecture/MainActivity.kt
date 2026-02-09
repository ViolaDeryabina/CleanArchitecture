package com.example.cleanarchitecture

import UserScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.service.UserViewModel
import com.example.service.UserViewModelFactory
import java.net.InetAddress

class MainActivity : ComponentActivity() {

    private val viewModel: UserViewModel by viewModels {
        UserViewModelFactory()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                UserScreen()
            }
        }
    }
}

@Composable
fun NetworkTestScreen() {
    var networkStatus by remember { mutableStateOf("Testing...") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {
            networkStatus = testNetwork()
        }) {
            Text("Test Network")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(networkStatus)
    }
}

fun testNetwork(): String {
    return try {
        val addresses = InetAddress.getAllByName("jsonplaceholder.typicode.com")
        "Found ${addresses.size} IP addresses:\n" +
                addresses.joinToString("\n") {
                    " - ${it.hostAddress} (IPv${if (it.address.size == 4) "4" else "6"})"
                }
    } catch (e: Exception) {
        "Error: ${e.message}"
    }
}



