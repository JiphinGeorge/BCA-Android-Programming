package com.example.pzapp20;

import androidx.appcompat.app.AppCompatActivity;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
public class MainActivity extends AppCompatActivity
{
    private Button startButton;
    int isOn;
    private TextView timerValue;
    private long startTime = 0L;
    private Handler customHandler = new Handler();
    long timeInMilliseconds = 0L;
    long timeSwapBuff = 0L;
    long updatedTime = 0L;
    @Override
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        isOn=0;
        timerValue = (TextView) findViewById(R.id.textView);
        startButton = (Button) findViewById(R.id.button);
        startButton.setOnClickListener(new View.OnClickListener()
        {
            public void onClick(View view)
            {
                if(isOn==0)
                {
                    startTime = SystemClock.uptimeMillis();
                    customHandler.postDelayed(updateTimerThread, 0);
                    isOn=1;
                    startButton.setText("Pause");
                }
                else
                {
                    timeSwapBuff += timeInMilliseconds;
                    customHandler.removeCallbacks(updateTimerThread);
                        isOn=0;
                    startButton.setText("Start");
                }
            }
        });
    }
    private Runnable updateTimerThread = new Runnable()
    {
        int secs,mins,milliseconds;
        public void run()
        {
            timeInMilliseconds = SystemClock.uptimeMillis() - startTime;
            updatedTime = timeSwapBuff + timeInMilliseconds;
            secs = (int) (updatedTime / 1000);
            mins = secs / 60;
            secs = secs % 60;
            milliseconds = (int) (updatedTime % 1000);
            timerValue.setText("" + mins + ":" + String.format("%02d", secs) + ":"+ String.format("%03d",milliseconds));
            customHandler.postDelayed(this, 0);
        }
    };
}