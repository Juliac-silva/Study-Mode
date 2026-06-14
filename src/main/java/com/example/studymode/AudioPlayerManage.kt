package com.example.studymode

import android.content.Context
import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

class AudioPlayerManager(private val context: Context) {

    private val player = ExoPlayer.Builder(context).build()

    fun play(resId: Int) {
        val uri = Uri.parse("android.resource://${context.packageName}/$resId")

        val mediaItem = MediaItem.fromUri(uri)

        player.setMediaItem(mediaItem)
        player.prepare()
        player.play()
    }

    fun pause() {
        player.pause()
    }

    fun resume() {
        player.play()
    }

    fun stop() {
        player.stop()
    }

    fun seekTo(position: Long) {
        player.seekTo(position)
    }

    fun release() {
        player.release()
    }

    fun isPlaying(): Boolean {
        return player.isPlaying
    }
}