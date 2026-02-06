package com.facebook;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.internal.Validate;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public abstract class AccessTokenTracker {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    public static final String TAG = "AccessTokenTracker";
    @NotNull
    private final LocalBroadcastManager broadcastManager;
    private boolean isTracking;
    @NotNull
    private final BroadcastReceiver receiver = new R7N8DF4OVS(this, 0);

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public AccessTokenTracker() {
        Validate.sdkInitialized();
        LocalBroadcastManager instance = LocalBroadcastManager.getInstance(FacebookSdk.getApplicationContext());
        C8255OooO0o0.OooOO0o(instance, "getInstance(FacebookSdk.getApplicationContext())");
        this.broadcastManager = instance;
        startTracking();
    }

    public abstract void HISPj7KHQ7(AccessToken accessToken, AccessToken accessToken2);

    public final boolean isTracking() {
        return this.isTracking;
    }

    public final void startTracking() {
        if (!this.isTracking) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(AccessTokenManager.ACTION_CURRENT_ACCESS_TOKEN_CHANGED);
            this.broadcastManager.registerReceiver(this.receiver, intentFilter);
            this.isTracking = true;
        }
    }

    public final void stopTracking() {
        if (this.isTracking) {
            this.broadcastManager.unregisterReceiver(this.receiver);
            this.isTracking = false;
        }
    }
}
