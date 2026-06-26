package com.skillclubacademy.ui.contact

import android.annotation.SuppressLint
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.skillclubacademy.data.Constants
import com.skillclubacademy.data.model.SocialLink
import com.skillclubacademy.ui.theme.AccentGold
import com.skillclubacademy.ui.theme.WhatsAppGreen
import com.skillclubacademy.util.IntentUtils
import androidx.compose.material.icons.filled.Share

@Composable
fun ContactScreen() {
    val context = LocalContext.current
    val socialLinks = listOf(
        SocialLink("Facebook", Constants.FACEBOOK_URL, Icons.Default.Share),
        SocialLink("Instagram", Constants.INSTAGRAM_URL, Icons.Default.Share),
        SocialLink("Twitter", Constants.TWITTER_URL, Icons.Default.Share),
        SocialLink("YouTube", Constants.YOUTUBE_URL, Icons.Default.Share)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .padding(bottom = 80.dp)
    ) {
        Text(
            text = "Contact Us",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        ContactItem(
            icon = Icons.Default.Phone,
            label = "Phone",
            value = Constants.PHONE_DISPLAY,
            onClick = { IntentUtils.openPhone(context, Constants.PHONE) }
        )

        ContactItem(
            icon = Icons.Default.Email,
            label = "Email",
            value = Constants.EMAIL,
            onClick = { IntentUtils.openEmail(context, Constants.EMAIL) }
        )

        ContactItem(
            icon = Icons.Default.LocationOn,
            label = "Location",
            value = Constants.LOCATION,
            onClick = { IntentUtils.openMaps(context, Constants.LOCATION) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { IntentUtils.openWhatsApp(context, Constants.WHATSAPP_URL) },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen)
        ) {
            Text("Chat on WhatsApp")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Follow Us",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            socialLinks.forEach { link ->
                IconButton(
                    onClick = { IntentUtils.openBrowser(context, link.url) },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = link.icon,
                        contentDescription = link.name,
                        tint = AccentGold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Enquiry Form",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            AndroidView(
                factory = { ctx ->
                    @SuppressLint("SetJavaScriptEnabled")
                    val view = WebView(ctx).apply {
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        webViewClient = WebViewClient()
                        loadUrl(Constants.ENQUIRE_URL)
                    }
                    view
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun ContactItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = label, tint = MaterialTheme.colorScheme.primary)
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            }
        }
    }
}
