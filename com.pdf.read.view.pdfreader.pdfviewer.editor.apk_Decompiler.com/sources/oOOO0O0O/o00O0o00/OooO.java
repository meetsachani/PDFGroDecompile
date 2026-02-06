package oOOO0O0O.o00O0O00;

import android.media.MediaCodecInfo;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public abstract class OooO {
    /* access modifiers changed from: private */
    public static Boolean shouldIgnorePerformancePoints;

    public static int eyd3OXAZgV(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        if (C1919OooOo0o.HISPj7KHQ7 < 29) {
            return 0;
        }
        Boolean bool = shouldIgnorePerformancePoints;
        if (bool == null || !bool.booleanValue()) {
            return C2069OooO0oo.HISPj7KHQ7(videoCapabilities, i, i2, d);
        }
        return 0;
    }
}
