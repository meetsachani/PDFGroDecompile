package oOOO0O0O.o000oOoO;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.work.impl.foreground.SystemForegroundService;
import oOOO0O0O.o00o0oO0.C2910BsUTWEAMAI;
import oOOO0O0O.o00o0oO0.C2911DxDJysLV5r;

/* renamed from: oOOO0O0O.o000oOoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C1666SJowARcXwM implements Runnable {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ Parcelable o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public C1666SJowARcXwM(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.o0000Oo0 = systemForegroundService;
        this.o0000OO = i;
        this.o0000OOo = notification;
        this.o0000OOO = i2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((C1652OooO00o) this.o0000Oo0).o0000OO0.onActivityResized(this.o0000OO, this.o0000OOO, (Bundle) this.o0000OOo);
                return;
            default:
                int i = Build.VERSION.SDK_INT;
                int i2 = this.o0000OOO;
                Notification notification = (Notification) this.o0000OOo;
                int i3 = this.o0000OO;
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.o0000Oo0;
                if (i >= 31) {
                    C2910BsUTWEAMAI.HISPj7KHQ7(systemForegroundService, i3, notification, i2);
                    return;
                } else if (i >= 29) {
                    C2911DxDJysLV5r.HISPj7KHQ7(systemForegroundService, i3, notification, i2);
                    return;
                } else {
                    systemForegroundService.startForeground(i3, notification);
                    return;
                }
        }
    }

    public C1666SJowARcXwM(C1652OooO00o oooO00o, int i, int i2, Bundle bundle) {
        this.o0000Oo0 = oooO00o;
        this.o0000OO = i;
        this.o0000OOO = i2;
        this.o0000OOo = bundle;
    }
}
