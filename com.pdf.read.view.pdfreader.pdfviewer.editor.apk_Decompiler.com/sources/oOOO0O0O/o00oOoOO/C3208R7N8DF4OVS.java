package oOOO0O0O.o00oOooO;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import oOOO0O0O.o00oOoOO.C3165OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOooO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3208R7N8DF4OVS implements C3206DxDJysLV5r {
    private final ConnectivityManager connectivityManager;
    private final C3210eyd3OXAZgV listener;
    private final C3205BsUTWEAMAI networkCallback;

    public C3208R7N8DF4OVS(ConnectivityManager connectivityManager2, C3210eyd3OXAZgV eyd3oxazgv) {
        this.connectivityManager = connectivityManager2;
        this.listener = eyd3oxazgv;
        C3205BsUTWEAMAI bsUTWEAMAI = new C3205BsUTWEAMAI(this);
        this.networkCallback = bsUTWEAMAI;
        connectivityManager2.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), bsUTWEAMAI);
    }

    public static final void HISPj7KHQ7(C3208R7N8DF4OVS r7n8df4ovs, Network network, boolean z) {
        boolean z2;
        Network[] allNetworks = r7n8df4ovs.connectivityManager.getAllNetworks();
        int length = allNetworks.length;
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Network network2 = allNetworks[i];
            if (C8255OooO0o0.OooO0o(network2, network)) {
                z2 = z;
            } else {
                NetworkCapabilities networkCapabilities = r7n8df4ovs.connectivityManager.getNetworkCapabilities(network2);
                z2 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z2) {
                z3 = true;
                break;
            }
            i++;
        }
        ((C3165OooO0o0) r7n8df4ovs.listener).Wja3o2vx62(z3);
    }

    public final boolean OooOOO() {
        for (Network networkCapabilities : this.connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities2 = this.connectivityManager.getNetworkCapabilities(networkCapabilities);
            if (networkCapabilities2 != null && networkCapabilities2.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    public final void shutdown() {
        this.connectivityManager.unregisterNetworkCallback(this.networkCallback);
    }
}
