package app.leanfive.trainer;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/**
 * Shows the running fast as an ongoing notification in the drop-down shade.
 * Android draws the counting clock itself (chronometer), so it keeps ticking
 * while the app is closed.
 */
@CapacitorPlugin(name = "FastTimer")
public class FastTimerPlugin extends Plugin {

    private static final String CHANNEL = "fast_timer";
    private static final int NOTIFICATION_ID = 4242;

    private void ensureChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL, "Fasting timer", NotificationManager.IMPORTANCE_LOW);
            channel.setDescription("Live timer for the fast in progress");
            channel.setShowBadge(false);
            NotificationManager nm = getContext().getSystemService(NotificationManager.class);
            if (nm != null) nm.createNotificationChannel(channel);
        }
    }

    @PluginMethod
    public void start(PluginCall call) {
        Long startMs = call.getLong("startMs");
        if (startMs == null) {
            call.reject("startMs is required");
            return;
        }
        String title = call.getString("title", "Fasting");
        String text = call.getString("text", "");
        Integer goalMinutes = call.getInt("goalMinutes", 0);

        ensureChannel();
        Context ctx = getContext();
        Intent open = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
        PendingIntent tap = PendingIntent.getActivity(ctx, 0, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder b = new NotificationCompat.Builder(ctx, CHANNEL)
            .setSmallIcon(R.drawable.ic_stat_leanfive)
            .setColor(0xFFE0342A)
            .setContentTitle(title)
            .setContentText(text)
            .setWhen(startMs)
            .setShowWhen(true)
            .setUsesChronometer(true)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .setCategory(NotificationCompat.CATEGORY_STOPWATCH)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setContentIntent(tap);

        if (goalMinutes != null && goalMinutes > 0) {
            int elapsed = (int) Math.max(0, (System.currentTimeMillis() - startMs) / 60000L);
            b.setProgress(goalMinutes, Math.min(elapsed, goalMinutes), false);
        }

        try {
            NotificationManagerCompat.from(ctx).notify(NOTIFICATION_ID, b.build());
            call.resolve();
        } catch (SecurityException e) {
            call.reject("Notification permission not granted");
        }
    }

    @PluginMethod
    public void stop(PluginCall call) {
        NotificationManagerCompat.from(getContext()).cancel(NOTIFICATION_ID);
        call.resolve();
    }
}
