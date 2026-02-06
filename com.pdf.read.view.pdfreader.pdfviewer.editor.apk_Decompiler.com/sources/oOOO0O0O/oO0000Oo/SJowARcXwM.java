package oOOO0O0O.oO0000oO;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import java.util.List;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM extends C7191HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final long IME_SETTINGS_POLLING_INTERVAL = 200;
    private static final int MSG_POLLING_IME_SETTINGS = 0;
    @NotNull
    private ActivityManager activityManager;
    @NotNull
    private final Activity ownerInstance;
    private final int type;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(Activity activity, int i) {
        super(activity);
        C8255OooO0o0.OooOOO0(activity, "ownerInstance");
        this.ownerInstance = activity;
        this.type = i;
        Object systemService = activity.getSystemService("activity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        this.activityManager = (ActivityManager) systemService;
    }

    public final void HISPj7KHQ7(boolean z) {
        if (!z) {
            boolean z2 = true;
            if (this.type == 1) {
                z2 = Settings.canDrawOverlays(this.ownerInstance);
            } else if (Build.VERSION.SDK_INT >= 30) {
                z2 = Environment.isExternalStorageManager();
            }
            if (z2) {
                Activity activity = this.ownerInstance;
                Intent intent = new Intent();
                Activity activity2 = this.ownerInstance;
                intent.setClass(activity2, activity2.getClass());
                intent.setFlags(606076928);
                activity.startActivity(intent);
                return;
            }
        }
        Message obtainMessage = obtainMessage(0);
        long j = IME_SETTINGS_POLLING_INTERVAL;
        sendMessageDelayed(obtainMessage, IME_SETTINGS_POLLING_INTERVAL);
        if (!z) {
            Activity activity3 = this.ownerInstance;
            int i = this.type;
            if (i != 0) {
                j = 1000;
            }
            C8255OooO0o0.OooOOO0(activity3, "<this>");
            new Handler(Looper.getMainLooper()).postDelayed(new OooO0OO(activity3, i, 14), j);
        }
    }

    public final void handleMessage(Message message) {
        ComponentName eyd3OXAZgV;
        C8255OooO0o0.OooOOO0(message, "msg");
        if (message.what == 0) {
            if (this.type == 1 ? Settings.canDrawOverlays(this.ownerInstance) : Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : true) {
                Activity activity = this.ownerInstance;
                Intent intent = new Intent();
                Activity activity2 = this.ownerInstance;
                intent.setClass(activity2, activity2.getClass());
                intent.setFlags(606076928);
                activity.startActivity(intent);
                return;
            }
            List<ActivityManager.RunningTaskInfo> runningTasks = this.activityManager.getRunningTasks(1);
            C8255OooO0o0.OooOO0o(runningTasks, "getRunningTasks(...)");
            if ((!runningTasks.isEmpty()) && (eyd3OXAZgV = runningTasks.get(0).topActivity) != null) {
                String shortClassName = eyd3OXAZgV.getShortClassName();
                C8255OooO0o0.OooOO0o(shortClassName, "getShortClassName(...)");
                if (!C8337OooOOo0.o00O0O(shortClassName, "GuideActivity", true) && C8255OooO0o0.OooO0o(eyd3OXAZgV.getPackageName(), this.ownerInstance.getPackageName())) {
                    return;
                }
            }
            HISPj7KHQ7(true);
        }
    }
}
