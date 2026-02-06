package oOOO0O0O.o000OOO;

import android.app.Notification;
import android.app.Service;
import android.os.Build;

/* renamed from: oOOO0O0O.o000OOO.OooOoO0  reason: case insensitive filesystem */
public abstract class C1436OooOoO0 {
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_Q = 255;
    private static final int FOREGROUND_SERVICE_TYPE_ALLOWED_SINCE_U = 1073745919;

    public static void HISPj7KHQ7(Service service, Notification notification, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            R7N8DF4OVS.OooO0oo(service, notification, i);
        } else if (i2 >= 29) {
            R7N8DF4OVS.OooO0oO(service, notification, i);
        } else {
            service.startForeground(101, notification);
        }
    }
}
