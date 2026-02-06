package oOOO0O0O.o00O00oO;

import android.media.AudioFormat;
import android.media.AudioTrack;
import com.google.common.collect.ImmutableList;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: oOOO0O0O.o00O00oO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C2058Wja3o2vx62 {
    public static ImmutableList<Integer> HISPj7KHQ7(SJowARcXwM sJowARcXwM) {
        o00O0O builder = ImmutableList.builder();
        oOO00O it2 = C2010BsUTWEAMAI.Wja3o2vx62.keySet().iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            int intValue = num.intValue();
            if (C1919OooOo0o.HISPj7KHQ7 >= C1919OooOo0o.OooO0o(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7)) {
                builder.Ooooo0o(num);
            }
        }
        builder.Ooooo0o(2);
        return builder.OoooooO();
    }

    public static int Wja3o2vx62(int i, int i2, SJowARcXwM sJowARcXwM) {
        for (int i3 = 10; i3 > 0; i3--) {
            int OooO0oo = C1919OooOo0o.OooO0oo(i3);
            if (OooO0oo != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(OooO0oo).build(), sJowARcXwM.HISPj7KHQ7().HISPj7KHQ7)) {
                return i3;
            }
        }
        return 0;
    }
}
