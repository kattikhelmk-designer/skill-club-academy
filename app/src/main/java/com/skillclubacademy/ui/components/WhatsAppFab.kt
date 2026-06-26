package com.skillclubacademy.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.skillclubacademy.data.Constants
import com.skillclubacademy.ui.theme.WhatsAppGreen
import com.skillclubacademy.util.IntentUtils

@Composable
fun WhatsAppFab(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    FloatingActionButton(
        onClick = { IntentUtils.openWhatsApp(context, Constants.WHATSAPP_URL) },
        modifier = modifier.padding(16.dp),
        shape = CircleShape,
        containerColor = WhatsAppGreen,
        contentColor = MaterialTheme.colorScheme.onPrimary
    ) {
        Icon(
            imageVector = Icons.Default.Chat,
            contentDescription = "Contact on WhatsApp"
        )
    }
}
