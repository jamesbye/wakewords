package com.example.wakewords.io
import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.view.View
import com.jlibrosa.audio.JLibrosa
import org.apache.commons.math3.complex.Complex

fun get_waveform  (path: String): FloatArray {
    val defaultSampleRate =  -1 //-1 value implies the method to use default sample rate

    val defaultAudioDuration = -1 //-1 value implies the method to process complete audio duration


    var jLibrosa: JLibrosa = JLibrosa();
    //val audioFeatureValues: FloatArray = jLibrosa.loadAndRead(audioFilePath, defaultSampleRate, defaultAudioDuration)
    val audioFeatureValues: FloatArray = jLibrosa.loadAndRead(
        path,
        defaultSampleRate,
        defaultAudioDuration
    )
    return audioFeatureValues
}

fun get_spectogram(waveform: FloatArray): Array<Array<Double>> {
    val jl = JLibrosa()
    var spectrogram = jl.generateSTFTFeatures(waveform,16000,128)

    val absolute = spectrogram.map { it.map{it.abs()}.toTypedArray() }.toTypedArray()

    return absolute

}

fun spectogram_to_bitmap(absolute : Array<Array<Double>>){

    val width = absolute.size
    val height = absolute[0].size
    val colors = null
    println("Spectogram width: $width height: $height")

    for (x in absolute){
        for (y in x){

        }
    }

    val image = Bitmap.createBitmap()

}



