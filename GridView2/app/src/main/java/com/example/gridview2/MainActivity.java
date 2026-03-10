package com.example.gridview2;

import android.Manifest;
import android.content.ContentResolver;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_READ_CONTACTS_PERMISSION = 1;
    private ArrayList<String> contactNames = new ArrayList<>();  // List to store contact names

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Check permission to read contacts
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)== PackageManager.PERMISSION_GRANTED) {
            getContactNames();
        } else {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_CONTACTS},REQUEST_READ_CONTACTS_PERMISSION);
        }

        // Initialize GridView and set the adapter
        GridView gridView = findViewById(R.id.gridView);
        gridView.setAdapter(new BaseAdapter() {
            @Override
            public int getCount() {
                return contactNames.size();  // Return the number of contact names
            }

            @Override
            public Object getItem(int position) {
                return contactNames.get(position);  // Return the contact name at a given position
            }

            @Override
            public long getItemId(int position) {
                return position;
            }

            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    TextView textView = new TextView(MainActivity.this);
                    textView.setPadding(20, 20, 20, 20);
                    textView.setTextSize(18);
                    textView.setText(contactNames.get(position));  // Set the contact name to TextView
                    return textView;
                } else {
                    TextView textView = (TextView) convertView;
                    textView.setText(contactNames.get(position));
                    return textView;
                }
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode,permissions,grantResults);
        if (requestCode == REQUEST_READ_CONTACTS_PERMISSION && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            getContactNames();
        } else {
            Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show();
        }
    }

    private void getContactNames() {
        ContentResolver contentResolver = getContentResolver();
        try (android.database.Cursor cursor = contentResolver.query(
                ContactsContract.Contacts.CONTENT_URI,
                new String[]{ContactsContract.Contacts.DISPLAY_NAME},
                null, null, null)) {

            if (cursor != null) {
                while (cursor.moveToNext()) {
                    String contactName = cursor.getString(cursor.getColumnIndexOrThrow(ContactsContract.Contacts.DISPLAY_NAME));
                    contactNames.add(contactName);
                }

                // Notify the adapter that data has changed so it updates the GridView
                ((BaseAdapter) ((GridView) findViewById(R.id.gridView)).getAdapter()).notifyDataSetChanged();
            }
        }
    }
}