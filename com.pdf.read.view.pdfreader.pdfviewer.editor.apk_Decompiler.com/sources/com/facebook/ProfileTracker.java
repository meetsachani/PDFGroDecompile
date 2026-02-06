package com.facebook;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.internal.Validate;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class ProfileTracker {
    @NotNull
    private final LocalBroadcastManager broadcastManager;
    private boolean isTracking;
    @NotNull
    private final BroadcastReceiver receiver = new R7N8DF4OVS(this, 2);

    public ProfileTracker() {
        Validate.sdkInitialized();
        LocalBroadcastManager instance = LocalBroadcastManager.getInstance(FacebookSdk.getApplicationContext());
        C8255OooO0o0.OooOO0o(instance, "getInstance(FacebookSdk.getApplicationContext())");
        this.broadcastManager = instance;
        startTracking();
    }

    public abstract void HISPj7KHQ7(Profile profile);

    public final boolean isTracking() {
        return this.isTracking;
    }

    public final void startTracking() {
        if (!this.isTracking) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(ProfileManager.ACTION_CURRENT_PROFILE_CHANGED);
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
