package com.example.alertbox;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btn = findViewById(R.id.button);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder bu = new AlertDialog.Builder(MainActivity.this);
                bu.setCancelable(true);
                bu.setMessage("this is an alert");
                bu.setPositiveButton("okay",null);
                bu.setNegativeButton("pods",null);
                AlertDialog al = bu.create();
                al.show();
            }
        });
    }
}