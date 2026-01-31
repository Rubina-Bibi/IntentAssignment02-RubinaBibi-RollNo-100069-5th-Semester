package com.rubi.intentassignment;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Is line ke liye niche wala XML step lazmi hai
        setContentView(R.layout.activity_second);

        // Intent se data (Extra) nikalna
        String id = getIntent().getStringExtra("STUDENT_ID");

        // Toast message dikhana
        if (id != null) {
            Toast.makeText(this, "Received ID: " + id, Toast.LENGTH_LONG).show();
        }
    }
}