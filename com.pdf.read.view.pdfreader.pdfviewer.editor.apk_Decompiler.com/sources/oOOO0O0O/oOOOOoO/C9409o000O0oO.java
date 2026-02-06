package oOOO0O0O.oOOOOoo;

import android.content.Context;
import android.net.ConnectivityManager;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000O0oO  reason: case insensitive filesystem */
public final class C9409o000O0oO implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 contextProvider;

    public C9409o000O0oO(C2954HISPj7KHQ7 hISPj7KHQ7) {
        this.contextProvider = hISPj7KHQ7;
    }

    public final Object get() {
        ConnectivityManager connectivityManager = (ConnectivityManager) ((Context) this.contextProvider.get()).getSystemService("connectivity");
        HISPj7KHQ7.OooO0Oo(connectivityManager);
        return connectivityManager;
    }
}
