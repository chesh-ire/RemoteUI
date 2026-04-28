package com.example.remoteui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp

@Composable
fun RemoteUiRenderer(component: RemoteUiComponent, onAction: (String) -> Unit) {
    when (component) {
        is RemoteUiComponent.Text -> {
            Text(
                text = component.content,
                fontSize = component.fontSize.sp
            )
        }
        is RemoteUiComponent.Button -> {
            Button(onClick = { onAction(component.action) }) {
                Text(text = component.text)
            }
        }
        is RemoteUiComponent.Column -> {
            Column {
                component.children.forEach { child ->
                    RemoteUiRenderer(component = child, onAction = onAction)
                }
            }
        }
    }
}
