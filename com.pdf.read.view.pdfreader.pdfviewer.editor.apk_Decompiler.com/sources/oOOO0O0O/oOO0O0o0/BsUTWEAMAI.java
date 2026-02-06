package oOOO0O0O.oOO0o0o0;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;

public final class BsUTWEAMAI implements C8949eyd3OXAZgV {
    public static final BsUTWEAMAI o0000OO = new BsUTWEAMAI("mceliece348864f", 12, 3488, 64, poly3488, true, 128);
    public static final BsUTWEAMAI o0000OO0;
    public static final BsUTWEAMAI o0000OOO = new BsUTWEAMAI("mceliece460896", 13, 4608, 96, poly4608, false, PsExtractor.AUDIO_STREAM);
    public static final BsUTWEAMAI o0000OOo = new BsUTWEAMAI("mceliece460896f", 13, 4608, 96, poly4608, true, PsExtractor.AUDIO_STREAM);
    public static final BsUTWEAMAI o0000Oo = new BsUTWEAMAI("mceliece6688128f", 13, 6688, 128, poly6688, true, 256);
    public static final BsUTWEAMAI o0000Oo0 = new BsUTWEAMAI("mceliece6688128", 13, 6688, 128, poly6688, false, 256);
    public static final BsUTWEAMAI o0000OoO = new BsUTWEAMAI("mceliece6960119", 13, 6960, 119, poly6960, false, 256);
    public static final BsUTWEAMAI o0000o0 = new BsUTWEAMAI("mceliece6960119f", 13, 6960, 119, poly6960, true, 256);
    public static final BsUTWEAMAI o0000o0O = new BsUTWEAMAI("mceliece8192128", 13, 8192, 128, poly8192, false, 256);
    public static final BsUTWEAMAI o0000o0o = new BsUTWEAMAI("mceliece8192128f", 13, 8192, 128, poly8192, true, 256);
    private static int[] poly3488;
    private static int[] poly4608 = {10, 9, 6, 0};
    private static int[] poly6688 = {7, 2, 1, 0};
    private static int[] poly6960 = {8, 0};
    private static int[] poly8192 = {7, 2, 1, 0};
    private final int defaultKeySize;
    private final eyd3OXAZgV engine;
    private final int m;
    private final int n;
    private final String name;
    private final int t;
    private final boolean usePivots;

    static {
        int[] iArr = {3, 1, 0};
        poly3488 = iArr;
        o0000OO0 = new BsUTWEAMAI("mceliece348864", 12, 3488, 64, iArr, false, 128);
    }

    public BsUTWEAMAI(String str, int i, int i2, int i3, int[] iArr, boolean z, int i4) {
        this.name = str;
        this.m = i;
        this.n = i2;
        this.t = i3;
        this.usePivots = z;
        this.defaultKeySize = i4;
        this.engine = new eyd3OXAZgV(i, z, i2, i3, iArr, i4);
    }

    public final eyd3OXAZgV HISPj7KHQ7() {
        return this.engine;
    }

    public final String Wja3o2vx62() {
        return this.name;
    }

    public final int eyd3OXAZgV() {
        return this.t;
    }
}
