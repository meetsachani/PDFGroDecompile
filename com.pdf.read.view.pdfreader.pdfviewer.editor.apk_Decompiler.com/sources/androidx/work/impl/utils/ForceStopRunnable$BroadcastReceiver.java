package androidx.work.impl.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oOO.C2939cWbN6pumKk;

public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("ForceStopRunnable$Rcvr");

    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            C2830OooO0oo.BsUTWEAMAI().OooO00o(TAG);
            C2939cWbN6pumKk.eyd3OXAZgV(context);
        }
    }
}
