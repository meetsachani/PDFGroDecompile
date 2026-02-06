package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;

public class RescheduleReceiver extends BroadcastReceiver {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("RescheduleReceiver");

    public final void onReceive(Context context, Intent intent) {
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, "Received intent " + intent);
        try {
            OooOOO0.Ooooooo(context).o00oO0O(goAsync());
        } catch (IllegalStateException e) {
            C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(TAG, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
