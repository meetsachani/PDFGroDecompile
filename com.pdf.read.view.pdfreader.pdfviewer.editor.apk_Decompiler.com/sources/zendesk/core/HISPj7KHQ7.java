package zendesk.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import com.facebook.R7N8DF4OVS;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9359Oooo0oO;
import oOOO0O0O.oOOOOoo.C9360Oooo0oo;
import oOOO0O0O.oOOOOoo.C9366OoooOOO;
import oOOO0O0O.oOOOOoo.C9404o0000oo;

public final class HISPj7KHQ7 implements C9359Oooo0oO, C9360Oooo0oo {
    private final BroadcastReceiver broadcastReceiver = new R7N8DF4OVS(this, 10);
    private final ConnectivityManager connectivityManager;
    private final Context context;
    private ZendeskNetworkInfoProvider$CurrentState currentState = null;
    private boolean isBroadcastReceiverRegistered = false;
    private final Map<Integer, WeakReference<C9359Oooo0oO>> listeners = new HashMap();
    private ConnectivityManager.NetworkCallback networkCallback;
    private final Map<Integer, WeakReference<C9366OoooOOO>> retryActions = new HashMap();

    public HISPj7KHQ7(Context context2, ConnectivityManager connectivityManager2) {
        this.context = context2;
        this.connectivityManager = connectivityManager2;
    }

    public final void BsUTWEAMAI() {
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskNetworkInfoProvider", "Adding Lollipop network callbacks...", new Object[0]);
        this.networkCallback = new C9404o0000oo(this, new Handler(Looper.getMainLooper()));
        this.connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), this.networkCallback);
    }

    public final boolean DxDJysLV5r() {
        NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void HISPj7KHQ7() {
        ZendeskNetworkInfoProvider$CurrentState zendeskNetworkInfoProvider$CurrentState = ZendeskNetworkInfoProvider$CurrentState.DISCONNECTED;
        if (zendeskNetworkInfoProvider$CurrentState != this.currentState) {
            NetworkInfo activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                this.currentState = zendeskNetworkInfoProvider$CurrentState;
                for (WeakReference weakReference : C7546HISPj7KHQ7.Wja3o2vx62(this.listeners).values()) {
                    if (weakReference.get() != null) {
                        ((C9359Oooo0oO) weakReference.get()).HISPj7KHQ7();
                    }
                }
            }
        }
    }

    public final void R7N8DF4OVS(Integer num) {
        this.listeners.remove(num);
    }

    public final void Wja3o2vx62() {
        NetworkInfo activeNetworkInfo;
        ZendeskNetworkInfoProvider$CurrentState zendeskNetworkInfoProvider$CurrentState = ZendeskNetworkInfoProvider$CurrentState.CONNECTED;
        if (zendeskNetworkInfoProvider$CurrentState != this.currentState && (activeNetworkInfo = this.connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnectedOrConnecting()) {
            this.currentState = zendeskNetworkInfoProvider$CurrentState;
            HashMap Wja3o2vx62 = C7546HISPj7KHQ7.Wja3o2vx62(this.listeners);
            HashMap Wja3o2vx622 = C7546HISPj7KHQ7.Wja3o2vx62(this.retryActions);
            for (WeakReference weakReference : Wja3o2vx62.values()) {
                if (weakReference.get() != null) {
                    ((C9359Oooo0oO) weakReference.get()).Wja3o2vx62();
                }
            }
            for (WeakReference weakReference2 : Wja3o2vx622.values()) {
                if (weakReference2.get() != null) {
                    ((C9366OoooOOO) weakReference2.get()).HISPj7KHQ7();
                }
            }
            this.retryActions.clear();
        }
    }

    public final void cWbN6pumKk() {
        if (this.isBroadcastReceiverRegistered) {
            this.context.unregisterReceiver(this.broadcastReceiver);
            this.isBroadcastReceiverRegistered = false;
        }
        ConnectivityManager.NetworkCallback networkCallback2 = this.networkCallback;
        if (networkCallback2 != null) {
            this.connectivityManager.unregisterNetworkCallback(networkCallback2);
            this.networkCallback = null;
        }
    }

    public final void eyd3OXAZgV(Integer num, C9359Oooo0oO oooo0oO) {
        if (num != null && oooo0oO != null) {
            this.listeners.put(num, new WeakReference(oooo0oO));
        }
    }
}
