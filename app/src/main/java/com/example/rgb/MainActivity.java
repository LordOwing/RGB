package com.example.rgb;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.SeekBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private SeekBar red, green, blue;
private int r=0,g=0,b=0;
private View view;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        red = findViewById(R.id.red);
        blue = findViewById(R.id.blue);
        green = findViewById(R.id.green);
        view = findViewById(R.id.bg);

        red.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                r = progress;

                view.setBackgroundColor(Color.rgb(r,g,b));

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Opcjonalne: np. zmiana koloru na czas przesuwania
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Opcjonalne: np. zapisanie ustawienia do bazy
            }
        });
        green.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                g = progress;
                view.setBackgroundColor(Color.rgb(r,g,b));

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Opcjonalne: np. zmiana koloru na czas przesuwania
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Opcjonalne: np. zapisanie ustawienia do bazy
            }
        });
        blue.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                b = progress;

                view.setBackgroundColor(Color.rgb(r,g,b));

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // Opcjonalne: np. zmiana koloru na czas przesuwania
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // Opcjonalne: np. zapisanie ustawienia do bazy
            }
        });
    }
}