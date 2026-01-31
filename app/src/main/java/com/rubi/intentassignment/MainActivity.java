package com.rubi.intentassignment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Activity to Activity (FLAVORS: EXTRA & FLAG)
        findViewById(R.id.btn1).setOnClickListener(v -> {
            Intent intent = new Intent(this, SecondActivity.class);
            intent.putExtra("STUDENT_ID", "2026-ABC-123"); // EXTRA
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK); // FLAG
            startActivity(intent);
        });

        // 2. Activity to Service
        findViewById(R.id.btn2).setOnClickListener(v -> {
            startService(new Intent(this, MyService.class));
            Toast.makeText(this, "Service Started", Toast.LENGTH_SHORT).show();
        });

        // 3. Activity to System App (FLAVORS: ACTION, DATA, CATEGORY)
        findViewById(R.id.btn3).setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setAction(Intent.ACTION_VIEW); // ACTION
            intent.setData(Uri.parse("https://www.google.com")); // DATA
            intent.addCategory(Intent.CATEGORY_BROWSABLE); // CATEGORY
            startActivity(intent);
        });

        // 4. Activity to Other App (Implicit Intent)
        findViewById(R.id.btn4).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, "Sending data to another app!");
            startActivity(Intent.createChooser(intent, "Select App"));
        });

        // 5. Activity to Broadcast
        findViewById(R.id.btn5).setOnClickListener(v -> {
            Intent intent = new Intent(this, MyReceiver.class);
            intent.setAction("com.assignment.CUSTOM_INTENT");
            sendBroadcast(intent);
        });
    }
}