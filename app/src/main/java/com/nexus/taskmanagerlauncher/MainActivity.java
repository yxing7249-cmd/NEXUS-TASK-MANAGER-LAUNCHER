package com.nexus.taskmanagerlauncher;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(
            "com.tianci.taskmanager",
            "com.tianci.taskmanager.MainActivity"
        ));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException | SecurityException e) {
            Toast.makeText(this,
                "无法启动：请确认目标 Activity 存在且允许外部启动。",
                Toast.LENGTH_LONG).show();
        }
        finish();
    }
}
