package com.example.pzapp10;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    CheckBox mw,mr,ew,er;
    Button b;
    TextView res;
    String Summary;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mr = findViewById(R.id.checkBox);
        mw = findViewById(R.id.checkBox2);
        er = findViewById(R.id.checkBox3);
        ew = findViewById(R.id.checkBox4);
        res = findViewById(R.id.textView2);
        b =findViewById(R.id.button);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Summary=" ";
                if(mr.isChecked())
                    Summary+="Dancing";
                if(mw.isChecked())
                    Summary+="Singing";
                if(er.isChecked())
                    Summary+="Swmming";
                if(ew.isChecked())
                    Summary+="Reading";
                else
                    res.setText("Your Hobbies are "+ Summary);


            }
        });

    }
}