package oOOO0O0O.o00O00oO;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import oOOO0O0O.o00O00o.C1953OooOOOo;

/* renamed from: oOOO0O0O.o00O00oO.OooOoOO  reason: case insensitive filesystem */
public abstract class C2036OooOoOO {
    public static void HISPj7KHQ7(AudioTrack audioTrack, C1953OooOOOo oooOOOo) {
        LogSessionId HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
        if (!HISPj7KHQ7.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            audioTrack.setLogSessionId(HISPj7KHQ7);
        }
    }
}
