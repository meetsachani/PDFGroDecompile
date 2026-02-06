package oOOO0O0O.o00o0oOO;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0oOO.OooO00o  reason: case insensitive filesystem */
public abstract class C2919OooO00o {
    public static final NetworkCapabilities HISPj7KHQ7(ConnectivityManager connectivityManager, Network network) {
        C8255OooO0o0.OooOOO0(connectivityManager, "<this>");
        return connectivityManager.getNetworkCapabilities(network);
    }

    public static final boolean Wja3o2vx62(NetworkCapabilities networkCapabilities, int i) {
        C8255OooO0o0.OooOOO0(networkCapabilities, "<this>");
        return networkCapabilities.hasCapability(i);
    }

    public static final void eyd3OXAZgV(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        C8255OooO0o0.OooOOO0(connectivityManager, "<this>");
        C8255OooO0o0.OooOOO0(networkCallback, "networkCallback");
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }
}
