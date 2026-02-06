package oOOO0O0O.o00O00oO;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.google.common.collect.ImmutableSet;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo.C5218Ooooooo;

/* renamed from: oOOO0O0O.o00O00oO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C2012HISPj7KHQ7 {
    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.common.collect.OoooO00, oOOO0O0O.o0Ooo.Ooooooo] */
    private static ImmutableSet<Integer> HISPj7KHQ7() {
        ? ooooooo = new C5218Ooooooo(4);
        ooooooo.Ooooooo(8, 7);
        int i = C1919OooOo0o.HISPj7KHQ7;
        if (i >= 31) {
            ooooooo.Ooooooo(26, 27);
        }
        if (i >= 33) {
            ooooooo.OooO00o(30);
        }
        return ooooooo.ooOO();
    }

    public static boolean Wja3o2vx62(AudioManager audioManager, C2015OooO0O0 oooO0O0) {
        AudioDeviceInfo[] audioDeviceInfoArr;
        if (oooO0O0 == null) {
            audioManager.getClass();
            audioDeviceInfoArr = audioManager.getDevices(2);
        } else {
            audioDeviceInfoArr = new AudioDeviceInfo[]{oooO0O0.HISPj7KHQ7};
        }
        ImmutableSet<Integer> HISPj7KHQ7 = HISPj7KHQ7();
        for (AudioDeviceInfo type : audioDeviceInfoArr) {
            if (HISPj7KHQ7.contains(Integer.valueOf(type.getType()))) {
                return true;
            }
        }
        return false;
    }
}
