package com.littlepuzzleworld.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import com.littlepuzzleworld.R

class AudioManager @JvmOverloads constructor(context: Context) {
    private val soundPool: SoundPool
    private var clickSoundId = 0
    private var placeSoundId = 0
    private var correctSoundId = 0
    private var wrongSoundId = 0
    private var completeSoundId = 0
    private var volume: Float = 1.0f
    private var isMuted = false

    init {
        val attributes = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_GAME)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        soundPool = SoundPool.Builder().setMaxStreams(8).setAudioAttributes(attributes).build()
        clickSoundId = soundPool.load(context, R.raw.sfx_click, 1)
        placeSoundId = soundPool.load(context, R.raw.sfx_place, 1)
        correctSoundId = soundPool.load(context, R.raw.sfx_correct, 1)
        wrongSoundId = soundPool.load(context, R.raw.sfx_wrong, 1)
        completeSoundId = soundPool.load(context, R.raw.sfx_complete, 1)
    }

    fun setVolume(volume: Float) {
        this.volume = volume.coerceIn(0f, 1f)
    }

    fun setMuted(muted: Boolean) {
        isMuted = muted
    }

    fun playClick() = playSound(clickSoundId)
    fun playPlace() = playSound(placeSoundId)
    fun playCorrect() = playSound(correctSoundId)
    fun playWrong() = playSound(wrongSoundId)
    fun playComplete() = playSound(completeSoundId)

    private fun playSound(soundId: Int) {
        if (isMuted || soundId == 0) return
        soundPool.play(soundId, volume, volume, 1, 0, 1f)
    }

    fun release() {
        soundPool.release()
    }
}
