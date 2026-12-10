package com.example.wlasnosccziocnki;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int index = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        SeekBar bar = findViewById(R.id.bar);
        TextView cytat = findViewById(R.id.cytat);
        TextView rozmiar = findViewById(R.id.rozmiar);
        Button next = findViewById(R.id.next);
        cytat.setTextSize(bar.getProgress());
        rozmiar.setText("Rozmiar:" + bar.getProgress());
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                cytat.setTextSize(bar.getProgress());
                rozmiar.setText("Rozmiar:" + bar.getProgress());
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
        String[] cytaty = {"Dzień dobry", "Good morning", "Buenos Dias"};

        next.setOnClickListener(v -> {
            index++;
            if (index == cytaty.length) {
                index = 0;
            }
            cytat.setText(cytaty[index]);
        });
    }
}