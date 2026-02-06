package oOOO0O0O.o0OOo0O;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.Nullable;

public final class o0000O00 {
    private static final String TAG = "WakeLockManager";
    private static final String WAKE_LOCK_TAG = "ExoPlayer:WakeLockManager";
    private boolean enabled;
    @Nullable
    private final PowerManager powerManager;
    private boolean stayAwake;
    @Nullable
    private PowerManager.WakeLock wakeLock;

    public o0000O00(Context context) {
        this.powerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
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
