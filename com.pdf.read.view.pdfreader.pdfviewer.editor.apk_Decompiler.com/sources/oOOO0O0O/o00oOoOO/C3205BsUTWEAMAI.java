package oOOO0O0O.o00oOooO;

import android.net.ConnectivityManager;
import android.net.Network;

/* renamed from: oOOO0O0O.o00oOooO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3205BsUTWEAMAI extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ C3208R7N8DF4OVS HISPj7KHQ7;

    public C3205BsUTWEAMAI(C3208R7N8DF4OVS r7n8df4ovs) {
        this.HISPj7KHQ7 = r7n8df4ovs;
    }

    public final void onAvailable(Network network) {
        C3208R7N8DF4OVS.HISPj7KHQ7(this.HISPj7KHQ7, network, true);
    }

    public final void onLost(Network network) {
        C3208R7N8DF4OVS.HISPj7KHQ7(this.HISPj7KHQ7, network, false);
    }
}
