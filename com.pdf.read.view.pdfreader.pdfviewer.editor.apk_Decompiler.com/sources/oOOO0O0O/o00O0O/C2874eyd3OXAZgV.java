package oOOO0O0O.o00o0o;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2874eyd3OXAZgV extends C2862BsUTWEAMAI {
    public final Object DxDJysLV5r() {
        Intent registerReceiver = eyd3OXAZgV().registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            C2830OooO0oo.BsUTWEAMAI().eyd3OXAZgV(C2863DxDJysLV5r.TAG, "getInitialState - null intent received");
            return Boolean.FALSE;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        float intExtra2 = ((float) registerReceiver.getIntExtra("level", -1)) / ((float) registerReceiver.getIntExtra("scale", -1));
        boolean z = true;
        if (intExtra != 1 && intExtra2 <= 0.15f) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final void OooO00o(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        if (intent.getAction() != null) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String HISPj7KHQ7 = C2863DxDJysLV5r.TAG;
            BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ7, "Received " + intent.getAction());
            String action = intent.getAction();
            if (action != null) {
                int hashCode = action.hashCode();
                if (hashCode != -1980154005) {
                    if (hashCode == 490310653 && action.equals("android.intent.action.BATTERY_LOW")) {
                        R7N8DF4OVS(Boolean.FALSE);
                    }
                } else if (action.equals("android.intent.action.BATTERY_OKAY")) {
                    R7N8DF4OVS(Boolean.TRUE);
                }
            }
        }
    }

    public final IntentFilter OyIbF7L6XB() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }
}
