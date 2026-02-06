package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;

public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    public static final String HISPj7KHQ7 = C2830OooO0oo.OyIbF7L6XB("ConstrntProxyUpdtRecvr");

    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(HISPj7KHQ7, C0810OooO0o.OooO0o("Ignoring unknown action ", action));
        } else {
            OooOOO0.Ooooooo(context).o00o0O().HISPj7KHQ7(new OooO00o(intent, 1, context, goAsync()));
        }
    }
}
