package oOOO0O0O.o00o0o;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2869OyIbF7L6XB extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ C2865OooO00o HISPj7KHQ7;

    public C2869OyIbF7L6XB(C2865OooO00o oooO00o) {
        this.HISPj7KHQ7 = oooO00o;
    }

    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        C8255OooO0o0.OooOOO0(network, "network");
        C8255OooO0o0.OooOOO0(networkCapabilities, "capabilities");
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String HISPj7KHQ72 = C2866OooO0O0.TAG;
        BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ72, "Network capabilities changed: " + networkCapabilities);
        C2865OooO00o oooO00o = this.HISPj7KHQ7;
        oooO00o.R7N8DF4OVS(C2866OooO0O0.Wja3o2vx62(oooO00o.connectivityManager));
    }

    public final void onLost(Network network) {
        C8255OooO0o0.OooOOO0(network, "network");
        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(C2866OooO0O0.TAG, "Network connection lost");
        C2865OooO00o oooO00o = this.HISPj7KHQ7;
        oooO00o.R7N8DF4OVS(C2866OooO0O0.Wja3o2vx62(oooO00o.connectivityManager));
    }
}
