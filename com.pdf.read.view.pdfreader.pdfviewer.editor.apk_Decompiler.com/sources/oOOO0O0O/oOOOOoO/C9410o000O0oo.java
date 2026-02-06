package oOOO0O0O.oOOOOoo;

import android.content.Context;
import android.net.ConnectivityManager;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import zendesk.core.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000O0oo  reason: case insensitive filesystem */
public final class C9410o000O0oo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 connectivityManagerProvider;
    private final C2954HISPj7KHQ7 contextProvider;

    public C9410o000O0oo(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72) {
        this.contextProvider = hISPj7KHQ7;
        this.connectivityManagerProvider = hISPj7KHQ72;
    }

    public final Object get() {
        return new HISPj7KHQ7((Context) this.contextProvider.get(), (ConnectivityManager) this.connectivityManagerProvider.get());
    }
}
