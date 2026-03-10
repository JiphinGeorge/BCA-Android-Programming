package com.example.pzapp17;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button b = findViewById(R.id.button);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ShowDateTimeDialog DT = new ShowDateTimeDialog();
                DT.show(getSupportFragmentManager(),null);

            }
        });
    }
    public static class ShowDateTimeDialog extends DialogFragment
    {
        @Override
        public Dialog onCreateDialog(Bundle savedInstanceState)
        {
            Calendar c= Calendar.getInstance();
            SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yyy HH:mm:ss");
            String strDate=sdf.format(c.getTime());
            AlertDialog.Builder builder=new AlertDialog.Builder(getActivity());
            builder.setTitle("Date and Time");
            builder.setMessage(strDate);
            builder.setNeutralButton("OK",null);
            return builder.create();
        }
}}