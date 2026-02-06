package com.inmobi.media;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.bc  reason: case insensitive filesystem */
public final class C5757bc extends ConnectivityManager.NetworkCallback {
    public final void onAvailable(Network network) {
        C8255OooO0o0.OooOOO0(network, "network");
        ConcurrentHashMap concurrentHashMap = C5772cc.a;
        super.onAvailable(network);
        Kb.f().b(new C5747b2(10, 4, "available"));
    }

    public final void onLost(Network network) {
        C8255OooO0o0.OooOOO0(network, "network");
        ConcurrentHashMap concurrentHashMap = C5772cc.a;
        super.onLost(network);
        Kb.f().b(new C5747b2(10, 4, "lost"));
    }
}
