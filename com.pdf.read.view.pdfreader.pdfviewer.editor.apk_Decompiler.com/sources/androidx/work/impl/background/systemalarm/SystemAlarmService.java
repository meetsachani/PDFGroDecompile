package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.LifecycleService;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Ooo.C2855OooO0O0;
import oOOO0O0O.o00o0Ooo.C2856OyIbF7L6XB;
import oOOO0O0O.o00o0oOO.C2927OooOO0;

public class SystemAlarmService extends LifecycleService implements C2856OyIbF7L6XB {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("SystemAlarmService");
    private C2855OooO0O0 mDispatcher;
    private boolean mIsShutdown;

    public final void HISPj7KHQ7() {
        this.mIsShutdown = true;
        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "All commands completed in dispatcher");
        C2927OooOO0.HISPj7KHQ7();
        stopSelf();
    }

    public final void onCreate() {
        super.onCreate();
        C2855OooO0O0 oooO0O0 = new C2855OooO0O0(this);
        this.mDispatcher = oooO0O0;
        oooO0O0.OooO00o(this);
        this.mIsShutdown = false;
    }

    public final void onDestroy() {
        super.onDestroy();
        this.mIsShutdown = true;
        this.mDispatcher.SJowARcXwM();
    }

    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.mIsShutdown) {
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(TAG, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.mDispatcher.SJowARcXwM();
            C2855OooO0O0 oooO0O0 = new C2855OooO0O0(this);
            this.mDispatcher = oooO0O0;
            oooO0O0.OooO00o(this);
            this.mIsShutdown = false;
        }
        if (intent == null) {
            return 3;
        }
        this.mDispatcher.HISPj7KHQ7(i2, intent);
        return 3;
    }
}
