package oOOO0O0O.o0OOo0Oo;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooOo0  reason: case insensitive filesystem */
public abstract class C4242OooOo0 {
    public static void HISPj7KHQ7(AudioTrack audioTrack, C4223OooO0oo oooO0oo) {
        LogSessionId HISPj7KHQ7 = oooO0oo.HISPj7KHQ7();
        if (!HISPj7KHQ7.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            audioTrack.setLogSessionId(HISPj7KHQ7);
        }
    }
}
