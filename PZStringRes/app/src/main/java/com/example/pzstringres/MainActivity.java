package com.example.stringresourcesdemo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView stringListView = findViewById(R.id.string_list_view);

        List<String> stringList = new ArrayList<>();

        stringList.add(getString(R.string.single_string));
        String[] stringArray = getResources().getStringArray(R.array.string_array);
        for (String item : stringArray) {
            stringList.add(item);
        }

        int messageCount = 3;
        String pluralString = getResources().getQuantityString(R.plurals.quantity_string, messageCount, messageCount);
        stringList.add(pluralString);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, stringList);
        stringListView.setAdapter(adapter);
    }
}
