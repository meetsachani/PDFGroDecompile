package oOOO0O0O.o0OOo0O;

import android.content.Context;
import android.net.wifi.WifiManager;
import androidx.annotation.Nullable;
import com.ironsource.z8;

public final class o0000oo {
    private static final String TAG = "WifiLockManager";
    private static final String WIFI_LOCK_TAG = "ExoPlayer:WifiLockManager";
    private boolean enabled;
    private boolean stayAwake;
    @Nullable
    private WifiManager.WifiLock wifiLock;
    @Nullable
    private final WifiManager wifiManager;

    public o0000oo(Context context) {
        this.wifiManager = (WifiManager) context.getApplicationContext().getSystemService(z8.f5374b);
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
