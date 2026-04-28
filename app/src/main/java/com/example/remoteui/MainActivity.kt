package com.example.remoteui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.remoteui.ui.theme.RemoteUiTheme
import kotlinx.serialization.json.Json

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RemoteUiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
                        RemoteUiDemo()
                    }
                }
            }
        }
    }
}

@Composable
fun RemoteUiDemo() {
    val context = LocalContext.current
    
    // This JSON represents what your Serverless Function would return.
    // Changing this JSON on the server changes the app's UI without a Play Store update!
    val jsonResponse = """
        {
            "type": "com.example.remoteui.RemoteUiComponent.Column",
            "children": [
                {
                    "type": "com.example.remoteui.RemoteUiComponent.Text",
                    "content": "Welcome to Serverless UI!",
                    "fontSize": 28
                },
                {
                    "type": "com.example.remoteui.RemoteUiComponent.Text",
                    "content": "I am a layout generated from JSON data.",
                    "fontSize": 16
                },
                {
                    "type": "com.example.remoteui.RemoteUiComponent.Button",
                    "text": "Trigger Remote Action",
                    "action": "show_toast"
                }
            ]
        }
    """.trimIndent()

    val remoteComponent = remember(jsonResponse) {
        try {
            Json.decodeFromString<RemoteUiComponent>(jsonResponse)
        } catch (e: Exception) {
            RemoteUiComponent.Text("Error: ${e.message}")
        }
    }

    RemoteUiRenderer(component = remoteComponent) { action ->
        if (action == "show_toast") {
            Toast.makeText(context, "Cloud-controlled button clicked!", Toast.LENGTH_SHORT).show()
        }
    }
}
