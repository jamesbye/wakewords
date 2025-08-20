package com.example.wakewords

import android.Manifest
import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.wakewords.ui.theme.WakeWordsTheme
import com.example.wakewords.io.NewService
import com.example.wakewords.io.get_spectogram
import com.example.wakewords.io.get_waveform

class MainActivity : ComponentActivity() {



    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WakeWordsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    innerPadding ->

                    Greeting(
                        context = this,
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }


    }

    override fun onDestroy() {
        stopService(Intent(this, NewService::class.java ))
        super.onDestroy()
    }


}

fun btnClickStartService(context: Context){
    context.startService(Intent(context, NewService::class.java))
}

fun btnClickStopService(context: Context){
    context.stopService(Intent(context, NewService::class.java ))
}

@RequiresPermission(Manifest.permission.RECORD_AUDIO)
fun record(){
    val ar = AudioRecord(
        MediaRecorder.AudioSource.VOICE_RECOGNITION,
        16000,
        AudioFormat.CHANNEL_IN_MONO,
        AudioFormat.ENCODING_PCM_16BIT,
        6400,
    )

    val waveform = get_waveform("com/example/wakewords/assets/00f0204f_nohash_0.wav")
    val spectogram = get_spectogram(waveform)


}
@SuppressLint("MissingPermission")
@Composable
fun Greeting(context: Context,name: String, modifier: Modifier = Modifier) {
    Column(

        modifier = Modifier
            .fillMaxSize()
            .size(100.dp)
        ,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Hello $name!",
            modifier = modifier.padding(10.dp),
            );
        Button(
            onClick = { btnClickStartService(context)},
            modifier = modifier.padding(10.dp)
        ) {
            Text(text = "Start Service")
        };
        Button(
            onClick = { btnClickStopService(context)},
            modifier = modifier.padding(10.dp)
        ) {
            Text(text = "Stop Service")
        };
        Button(
            onClick = { record()},
            modifier = modifier.padding(10.dp)
        ) {
            Text(text = "Record")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WakeWordsTheme {
        Greeting(
            name = "Android",
            context = TODO(),
            modifier = TODO()
        )
    }
}