package oOOO0O0O.oO000oO;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import oOOO0O0O.o000OOO.C1427OooOO0o;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO000oO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7239HISPj7KHQ7 {
    @NotNull
    private static final String CHANNEL_ID = "appMonitorChannelId";
    @NotNull
    private static final String CHANNEL_NAME = "appMonitorChannel";
    @NotNull
    private static final String FALLBACK_CHANNEL_ID = "appMonitorFallbackChannelId";
    @NotNull
    private static final String FALLBACK_CHANNEL_NAME = "appMonitorFallbackChannel";

    public static Notification HISPj7KHQ7(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Object systemService = context.getSystemService("notification");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, 2));
        Intent intent = new Intent(context, SplashActivity.class);
        intent.setFlags(268468224);
        PendingIntent activity = PendingIntent.getActivity(context, 0, intent, 67108864);
        C1427OooOO0o oooOO0o = new C1427OooOO0o(context, CHANNEL_ID);
        oooOO0o.cWbN6pumKk = activity;
        oooOO0o.OooOOO0.icon = R.drawable.ic_app_icon;
        oooOO0o.BsUTWEAMAI = C1427OooOO0o.eyd3OXAZgV(C3607eyd3OXAZgV.OooOo0o(R.string.app_name, context));
        oooOO0o.R7N8DF4OVS = C1427OooOO0o.eyd3OXAZgV(C3607eyd3OXAZgV.OooOo0o(R.string.lock_screen_notification_description, context));
        Notification Wja3o2vx62 = oooOO0o.Wja3o2vx62();
        C8255OooO0o0.OooOO0o(Wja3o2vx62, "build(...)");
        return Wja3o2vx62;
    }

    public static Notification Wja3o2vx62(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        Object systemService = context.getSystemService("notification");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel(FALLBACK_CHANNEL_ID, FALLBACK_CHANNEL_NAME, 2));
        C1427OooOO0o oooOO0o = new C1427OooOO0o(context, FALLBACK_CHANNEL_ID);
        oooOO0o.OooOOO0.icon = 17301569;
        oooOO0o.BsUTWEAMAI = C1427OooOO0o.eyd3OXAZgV(C3607eyd3OXAZgV.OooOo0o(R.string.app_name, context));
        oooOO0o.R7N8DF4OVS = C1427OooOO0o.eyd3OXAZgV(C3607eyd3OXAZgV.OooOo0o(R.string.lock_screen_notification_description, context));
        oooOO0o.OooO00o = -1;
        Notification Wja3o2vx62 = oooOO0o.Wja3o2vx62();
        C8255OooO0o0.OooOO0o(Wja3o2vx62, "build(...)");
        return Wja3o2vx62;
    }
}
