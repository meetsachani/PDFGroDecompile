package oOOO0O0O.o00O00oO;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O00oO.OooOo0O  reason: case insensitive filesystem */
public abstract class C2032OooOo0O {
    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o00O00oO.OooO0OO, java.lang.Object] */
    public static C2017OooO0Oo HISPj7KHQ7(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        int HISPj7KHQ7 = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (HISPj7KHQ7 == 0) {
            return C2017OooO0Oo.DxDJysLV5r;
        }
        ? obj = new Object();
        boolean z2 = C1919OooOo0o.HISPj7KHQ7 > 32 && HISPj7KHQ7 == 2;
        obj.BsUTWEAMAI();
        obj.R7N8DF4OVS(z2);
        obj.cWbN6pumKk(z);
        return obj.DxDJysLV5r();
    }
}
