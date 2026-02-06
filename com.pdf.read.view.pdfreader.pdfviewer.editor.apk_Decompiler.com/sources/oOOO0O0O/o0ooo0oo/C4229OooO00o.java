package oOOO0O0O.o0OOo0Oo;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0Ooo.oOO00O;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooO00o  reason: case insensitive filesystem */
public abstract class C4229OooO00o {
    private static final AudioAttributes DEFAULT_AUDIO_ATTRIBUTES = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

    public static int[] HISPj7KHQ7() {
        o00O0O builder = ImmutableList.builder();
        oOO00O it2 = C4230OooO0O0.ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS.keySet().iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(num.intValue()).setSampleRate(48000).build(), DEFAULT_AUDIO_ATTRIBUTES)) {
                builder.Ooooo0o(num);
            }
        }
        builder.Ooooo0o(2);
        return HISPj7KHQ7.BsUTWEAMAI(builder.OoooooO());
    }

    public static int Wja3o2vx62(int i, int i2) {
        for (int i3 = 8; i3 > 0; i3--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(C4650Oooo0o0.OooO0o0(i3)).build(), DEFAULT_AUDIO_ATTRIBUTES)) {
                return i3;
            }
        }
        return 0;
    }
}
