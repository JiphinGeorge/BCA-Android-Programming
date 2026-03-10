package com.example.pzapp12;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button bt = findViewById(R.id.button);
        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder bu = new AlertDialog.Builder(MainActivity.this);
                bu.setCancelable(true);
                bu.setMessage("This is an Alert Message");
                bu.setPositiveButton("Ok", (dialog, which) -> Toast.makeText(MainActivity.this,"YOU cLICKEDD OKKKK",Toast.LENGTH_LONG).show());
                bu.setNegativeButton("Cancel",(dialog, which) -> Toast.makeText(MainActivity.this,"YOU cLICKEDD canceled",Toast.LENGTH_LONG).show());

                AlertDialog al = bu.create();
                al.show();
            }
        });
    }
}