package oOOO0O0O.o00o0o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.R7N8DF4OVS;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;

/* renamed from: oOOO0O0O.o00o0o.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C2862BsUTWEAMAI extends C2873cWbN6pumKk {
    private final BroadcastReceiver broadcastReceiver = new R7N8DF4OVS(this, 7);

    public C2862BsUTWEAMAI(Context context, C2951Wja3o2vx62 wja3o2vx62) {
        super(context, wja3o2vx62);
    }

    public abstract void OooO00o(Intent intent);

    public abstract IntentFilter OyIbF7L6XB();

    public final void SJowARcXwM() {
        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(C2870R7N8DF4OVS.TAG, getClass().getSimpleName().concat(": unregistering receiver"));
        eyd3OXAZgV().unregisterReceiver(this.broadcastReceiver);
    }

    public final void cWbN6pumKk() {
        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(C2870R7N8DF4OVS.TAG, getClass().getSimpleName().concat(": registering receiver"));
        eyd3OXAZgV().registerReceiver(this.broadcastReceiver, OyIbF7L6XB());
    }
}
