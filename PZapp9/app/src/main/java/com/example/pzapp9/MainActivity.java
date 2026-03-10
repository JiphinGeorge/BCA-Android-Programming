package com.example.pzapp9;

import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    RadioButton rm,rf,rt;
    RadioGroup rg;
    TextView t;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        rm = findViewById(R.id.radioButton);
        rf = findViewById(R.id.radioButton2);
        rt=findViewById(R.id.radioButton4);
        t = findViewById(R.id.textView);
        rg = findViewById(R.id.radioGroup2);
        rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if(rm.isChecked())
                    t.setText("You are a  Man");
                if(rf.isChecked())
                    t.setText("You are a Women");
                if(rt.isChecked())
                    t.setText("");

            }
        });
    }
}