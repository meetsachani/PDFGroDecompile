package oOOO0O0O.o00o0Ooo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;

/* renamed from: oOOO0O0O.o00o0Ooo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C2852DxDJysLV5r extends BroadcastReceiver {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("ConstraintProxy");

    public final void onReceive(Context context, Intent intent) {
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = TAG;
        BsUTWEAMAI.HISPj7KHQ7(str, "onReceive : " + intent);
        int i = C2861eyd3OXAZgV.o0000OO0;
        Intent intent2 = new Intent(context, SystemAlarmService.class);
        intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
        context.startService(intent2);
    }
}
