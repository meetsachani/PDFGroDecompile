package com.google.ads.mediation.line;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import oOOO0O0O.o0OO0Ooo.C3966OooO0Oo;
import oOOO0O0O.o0OO0Ooo.OooO00o;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;
import oOOO0O0O.o0OO0Ooo.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LineSdkFactory$delegate$1 implements SdkFactory {
    public SJowARcXwM createFiveAdConfig(String str) {
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        return new SJowARcXwM(str);
    }

    public OyIbF7L6XB createFiveAdCustomLayout(Context context, String str, int i) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "slotId");
        return new OyIbF7L6XB(context, str, i);
    }

    public OooO00o createFiveAdInterstitial(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "slotId");
        return new OooO00o(context, str);
    }

    public OooO0OO createFiveAdNative(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "slotId");
        return new OooO0OO(context, str);
    }

    public C3966OooO0Oo createFiveVideoRewarded(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "slotId");
        return new C3966OooO0Oo(context, str);
    }
}
