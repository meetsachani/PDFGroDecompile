package oOOO0O0O.o0oo0ooo;

import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oo0ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public class C6637HISPj7KHQ7 {
    private static final double FACTOR = 0.7d;
    public static final C6637HISPj7KHQ7 HISPj7KHQ7 = new C6637HISPj7KHQ7(255, 255, 255);
    public static final C6637HISPj7KHQ7 Wja3o2vx62 = new C6637HISPj7KHQ7(0, 0, 0);
    private int value;

    static {
        new C6637HISPj7KHQ7(PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM);
        new C6637HISPj7KHQ7(128, 128, 128);
        new C6637HISPj7KHQ7(64, 64, 64);
        new C6637HISPj7KHQ7(255, 0, 0);
        new C6637HISPj7KHQ7(255, 175, 175);
        new C6637HISPj7KHQ7(255, 200, 0);
        new C6637HISPj7KHQ7(255, 255, 0);
        new C6637HISPj7KHQ7(0, 255, 0);
        new C6637HISPj7KHQ7(255, 0, 255);
        new C6637HISPj7KHQ7(0, 255, 255);
        new C6637HISPj7KHQ7(0, 0, 255);
    }

    public C6637HISPj7KHQ7(int i, int i2, int i3, int i4) {
        BsUTWEAMAI(i);
        BsUTWEAMAI(i2);
        BsUTWEAMAI(i3);
        BsUTWEAMAI(i4);
        this.value = ((i & 255) << 16) | ((i4 & 255) << 24) | ((i2 & 255) << 8) | (i3 & 255);
    }

    public static void BsUTWEAMAI(int i) {
        if (i < 0 || i > 255) {
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("color.value.outside.range.0.255", new Object[0]));
        }
    }

    public final int DxDJysLV5r() {
        return (this.value >> 16) & 255;
    }

    public final int HISPj7KHQ7() {
        return (this.value >> 24) & 255;
    }

    public final int Wja3o2vx62() {
        return this.value & 255;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C6637HISPj7KHQ7) && ((C6637HISPj7KHQ7) obj).value == this.value;
    }

    public final int eyd3OXAZgV() {
        return (this.value >> 8) & 255;
    }

    public int hashCode() {
        return this.value;
    }

    public final String toString() {
        return "Color value[" + Integer.toString(this.value, 16) + d9.i.e;
    }

    public C6637HISPj7KHQ7(int i, int i2, int i3) {
        this(i, i2, i3, 255);
    }
}
