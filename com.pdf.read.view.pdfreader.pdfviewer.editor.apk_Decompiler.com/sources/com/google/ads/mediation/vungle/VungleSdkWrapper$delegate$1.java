package com.google.ads.mediation.vungle;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import oOOO0O0O.oO0OOOo0.C7850OoooOo0;
import oOOO0O0O.oO0OOOo0.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class VungleSdkWrapper$delegate$1 implements SdkWrapper {
    public String getBiddingToken(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return C7850OoooOo0.Companion.getBiddingToken(context);
    }

    public String getSdkVersion() {
        return C7850OoooOo0.Companion.getSdkVersion();
    }

    public void init(Context context, String str, OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        C8255OooO0o0.OooOOO0(oooOOOO, "initializationListener");
        C7850OoooOo0.Companion.init(context, str, oooOOOO);
    }

    public boolean isInitialized() {
        return C7850OoooOo0.Companion.isInitialized();
    }
}
