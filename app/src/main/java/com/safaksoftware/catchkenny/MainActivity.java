package com.safaksoftware.catchkenny;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {


    private static final long _duration = 10000;
    private static final long _interval = 500;
    private static final long _steps = _duration / _interval;

    private int _currentStep = 0;

    private CountDownTimer _countDownTimer;
    private final Random _random = new Random();
    private ImageView _kenny;
    private TextView _timerView;
    private TextView _scoreView;
    private int _score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ConstraintLayout constraintLayout = findViewById(R.id.field);

        _kenny = findViewById(R.id.kenny);
        _timerView = findViewById(R.id.timerTextView);
        _scoreView = findViewById(R.id.scoreTextView);

        _countDownTimer = new CountDownTimer(_duration, _interval) {
            @Override
            public void onFinish() {

            }

            @SuppressLint("DefaultLocale")
            @Override
            public void onTick(long l) {
                _currentStep++;
                _timerView.setText(String.format("Timer : %d", l / 1000));

                _kenny.setX((constraintLayout.getWidth() - _kenny.getWidth()) * _random.nextFloat());
                _kenny.setY((constraintLayout.getHeight() - _kenny.getHeight()) * _random.nextFloat());
            }
        };

        _countDownTimer.start();
    }

    @SuppressLint("DefaultLocale")
    public void increaseScore(View view){
        if(_currentStep >= _steps) return;
        _score++;
        _scoreView.setText(String.format("Score : %d", _score));
    }

    @SuppressLint("DefaultLocale")
    public void refresh(View view){
        _score = 0;
        _scoreView.setText(String.format("Score : %d", _score));
        _currentStep = 0;
        _timerView.setText(String.format("Timer : %d", _duration));
        _countDownTimer.cancel();
        _countDownTimer.start();
    }

}