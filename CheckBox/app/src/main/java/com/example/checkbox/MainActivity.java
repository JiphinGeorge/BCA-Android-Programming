package com.example.checkbox;

import  android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import  android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        CheckBox cb1= findViewById(R.id.checkBox);
        CheckBox cb2= findViewById(R.id.checkBox2);
        CheckBox cb3= findViewById(R.id.checkBox3);
        Button bt = findViewById(R.id.button);
        TextView tv= findViewById(R.id.textView2);
        bt.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
String summary ="";
if(cb1.isChecked())
    summary+="  swimming";
                if(cb2.isChecked())
                    summary+=" Dancing";
                if(cb3.isChecked())
                    summary+=" Reading";
tv.setText("The selected hobbies are"+summary);
            }

        });
    }
}