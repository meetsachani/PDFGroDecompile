package oOOO0O0O.oOO0o0oO;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;

/* renamed from: oOOO0O0O.oOO0o0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9080Wja3o2vx62 {
    public static final C9080Wja3o2vx62 BsUTWEAMAI = new C9080Wja3o2vx62("kyber768-aes", 3, PsExtractor.AUDIO_STREAM, true);
    public static final C9080Wja3o2vx62 DxDJysLV5r = new C9080Wja3o2vx62("kyber512-aes", 2, 128, true);
    public static final C9080Wja3o2vx62 HISPj7KHQ7 = new C9080Wja3o2vx62("kyber512", 2, 128, false);
    public static final C9080Wja3o2vx62 R7N8DF4OVS = new C9080Wja3o2vx62("kyber1024-aes", 4, 256, true);
    public static final C9080Wja3o2vx62 Wja3o2vx62 = new C9080Wja3o2vx62("kyber768", 3, PsExtractor.AUDIO_STREAM, false);
    public static final C9080Wja3o2vx62 eyd3OXAZgV = new C9080Wja3o2vx62("kyber1024", 4, 256, false);
    private final int k;
    private final String name;
    private final int sessionKeySize;
    private final boolean usingAes;

    public C9080Wja3o2vx62(String str, int i, int i2, boolean z) {
        this.name = str;
        this.k = i;
        this.sessionKeySize = i2;
        this.usingAes = z;
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }
}
