package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.c7  reason: case insensitive filesystem */
public final class C5767c7 extends BroadcastReceiver implements R6 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C5812f7 f4472b;

    public C5767c7(C5812f7 f7Var, String str) {
        C8255OooO0o0.OooOOO0(str, "jsCallbackNamespace");
        this.f4472b = f7Var;
        this.a = str;
    }

    public final void a() {
        Context d = Kb.d();
        if (d != null) {
            d.unregisterReceiver(this);
        }
    }

    public final void b() {
        Context d = Kb.d();
        if (d != null) {
            C6083y2.a(d, (BroadcastReceiver) this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        }
    }

    public final void onReceive(Context context, Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            int intExtra = intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2);
            C5810f5 f5Var = this.f4472b.f4492b;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("MraidMediaProcessor", C2371HISPj7KHQ7.cWbN6pumKk(intExtra, "Ringer mode action changed: "));
            }
            C5812f7 f7Var = this.f4472b;
            String str = this.a;
            boolean z = 2 != intExtra;
            C5810f5 f5Var2 = f7Var.f4492b;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).c("MraidMediaProcessor", "fireDeviceMuteChangeEvent");
            }
            Ya ya = f7Var.a;
            if (ya != null) {
                ya.a(str, "fireDeviceMuteChangeEvent(" + z + ");");
            }
        }
    }
}
