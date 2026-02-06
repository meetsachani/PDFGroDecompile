package oOOO0O0O.ooooO0O0;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;

/* renamed from: oOOO0O0O.ooooO0O0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C10025eyd3OXAZgV implements C8949eyd3OXAZgV {
    public static final C10025eyd3OXAZgV o0000OO = new C10025eyd3OXAZgV("bike192", 24659, 206, 199, PsExtractor.AUDIO_STREAM);
    public static final C10025eyd3OXAZgV o0000OO0 = new C10025eyd3OXAZgV("bike128", 12323, 142, 134, 128);
    public static final C10025eyd3OXAZgV o0000OOO = new C10025eyd3OXAZgV("bike256", 40973, 274, 264, 256);
    private C10023HISPj7KHQ7 bikeEngine;
    private final int defaultKeySize;
    private int l = 256;
    private String name;
    private int nbIter = 5;
    private int r;
    private int t;
    private int tau = 3;
    private int w;

    public C10025eyd3OXAZgV(String str, int i, int i2, int i3, int i4) {
        this.name = str;
        this.r = i;
        this.w = i2;
        this.t = i3;
        this.defaultKeySize = i4;
        this.bikeEngine = new C10023HISPj7KHQ7(i, i2, i3);
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }

    public final int Wja3o2vx62() {
        return (this.r + 7) / 8;
    }
}
