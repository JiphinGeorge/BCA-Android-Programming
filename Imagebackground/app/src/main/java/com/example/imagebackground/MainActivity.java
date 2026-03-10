package com.example.imagebackground;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    ImageView img;
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        img=findViewById(R.id.imageView);
        Button btn = findViewById(R.id.button);
        Button btn2= findViewById(R.id.button2);
        Button btn3= findViewById(R.id.button3);
btn.setOnClickListener(this);
btn2.setOnClickListener(this);
btn3.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
int id = view.getId();
if (id==R.id.button)
    img.setImageResource(R.drawable.registration_containerimg);
else if (id==R.id.button2)
    img.setImageResource(R.drawable.feedbackbackground);
else
    img.setImageResource(R.drawable.loginbg);
    }
}