package com.example.netmediaapp;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.SeekBar;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;

public class MediaActivity extends AppCompatActivity {

    private VideoView videoPlayer;
    private MediaPlayer mediaPlayer;
    private AudioManager audioManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media);

        videoPlayer = findViewById(R.id.videoPlayer);
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.sample);
        videoPlayer.setVideoURI(videoUri);
        MediaController controller = new MediaController(this);
        controller.setAnchorView(videoPlayer);
        videoPlayer.setMediaController(controller);

        findViewById(R.id.playVideoButton).setOnClickListener(v -> videoPlayer.start());
        findViewById(R.id.pauseVideoButton).setOnClickListener(v -> videoPlayer.pause());
        findViewById(R.id.stopVideoButton).setOnClickListener(v -> videoPlayer.stopPlayback());

        mediaPlayer = MediaPlayer.create(this, R.raw.tone);
        findViewById(R.id.playAudioButton).setOnClickListener(v -> {
            if (mediaPlayer != null) mediaPlayer.start();
        });
        findViewById(R.id.pauseAudioButton).setOnClickListener(v -> {
            if (mediaPlayer != null) mediaPlayer.pause();
        });
        findViewById(R.id.stopAudioButton).setOnClickListener(v -> {
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                mediaPlayer.prepareAsync();
            }
        });

        audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        SeekBar volumeSeek = findViewById(R.id.volumeSeek);
        volumeSeek.setMax(audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC));
        volumeSeek.setProgress(audioManager.getStreamVolume(AudioManager.STREAM_MUSIC));
        volumeSeek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, progress, 0);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
