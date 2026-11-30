package com.app.whatsappdirect

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.net.URLEncoder

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WhatsAppDirectTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    WhatsAppDirectScreen(onSend = ::sendMessage)
                }
            }
        }
    }

    private fun sendMessage(
        number: String,
        message: String,
    ) {
        if (number.isNotEmpty() && message.isNotEmpty()) {
            val url =
                "https://api.whatsapp.com/send?phone=" + number +
                    "&text=" + URLEncoder.encode(message, "UTF-8")
            val intent =
                Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse(url)
                    setPackage("com.whatsapp")
                }
            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            }
        } else {
            Toast.makeText(this, getString(R.string.error_empty_fields), Toast.LENGTH_LONG).show()
        }
    }
}

@Composable
fun WhatsAppDirectScreen(onSend: (String, String) -> Unit) {
    var number by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF09700D), Color(0xFF00FF0A)),
                    ),
                ).windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        OutlinedTextField(
            value = number,
            onValueChange = { number = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.hint_phone)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.hint_message)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = { onSend(number, message) }) {
            Text(stringResource(R.string.action_send))
        }

        Spacer(Modifier.weight(1f))

        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Fit,
        )
    }
}

private val WhatsAppDirectColors =
    lightColorScheme(
        primary = Color(0xFF09700D),
        onPrimary = Color.White,
        secondary = Color(0xFF00FF0A),
        onSecondary = Color.Black,
        background = Color(0xFF00FF0A),
        onBackground = Color.Black,
        surface = Color.White,
        onSurface = Color.Black,
    )

@Composable
fun WhatsAppDirectTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = WhatsAppDirectColors, content = content)
}

@Preview(showBackground = true)
@Composable
private fun WhatsAppDirectScreenPreview() {
    WhatsAppDirectTheme {
        WhatsAppDirectScreen(onSend = { _, _ -> })
    }
}
