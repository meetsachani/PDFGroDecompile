package oOOO0O0O.o00O00o0;

import android.content.Context;
import android.os.PowerManager;

public final class oo000o {
    private static final String TAG = "WakeLockManager";
    private static final String WAKE_LOCK_TAG = "ExoPlayer:WakeLockManager";
    private final Context applicationContext;
    private boolean enabled;
    private boolean stayAwake;
    private PowerManager.WakeLock wakeLock;

    public oo000o(Context context) {
        this.applicationContext = context.getApplicationContext();
    }

    public final void HISPj7KHQ7() {
        this.enabled = false;
        PowerManager.WakeLock wakeLock2 = this.wakeLock;
        if (wakeLock2 != null) {
            wakeLock2.release();
        }
    }

    public final void Wja3o2vx62(boolean z) {
        this.stayAwake = z;
        PowerManager.WakeLock wakeLock2 = this.wakeLock;
        if (wakeLock2 != null) {
            if (!this.enabled || !z) {
                wakeLock2.release();
            } else {
                wakeLock2.acquire();
            }
        }
    }
}
