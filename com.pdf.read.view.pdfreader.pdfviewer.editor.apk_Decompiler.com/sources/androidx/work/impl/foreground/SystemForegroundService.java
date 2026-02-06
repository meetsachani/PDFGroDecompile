package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleService;
import oOOO0O0O.OoooO0.C0698Oooo0OO;
import oOOO0O0O.o000OoOo.C1467HISPj7KHQ7;
import oOOO0O0O.o000oOoO.C1666SJowARcXwM;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oO0.C2913Wja3o2vx62;
import oOOO0O0O.o00o0oO0.C2914eyd3OXAZgV;

public class SystemForegroundService extends LifecycleService implements C2913Wja3o2vx62 {
    /* access modifiers changed from: private */
    public static final String TAG = C2830OooO0oo.OyIbF7L6XB("SystemFgService");
    private static SystemForegroundService sForegroundService = null;
    private Handler mHandler;
    private boolean mIsShutdown;
    public NotificationManager o0000OO;
    public C2914eyd3OXAZgV o0000OO0;

    public final void BsUTWEAMAI(int i, int i2, Notification notification) {
        this.mHandler.post(new C1666SJowARcXwM(this, i, notification, i2));
    }

    public final void DxDJysLV5r(Notification notification, int i) {
        this.mHandler.post(new C0698Oooo0OO((Object) this, i, (Parcelable) notification, 2));
    }

    public final void R7N8DF4OVS() {
        this.mIsShutdown = true;
        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "All commands completed.");
        stopForeground(true);
        sForegroundService = null;
        stopSelf();
    }

    public final void Wja3o2vx62(int i) {
        this.mHandler.post(new C1467HISPj7KHQ7(this, i, 1));
    }

    public final void eyd3OXAZgV() {
        this.mHandler = new Handler(Looper.getMainLooper());
        this.o0000OO = (NotificationManager) getApplicationContext().getSystemService("notification");
        C2914eyd3OXAZgV eyd3oxazgv = new C2914eyd3OXAZgV(getApplicationContext());
        this.o0000OO0 = eyd3oxazgv;
        eyd3oxazgv.OooO00o(this);
    }

    public final void onCreate() {
        super.onCreate();
        sForegroundService = this;
        eyd3OXAZgV();
    }

    public final void onDestroy() {
        super.onDestroy();
        this.o0000OO0.SJowARcXwM();
    }

    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.mIsShutdown) {
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(TAG, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.o0000OO0.SJowARcXwM();
            eyd3OXAZgV();
            this.mIsShutdown = false;
        }
        if (intent == null) {
            return 3;
        }
        this.o0000OO0.OyIbF7L6XB(intent);
        return 3;
    }
}
