package com.example.radiobutton;

import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RadioGroup rg = findViewById(R.id.radiogroup);
        RadioButton rb1 =findViewById(R.id.radioButton);
        RadioButton rb2 =findViewById(R.id.radioButton2);
        RadioButton rb3 =findViewById(R.id.radioButton3);
        TextView tv = findViewById(R.id.textView2);
        rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(){
            @Override
            public void onCheckedChanged(RadioGroup radiogroup ,int i){
                if(rb1.isChecked())
                    tv.setText("YOu are a Male");
                if (rb2.isChecked())
                    tv.setText("you are a female");
                if(rb3.isChecked())
                    tv.setText("u belong to others");
            }
        });
    }
}