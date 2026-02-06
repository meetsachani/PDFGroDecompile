package com.moloco.sdk.internal;

import android.net.Uri;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

public final class OooOOO {
    public final R7N8DF4OVS HISPj7KHQ7;

    public OooOOO(R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "persistentHttpRequest");
        this.HISPj7KHQ7 = r7n8df4ovs;
    }

    public final boolean HISPj7KHQ7(String str, long j, C6860OooO0oo oooO0oo) {
        HISPj7KHQ7 hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str, "url");
        if (oooO0oo != null) {
            try {
                hISPj7KHQ7 = oooO0oo.Wja3o2vx62;
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "SdkEventUrlTrackerImpl", e.toString(), (Throwable) null, false, 12, (Object) null);
                return false;
            }
        } else {
            hISPj7KHQ7 = null;
        }
        if (hISPj7KHQ7 != null) {
            String a = hISPj7KHQ7.a();
            C8255OooO0o0.OooOOO0(a, IronSourceConstants.EVENTS_ERROR_CODE);
            str = C8337OooOOo0.o00oO0o(str, "[ERROR_CODE]", a, false);
        }
        Uri build = Uri.parse(C8337OooOOo0.o00oO0o(str, "[HAPPENED_AT_TS]", String.valueOf(j), false)).buildUpon().build();
        R7N8DF4OVS r7n8df4ovs = this.HISPj7KHQ7;
        String uri = build.toString();
        C8255OooO0o0.OooOO0o(uri, "preparedUrl.toString()");
        ((cWbN6pumKk) r7n8df4ovs).a(uri);
        return true;
    }
}
