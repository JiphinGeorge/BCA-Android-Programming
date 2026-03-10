package com.example.addtwonumbers;
import android.os.Bundle;
import android.view.View;
import  android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TextView tv = findViewById(R.id.textView);
        EditText ed1 = findViewById(R.id.editTextText);
        EditText ed2= findViewById(R.id.editTextText2);
        Button btn = findViewById(R.id.button);
        btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                int a=Integer.parseInt(ed1.getText().toString());
                int b=Integer.parseInt(ed2.getText().toString());
                int sum=a+b;
                tv.setText("Sum is "+sum);
            }
        });

    }
}