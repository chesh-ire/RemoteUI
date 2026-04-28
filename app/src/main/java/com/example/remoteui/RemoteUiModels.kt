package com.example.remoteui

import kotlinx.serialization.Serializable

@Serializable
sealed class RemoteUiComponent {
    @Serializable
    data class Text(val content: String, val fontSize: Int = 16) : RemoteUiComponent()

    @Serializable
    data class Button(val text: String, val action: String) : RemoteUiComponent()

    @Serializable
    data class Column(val children: List<RemoteUiComponent>) : RemoteUiComponent()
}
