package com.example.pzapp7;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText e;
    Button b;
    TextView t;
    int ans =0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        e=findViewById(R.id.editTextNumber);
        b=findViewById(R.id.button);
        t=findViewById(R.id.textView);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StringBuffer temp =new StringBuffer();
                String num = e.getText().toString();
                int n = Integer.parseInt(num);

                for(int i=1;i<=10;i++){
                    ans=(i*n);
                    temp.append(i+" x " + n +" = " + ans + "\n");
                    t.setText(temp);
                }
            }
        });
    }
}