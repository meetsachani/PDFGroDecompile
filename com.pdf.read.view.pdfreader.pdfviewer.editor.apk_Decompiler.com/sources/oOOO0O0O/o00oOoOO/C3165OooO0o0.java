package oOOO0O0O.o00oOoOO;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import coil.Wja3o2vx62;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00oOooO.C3206DxDJysLV5r;
import oOOO0O0O.o00oOooO.C3208R7N8DF4OVS;
import oOOO0O0O.o00oOooO.C3210eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oOoOO.OooO0o0  reason: case insensitive filesystem */
public final class C3165OooO0o0 implements ComponentCallbacks2, C3210eyd3OXAZgV {
    private static final String OFFLINE = "OFFLINE";
    private static final String ONLINE = "ONLINE";
    private static final String TAG = "NetworkObserver";
    private volatile boolean _isOnline;
    private final AtomicBoolean _isShutdown;
    private final Context context;
    private final WeakReference<Wja3o2vx62> imageLoader;
    private final C3206DxDJysLV5r networkObserver;

    public C3165OooO0o0(Wja3o2vx62 wja3o2vx62, Context context2, boolean z) {
        C3206DxDJysLV5r dxDJysLV5r;
        this.context = context2;
        this.imageLoader = new WeakReference<>(wja3o2vx62);
        if (z) {
            wja3o2vx62.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) oOOO0O0O.o000OOo0.Wja3o2vx62.getSystemService(context2, ConnectivityManager.class);
            if (connectivityManager == null || oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(context2, "android.permission.ACCESS_NETWORK_STATE") != 0) {
                dxDJysLV5r = new C2264OooO0o0(16);
            } else {
                try {
                    dxDJysLV5r = new C3208R7N8DF4OVS(connectivityManager, this);
                } catch (Exception unused) {
                    dxDJysLV5r = new C2264OooO0o0(16);
                }
            }
        } else {
            dxDJysLV5r = new C2264OooO0o0(16);
        }
        this.networkObserver = dxDJysLV5r;
        this._isOnline = dxDJysLV5r.OooOOO();
        this._isShutdown = new AtomicBoolean(false);
    }

    public final void DxDJysLV5r() {
        if (!this._isShutdown.getAndSet(true)) {
            this.context.unregisterComponentCallbacks(this);
            this.networkObserver.shutdown();
        }
    }

    public final boolean HISPj7KHQ7() {
        return this._isOnline;
    }

    public final void Wja3o2vx62(boolean z) {
        Unit unit;
        if (this.imageLoader.get() != null) {
            this._isOnline = z;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            DxDJysLV5r();
        }
    }

    public final void eyd3OXAZgV() {
        this.context.registerComponentCallbacks(this);
    }

    public final void onConfigurationChanged(Configuration configuration) {
        if (this.imageLoader.get() == null) {
            DxDJysLV5r();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onLowMemory() {
        onTrimMemory(80);
    }

    public final void onTrimMemory(int i) {
        Unit unit;
        Wja3o2vx62 wja3o2vx62 = this.imageLoader.get();
        if (wja3o2vx62 != null) {
            wja3o2vx62.SJowARcXwM(i);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            DxDJysLV5r();
        }
    }
}
