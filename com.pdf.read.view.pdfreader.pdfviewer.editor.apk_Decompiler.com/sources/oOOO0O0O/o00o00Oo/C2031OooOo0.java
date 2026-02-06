package oOOO0O0O.o00O00oO;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* renamed from: oOOO0O0O.o00O00oO.OooOo0  reason: case insensitive filesystem */
public abstract class C2031OooOo0 {
    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o00O00oO.OooO0OO, java.lang.Object] */
    public static C2017OooO0Oo HISPj7KHQ7(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return C2017OooO0Oo.DxDJysLV5r;
        }
        ? obj = new Object();
        obj.BsUTWEAMAI();
        obj.cWbN6pumKk(z);
        return obj.DxDJysLV5r();
    }
}
