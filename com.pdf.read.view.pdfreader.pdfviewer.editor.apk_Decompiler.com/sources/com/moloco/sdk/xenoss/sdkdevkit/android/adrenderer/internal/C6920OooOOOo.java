package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import com.moloco.sdk.internal.MolocoLogger;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.o000oOoO.C1658OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOo  reason: case insensitive filesystem */
public final class C6920OooOOOo implements OooOOOO {
    public final Context HISPj7KHQ7;

    public C6920OooOOOo(Context context) {
        this.HISPj7KHQ7 = context;
    }

    public final boolean HISPj7KHQ7(String str) {
        C8255OooO0o0.OooOOO0(str, ShareConstants.MEDIA_URI);
        Context context = this.HISPj7KHQ7;
        try {
            C1656OooO0o oooO0o = new C1656OooO0o();
            oooO0o.OooO(true);
            C1658OooO0oO HISPj7KHQ72 = oooO0o.HISPj7KHQ7();
            HISPj7KHQ72.HISPj7KHQ7.addFlags(268435456);
            HISPj7KHQ72.HISPj7KHQ7(context, Uri.parse(str));
            return true;
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "Xenoss", "tryStartCustomTabs exception", e, false, 8, (Object) null);
            return false;
        }
    }
}
