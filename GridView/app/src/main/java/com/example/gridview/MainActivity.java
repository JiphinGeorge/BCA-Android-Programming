package com.example.gridview;
import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.gridview.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final int REQUEST_READ_CONTACTS = 100; // Request code for permissions
    private GridView gv;
    private List<String> contactList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize list and GridView
        contactList = new ArrayList<>();
        gv = findViewById(R.id.gridview);

        // Check and request permission
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
                == PackageManager.PERMISSION_GRANTED) {
            // Permission already granted; fetch contacts
            fetchContacts();
        } else {
            // Request the permission
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.READ_CONTACTS},
                    REQUEST_READ_CONTACTS
            );
        }
    }

    // Fetch contacts and populate GridView
    private void fetchContacts() {
        Cursor cursor = getContentResolver().query(
                ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                new String[]{
                        ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                        ContactsContract.CommonDataKinds.Phone.NUMBER
                },
                null,
                null,
                null
        );

        if (cursor != null) {
            try {
                int nameIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME);
                int phoneIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);

                if (nameIndex != -1 && phoneIndex != -1) {
                    while (cursor.moveToNext()) {
                        String name = cursor.getString(nameIndex);
                        String phone = cursor.getString(phoneIndex);
                        contactList.add(name + " - " + phone); // Format: Name - Phone Number
                    }
                }
            } catch (Exception e) {
                Log.e("MainActivity", "Error fetching contacts", e);
            } finally {
                cursor.close(); // Close the cursor to prevent memory leaks
            }
        } else {
            Toast.makeText(this, "No contacts found", Toast.LENGTH_SHORT).show();
        }

        // Set adapter to the GridView
        gv.setAdapter(new ArrayAdapter<>(this, R.layout.cell, contactList));
    }

    // Handle permission request result
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_READ_CONTACTS) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted; fetch contacts
                fetchContacts();
            } else {
                // Permission denied; show a message
                Toast.makeText(this, "Permission denied. Unable to access contacts.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
