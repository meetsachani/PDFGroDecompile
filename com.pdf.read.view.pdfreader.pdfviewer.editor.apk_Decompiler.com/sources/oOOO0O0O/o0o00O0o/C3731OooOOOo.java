package oOOO0O0O.o0O00o0o;

import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0O00o0o.OooOOOo  reason: case insensitive filesystem */
public final class C3731OooOOOo {
    private static final File FD_SIZE_LIST = new File("/proc/self/fd");
    public static final boolean HISPj7KHQ7 = (Build.VERSION.SDK_INT < 29);
    private static final int MAXIMUM_FDS_FOR_HARDWARE_CONFIGS_P = 20000;
    private static final int MINIMUM_DECODES_BETWEEN_FD_CHECKS = 50;
    private static final int REDUCED_MAX_FDS_FOR_HARDWARE_CONFIGS_P = 500;
    private static final String TAG = "HardwareConfig";
    public static final boolean Wja3o2vx62 = true;
    private static volatile C3731OooOOOo instance;
    private int decodesSinceLastFdCheck;
    private boolean isFdSizeBelowHardwareLimit = true;
    private final AtomicBoolean isHardwareConfigAllowedByAppState = new AtomicBoolean(false);
    private final int sdkBasedMaxFdCount = 20000;

    public static C3731OooOOOo HISPj7KHQ7() {
        if (instance == null) {
            synchronized (C3731OooOOOo.class) {
                try {
                    if (instance == null) {
                        instance = new C3731OooOOOo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public final void DxDJysLV5r() {
        OooO0o.HISPj7KHQ7();
        this.isHardwareConfigAllowedByAppState.set(true);
    }

    public final int Wja3o2vx62() {
        if (Build.VERSION.SDK_INT == 28) {
            for (String startsWith : Arrays.asList(new String[]{"GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013"})) {
                if (Build.MODEL.startsWith(startsWith)) {
                    return 500;
                }
            }
        }
        return this.sdkBasedMaxFdCount;
    }

    public final boolean eyd3OXAZgV(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        if (!z) {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "Hardware config disallowed by caller");
            }
            return false;
        } else if (!Wja3o2vx62) {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "Hardware config disallowed by sdk");
            }
            return false;
        } else if (HISPj7KHQ7 && !this.isHardwareConfigAllowedByAppState.get()) {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "Hardware config disallowed by app state");
            }
            return false;
        } else if (z2) {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "Hardware config disallowed because exif orientation is required");
            }
            return false;
        } else if (i < 0 || i2 < 0) {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "Hardware config disallowed because of invalid dimensions");
            }
            return false;
        } else {
            synchronized (this) {
                try {
                    int i3 = this.decodesSinceLastFdCheck + 1;
                    this.decodesSinceLastFdCheck = i3;
                    if (i3 >= 50) {
                        this.decodesSinceLastFdCheck = 0;
                        int length = FD_SIZE_LIST.list().length;
                        long Wja3o2vx622 = (long) Wja3o2vx62();
                        boolean z4 = ((long) length) < Wja3o2vx622;
                        this.isFdSizeBelowHardwareLimit = z4;
                        if (!z4 && Log.isLoggable("Downsampler", 5)) {
                            Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + Wja3o2vx622);
                        }
                    }
                    z3 = this.isFdSizeBelowHardwareLimit;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z3) {
                return true;
            }
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "Hardware config disallowed because there are insufficient FDs");
            }
            return false;
        }
    }
}
