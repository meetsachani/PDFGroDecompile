package oOOO0O0O.o00OO0O;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import oOOO0O0O.o00O00O.C1913OooOOOo;

public final class OyIbF7L6XB implements R7N8DF4OVS {
    private int currentByte;
    private final C1913OooOOOo data;
    private final int fieldSize;
    private final int sampleCount;
    private int sampleIndex;

    public OyIbF7L6XB(Wja3o2vx62 wja3o2vx62) {
        C1913OooOOOo oooOOOo = wja3o2vx62.eyd3OXAZgV;
        this.data = oooOOOo;
        oooOOOo.OooOooO(12);
        this.fieldSize = oooOOOo.OooOo0O() & 255;
        this.sampleCount = oooOOOo.OooOo0O();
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
            return this.data.OooOOo();
        }
        if (i == 16) {
            return this.data.OooOo();
        }
        int i2 = this.sampleIndex;
        this.sampleIndex = i2 + 1;
        if (i2 % 2 != 0) {
            return this.currentByte & 15;
        }
        int OooOOo = this.data.OooOOo();
        this.currentByte = OooOOo;
        return (OooOOo & PsExtractor.VIDEO_STREAM_MASK) >> 4;
    }
}
