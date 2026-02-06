package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.ac  reason: case insensitive filesystem */
public final class C5742ac extends BroadcastReceiver {
    public static final void a(Intent intent, Context context) {
        C8255OooO0o0.OooOOO0(intent, "$intent");
        C8255OooO0o0.OooOOO0(context, "$context");
        C5772cc.a(context, intent);
    }

    public final void onReceive(Context context, Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        Kb.a((Runnable) new C6530OooOO0o(8, (Object) intent, (Object) context));
    }
}
