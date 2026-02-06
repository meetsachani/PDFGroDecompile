package com.moloco.sdk.internal.services;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk {
    public final Context HISPj7KHQ7;
    public final C6899OooO0o0 Wja3o2vx62;

    public cWbN6pumKk(Context context, C6899OooO0o0 oooO0o0) {
        C8255OooO0o0.OooOOO0(oooO0o0, "deviceInfoService");
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = oooO0o0;
    }

    public final C8252OooO0OO HISPj7KHQ7() {
        NetworkCapabilities networkCapabilities;
        Object systemService = this.HISPj7KHQ7.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.HISPj7KHQ7;
        return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) == null) ? eyd3oxazgv : networkCapabilities.hasTransport(1) ? eyd3OXAZgV.Wja3o2vx62 : networkCapabilities.hasTransport(0) ? new Wja3o2vx62(this.Wja3o2vx62.HISPj7KHQ7().SJowARcXwM) : eyd3oxazgv;
    }
}
