package oOOO0O0O.oOO0oOOO;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0oOOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9121DxDJysLV5r implements C8949eyd3OXAZgV {
    public static final C9121DxDJysLV5r o0000OO = new C9121DxDJysLV5r("saberkem128r3", 3, 128);
    public static final C9121DxDJysLV5r o0000OO0 = new C9121DxDJysLV5r("lightsaberkem128r3", 2, 128);
    public static final C9121DxDJysLV5r o0000OOO = new C9121DxDJysLV5r("firesaberkem128r3", 4, 128);
    public static final C9121DxDJysLV5r o0000OOo = new C9121DxDJysLV5r("lightsaberkem192r3", 2, PsExtractor.AUDIO_STREAM);
    public static final C9121DxDJysLV5r o0000Oo = new C9121DxDJysLV5r("firesaberkem192r3", 4, PsExtractor.AUDIO_STREAM);
    public static final C9121DxDJysLV5r o0000Oo0 = new C9121DxDJysLV5r("saberkem192r3", 3, PsExtractor.AUDIO_STREAM);
    public static final C9121DxDJysLV5r o0000OoO = new C9121DxDJysLV5r("lightsaberkem256r3", 2, 256);
    public static final C9121DxDJysLV5r o0000o0 = new C9121DxDJysLV5r("saberkem256r3", 3, 256);
    public static final C9121DxDJysLV5r o0000o0O = new C9121DxDJysLV5r("firesaberkem256r3", 4, 256);
    private final int defaultKeySize;
    private final C9124Wja3o2vx62 engine;
    private final int l;
    private final String name;

    public C9121DxDJysLV5r(String str, int i, int i2) {
        this.name = str;
        this.l = i;
        this.defaultKeySize = i2;
        this.engine = new C9124Wja3o2vx62(i, i2);
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }
}
