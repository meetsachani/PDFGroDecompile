package oOOO0O0O.o00o0o;

import android.content.Context;
import android.net.ConnectivityManager;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oOO.C2919OooO00o;
import oOOO0O0O.o00o0oOO.C2921OooO0OO;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o.OooO00o  reason: case insensitive filesystem */
public final class C2865OooO00o extends C2873cWbN6pumKk {
    /* access modifiers changed from: private */
    public final ConnectivityManager connectivityManager;
    private final C2869OyIbF7L6XB networkCallback = new C2869OyIbF7L6XB(this);

    public C2865OooO00o(Context context, C2951Wja3o2vx62 wja3o2vx62) {
        super(context, wja3o2vx62);
        Object systemService = eyd3OXAZgV().getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
    }

    public final Object DxDJysLV5r() {
        return C2866OooO0O0.Wja3o2vx62(this.connectivityManager);
    }

    public final void SJowARcXwM() {
        try {
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(C2866OooO0O0.TAG, "Unregistering network callback");
            C2919OooO00o.eyd3OXAZgV(this.connectivityManager, this.networkCallback);
        } catch (IllegalArgumentException e) {
            C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(C2866OooO0O0.TAG, "Received exception while unregistering network callback", e);
        } catch (SecurityException e2) {
            C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(C2866OooO0O0.TAG, "Received exception while unregistering network callback", e2);
        }
    }

    public final void cWbN6pumKk() {
        try {
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(C2866OooO0O0.TAG, "Registering network callback");
            C2921OooO0OO.HISPj7KHQ7(this.connectivityManager, this.networkCallback);
        } catch (IllegalArgumentException e) {
            C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(C2866OooO0O0.TAG, "Received exception while registering network callback", e);
        } catch (SecurityException e2) {
            C2830OooO0oo.BsUTWEAMAI().DxDJysLV5r(C2866OooO0O0.TAG, "Received exception while registering network callback", e2);
        }
    }
}
