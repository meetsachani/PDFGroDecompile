package oOOO0O0O.o0OOoOOO;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOOO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4405cWbN6pumKk implements C4383BsUTWEAMAI {
    private int currentByte;
    private final C4643OooOoo0 data;
    private final int fieldSize;
    private final int sampleCount;
    private int sampleIndex;

    public C4405cWbN6pumKk(C4404Wja3o2vx62 wja3o2vx62) {
        C4643OooOoo0 oooOoo0 = wja3o2vx62.eyd3OXAZgV;
        this.data = oooOoo0;
        oooOoo0.OooOoOO(12);
        this.fieldSize = oooOoo0.OooOo00() & 255;
        this.sampleCount = oooOoo0.OooOo00();
    }

    public final int HISPj7KHQ7() {
        return -1;
    }

    public final int getSampleCount() {
        return this.sampleCount;
    }

    public final int readNextSampleSize() {
        int i = this.fieldSize;
        if (i == 8) {
            return this.data.OooOOOo();
        }
        if (i == 16) {
            return this.data.OooOo0O();
        }
        int i2 = this.sampleIndex;
        this.sampleIndex = i2 + 1;
        if (i2 % 2 != 0) {
            return this.currentByte & 15;
        }
        int OooOOOo = this.data.OooOOOo();
        this.currentByte = OooOOOo;
        return (OooOOOo & PsExtractor.VIDEO_STREAM_MASK) >> 4;
    }
}
