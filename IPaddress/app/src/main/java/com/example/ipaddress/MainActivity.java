package com.example.ipaddress;

import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.format.Formatter;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button btn = findViewById(R.id.button);
        TextView tv = findViewById(R.id.textview);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                WifiManager wn = (WifiManager) getApplicationContext().getSystemService(WIFI_SERVICE);
                String ip= Formatter.formatIpAddress(wn.getConnectionInfo().getIpAddress());
                tv.setText("address is "+ip);
            }
        });
    }
}