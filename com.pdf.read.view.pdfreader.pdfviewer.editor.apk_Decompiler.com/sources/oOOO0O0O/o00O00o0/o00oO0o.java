package oOOO0O0O.o00O00o0;

import android.content.Context;
import android.net.wifi.WifiManager;

public final class o00oO0o {
    private static final String TAG = "WifiLockManager";
    private static final String WIFI_LOCK_TAG = "ExoPlayer:WifiLockManager";
    private final Context applicationContext;
    private boolean enabled;
    private boolean stayAwake;
    private WifiManager.WifiLock wifiLock;

    public o00oO0o(Context context) {
        this.applicationContext = context.getApplicationContext();
    }

    public final void HISPj7KHQ7() {
        this.enabled = false;
        WifiManager.WifiLock wifiLock2 = this.wifiLock;
        if (wifiLock2 != null) {
            wifiLock2.release();
        }
    }

    public final void Wja3o2vx62(boolean z) {
        this.stayAwake = z;
        WifiManager.WifiLock wifiLock2 = this.wifiLock;
        if (wifiLock2 != null) {
            if (!this.enabled || !z) {
                wifiLock2.release();
            } else {
                wifiLock2.acquire();
            }
        }
    }
}
