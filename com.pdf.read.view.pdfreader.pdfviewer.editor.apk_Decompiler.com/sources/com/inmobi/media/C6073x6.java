package com.inmobi.media;

import android.os.Bundle;
import com.google.android.gms.common.api.GoogleApiClient;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.x6  reason: case insensitive filesystem */
public final class C6073x6 implements GoogleApiClient.ConnectionCallbacks {
    public final void onConnected(Bundle bundle) {
        C8255OooO0o0.OooOO0o(C6087y6.e, "access$getTAG$p(...)");
        C6087y6.f = true;
    }

    public final void onConnectionSuspended(int i) {
        C6087y6.f = false;
        C8255OooO0o0.OooOO0o(C6087y6.e, "access$getTAG$p(...)");
    }
}
