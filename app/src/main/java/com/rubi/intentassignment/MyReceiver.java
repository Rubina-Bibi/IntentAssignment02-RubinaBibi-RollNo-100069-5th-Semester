package com.rubi.intentassignment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Yeh message tab aaye ga jab Broadcast receive hoga
        Toast.makeText(context, "Broadcast: Custom Intent Received Successfully!", Toast.LENGTH_LONG).show();
    }
}