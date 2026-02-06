package oOOO0O0O.o00o0o;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0o0O.C2882HISPj7KHQ7;
import oOOO0O0O.o00o0oOO.C2919OooO00o;
import oOOO0O0O.o00o0oOO.C2920OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o.OooO0O0  reason: case insensitive filesystem */
public abstract class C2866OooO0O0 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final String TAG;

    static {
        String OyIbF7L6XB = C2830OooO0oo.OyIbF7L6XB("NetworkStateTracker");
        C8255OooO0o0.OooOO0o(OyIbF7L6XB, "tagWithPrefix(\"NetworkStateTracker\")");
        TAG = OyIbF7L6XB;
    }

    public static final C2882HISPj7KHQ7 Wja3o2vx62(ConnectivityManager connectivityManager) {
        boolean z;
        C8255OooO0o0.OooOOO0(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z2 = true;
        boolean z3 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            NetworkCapabilities HISPj7KHQ72 = C2919OooO00o.HISPj7KHQ7(connectivityManager, C2920OooO0O0.HISPj7KHQ7(connectivityManager));
            if (HISPj7KHQ72 != null) {
                z = C2919OooO00o.Wja3o2vx62(HISPj7KHQ72, 16);
                boolean isActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                if (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) {
                    z2 = false;
                }
                return new C2882HISPj7KHQ7(z3, z, isActiveNetworkMetered, z2);
            }
        } catch (SecurityException e) {
            C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(TAG, "Unable to validate active network", e);
        }
        z = false;
        boolean isActiveNetworkMetered2 = connectivityManager.isActiveNetworkMetered();
        z2 = false;
        return new C2882HISPj7KHQ7(z3, z, isActiveNetworkMetered2, z2);
    }
}
