package com.moloco.sdk.internal.services;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 implements OyIbF7L6XB {
    public final Context HISPj7KHQ7;

    public OooO0O0(Context context) {
        this.HISPj7KHQ7 = context;
    }

    public final C8255OooO0o0 HISPj7KHQ7() {
        Object obj;
        try {
            obj = Result.m4391constructorimpl(AdvertisingIdClient.getAdvertisingIdInfo(this.HISPj7KHQ7));
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        C8255OooO0o0 oooO0o0 = null;
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) obj;
        C8255OooO0o0 oooO0o02 = R7N8DF4OVS.HISPj7KHQ7;
        if (info == null) {
            return oooO0o02;
        }
        if (info.isLimitAdTrackingEnabled()) {
            oooO0o0 = oooO0o02;
        } else {
            String id = info.getId();
            if (id != null) {
                oooO0o0 = new BsUTWEAMAI(id);
            }
        }
        return oooO0o0 == null ? oooO0o02 : oooO0o0;
    }
}
