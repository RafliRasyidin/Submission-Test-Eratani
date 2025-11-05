package com.eratani.heartbeat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.eratani.heartbeat.ui.theme.HeartBeatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HeartBeatTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HeartBeatScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun HeartBeatScreen(
    modifier: Modifier = Modifier
) {
    var bpm by remember { mutableFloatStateOf(60f) }
    val scale = remember { Animatable(1.0f) }

    LaunchedEffect(bpm) {

        val halfCycleMillis = (30_000 / bpm).toInt()
        while (true) {
            scale.animateTo(
                targetValue = 1.3f,
                animationSpec = tween(
                    durationMillis = halfCycleMillis,
                    easing = LinearEasing
                )
            )
            scale.animateTo(
                targetValue = 1.0f,
                animationSpec = tween(
                    durationMillis = halfCycleMillis,
                    easing = LinearEasing
                )
            )
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(Modifier.weight(1F))
        Icon(
            imageVector = ImageVector.vectorResource(R.drawable.ic_heart),
            modifier = Modifier
                .size(150.dp)
                .scale(scale.value)
                .align(Alignment.CenterHorizontally),
            contentDescription = null,
            tint = Color.Red
        )
        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_heart_minus),
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.width(16.dp))
            Slider(
                value = bpm,
                onValueChange = { newValue ->
                    bpm = newValue
                },
                modifier = Modifier.weight(1f),
                valueRange = 30f..200f,
            )
            Spacer(Modifier.width(16.dp))
            Icon(
                imageVector = ImageVector.vectorResource(R.drawable.ic_heart_plus),
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = bpm.toInt().toString() + " BPM",
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.weight(1F))
    }
}

@Preview(showBackground = true)
@Composable
fun HeartBeatScreenPreview() {
    HeartBeatTheme {
        HeartBeatScreen()
    }
}