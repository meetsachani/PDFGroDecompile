package oOOO0O0O.o0O0O0Oo;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV;
import java.util.HashSet;
import oOOO0O0O.o0O0OO0O.cWbN6pumKk;

/* renamed from: oOOO0O0O.o0O0O0Oo.OooOOOo  reason: case insensitive filesystem */
public final class C3758OooOOOo {
    private static final String TAG = "ConnectivityMonitor";
    private static volatile C3758OooOOOo instance;
    public final HashSet HISPj7KHQ7 = new HashSet();
    private final C3757OooOO0o frameworkConnectivityMonitor;
    private boolean isRegistered;

    public C3758OooOOOo(Context context) {
        this.frameworkConnectivityMonitor = new OooOOOO(new cWbN6pumKk(new eyd3OXAZgV(context, false)), new OooOO0O(this));
    }

    public static C3758OooOOOo HISPj7KHQ7(Context context) {
        if (instance == null) {
            synchronized (C3758OooOOOo.class) {
                try {
                    if (instance == null) {
                        instance = new C3758OooOOOo(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public final synchronized void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7.add(hISPj7KHQ7);
        if (!this.isRegistered) {
            if (!this.HISPj7KHQ7.isEmpty()) {
                this.isRegistered = ((OooOOOO) this.frameworkConnectivityMonitor).HISPj7KHQ7();
            }
        }
    }

    public final synchronized void eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7.remove(hISPj7KHQ7);
        if (this.isRegistered) {
            if (this.HISPj7KHQ7.isEmpty()) {
                ((OooOOOO) this.frameworkConnectivityMonitor).Wja3o2vx62();
                this.isRegistered = false;
            }
        }
    }
}
