package oOOO0O0O.oOOOOoo;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import zendesk.core.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o0000oo  reason: case insensitive filesystem */
public final class C9404o0000oo extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    public final /* synthetic */ Handler Wja3o2vx62;

    public C9404o0000oo(HISPj7KHQ7 hISPj7KHQ7, Handler handler) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.Wja3o2vx62 = handler;
    }

    public final void onAvailable(Network network) {
        this.Wja3o2vx62.post(new o0000O00(this, 0));
    }

    public final void onLost(Network network) {
        this.Wja3o2vx62.post(new o0000O00(this, 1));
    }
}
