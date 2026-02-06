package oOOO0O0O.o00o0oO0;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import androidx.work.impl.foreground.SystemForegroundService;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;

/* renamed from: oOOO0O0O.o00o0oO0.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C2910BsUTWEAMAI {
    public static void HISPj7KHQ7(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException e) {
            C2830OooO0oo.BsUTWEAMAI().OooO0OO(SystemForegroundService.TAG, "Unable to start foreground service", e);
        }
    }
}
