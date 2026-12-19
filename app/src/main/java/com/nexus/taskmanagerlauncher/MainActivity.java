package com.nexus.taskmanagerlauncher;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        try {
            if (android.os.Build.VERSION.SDK_INT >= 26) startForegroundService(new Intent(this, KeepAliveService.class));
            else startService(new Intent(this, KeepAliveService.class));
        } catch (Exception ignored) { }
        installMagiskKeepAlive();

        Intent target = new Intent();
        target.setComponent(new ComponentName("com.tianci.taskmanager", "com.tianci.taskmanager.MainActivity"));
        target.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_NO_ANIMATION);
        try {
            startActivity(target);
            overridePendingTransition(0, 0);
        } catch (ActivityNotFoundException | SecurityException e) {
            Toast.makeText(this, "无法启动：请确认目标 Activity 存在且允许外部启动。", Toast.LENGTH_LONG).show();
        }
        finish();
        overridePendingTransition(0, 0);
    }

    private void installMagiskKeepAlive() {
        new Thread(() -> {
            String command = "mkdir -p /data/adb/service.d; " +
                "cat > /data/adb/service.d/nexus-taskmanager-keepalive.sh <<'NEXUS_EOF'\n" +
                "#!/system/bin/sh\n(sleep 25; while true; do pidof com.nexus.taskmanagerlauncher >/dev/null 2>&1 || am start-foreground-service -n com.nexus.taskmanagerlauncher/.KeepAliveService >/dev/null 2>&1; sleep 30; done) >/dev/null 2>&1 &\n" +
                "NEXUS_EOF\nchmod 755 /data/adb/service.d/nexus-taskmanager-keepalive.sh";
            try {
                Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", command});
                p.waitFor();
            } catch (Exception ignored) { }
        }).start();
    }
}