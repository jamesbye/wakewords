package com.example.wakewords.io
import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.os.Build
import android.os.IBinder
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.wakewords.R
import org.tensorflow.lite.Interpreter
import org.tensorflow.lite.support.common.FileUtil
import java.nio.ByteBuffer

class NewService : Service() {
    val CHANNEL_ID = "channelID"
    val CHANNEL_NAME = "channelNames"

    val NOTIFICATION_ID = 0

    private var interpreter: Interpreter? = null

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {


        createNotificationsChannel()

        createInterpreter()

        val notification = NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Notification Running")
            .setContentText("Text")
            .setSmallIcon(R.drawable.ic_launcher_background)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        val notificationManager = NotificationManagerCompat.from(this)

        notificationManager.notify(NOTIFICATION_ID,notification)

        return START_STICKY
    }

    override fun onDestroy() {
        val notificationManager = NotificationManagerCompat.from(this)
        notificationManager.cancel(NOTIFICATION_ID)
        super.onDestroy()
    }

    override fun onBind(intent: Intent): IBinder? {
        return null
    }

    fun createNotificationsChannel(){
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel = NotificationChannel(CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)

        }
    }

    private fun createInterpreter() {

        val TFLITE_MODEL_NAME = "simple_keywords_model.tflite"//should be in assets folder


        val tfLiteOptions = Interpreter.Options()//can be configure to use GPUDelegate
        interpreter = Interpreter(FileUtil.loadMappedFile(this, TFLITE_MODEL_NAME), tfLiteOptions)
    }

    private fun runInference(inputArray: Array<Array<Array<IntArray>>>): Array<FloatArray> {
        val outputArr = Array(1) {
            FloatArray(8)
        }

        val byteBuffer = null
        interpreter?.run(byteBuffer, outputArr)
        return outputArr
    }

    @RequiresPermission(Manifest.permission.RECORD_AUDIO)
    private fun listenForWakeWord(){


        val ar = AudioRecord(
            MediaRecorder.AudioSource.VOICE_RECOGNITION,
            16000,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            6400,
        )

        val spectogram = get_spectogram(get_waveform("com/example/wakewords/assets/00f0204f_nohash_0.wav"))

    }


}