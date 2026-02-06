package oOOO0O0O.o00OOOO0;

import androidx.media3.common.ParserException;
import androidx.media3.common.Wja3o2vx62;
import java.math.RoundingMode;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class eyd3OXAZgV implements Wja3o2vx62 {
    private final C2186OooOOo extractorOutput;
    private final Wja3o2vx62 format;
    private long outputFrameCount;
    private int pendingOutputBytes;
    private long startTimeUs;
    private final int targetSampleSizeBytes;
    private final C2210OoooO00 trackOutput;
    private final BsUTWEAMAI wavFormat;

    public eyd3OXAZgV(C2186OooOOo oooOOo, C2210OoooO00 ooooO00, BsUTWEAMAI bsUTWEAMAI, String str, int i) {
        this.extractorOutput = oooOOo;
        this.trackOutput = ooooO00;
        this.wavFormat = bsUTWEAMAI;
        int i2 = bsUTWEAMAI.DxDJysLV5r;
        int i3 = bsUTWEAMAI.HISPj7KHQ7;
        int i4 = (i2 * i3) / 8;
        int i5 = bsUTWEAMAI.eyd3OXAZgV;
        if (i5 == i4) {
            int i6 = bsUTWEAMAI.Wja3o2vx62;
            int i7 = i6 * i4;
            int i8 = i7 * 8;
            int max = Math.max(i4, i7 / 10);
            this.targetSampleSizeBytes = max;
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OooooOo(str);
            oooOO0O.OooOooO(i8);
            oooOO0O.OoooOoo(i8);
            oooOO0O.OoooOOO(max);
            oooOO0O.OooOooo(i3);
            oooOO0O.Oooooo0(i6);
            oooOO0O.OoooOoO(i);
            this.format = new Wja3o2vx62(oooOO0O);
            return;
        }
        throw ParserException.createForMalformedContainer("Expected block size: " + i4 + "; got: " + i5, (Throwable) null);
    }

    public final void HISPj7KHQ7(int i, long j) {
        this.extractorOutput.SJowARcXwM(new SJowARcXwM(this.wavFormat, 1, (long) i, j));
        this.trackOutput.Wja3o2vx62(this.format);
    }

    public final void Wja3o2vx62(long j) {
        this.startTimeUs = j;
        this.pendingOutputBytes = 0;
        this.outputFrameCount = 0;
    }

    public final boolean eyd3OXAZgV(C2187OooOOo0 oooOOo0, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
            if (i <= 0 || (i2 = this.pendingOutputBytes) >= (i3 = this.targetSampleSizeBytes)) {
                BsUTWEAMAI bsUTWEAMAI = this.wavFormat;
                int i4 = bsUTWEAMAI.eyd3OXAZgV;
                int i5 = this.pendingOutputBytes / i4;
            } else {
                int DxDJysLV5r = this.trackOutput.DxDJysLV5r(oooOOo0, (int) Math.min((long) (i3 - i2), j2), true);
                if (DxDJysLV5r == -1) {
                    j2 = 0;
                } else {
                    this.pendingOutputBytes += DxDJysLV5r;
                    j2 -= (long) DxDJysLV5r;
                }
            }
        }
        BsUTWEAMAI bsUTWEAMAI2 = this.wavFormat;
        int i42 = bsUTWEAMAI2.eyd3OXAZgV;
        int i52 = this.pendingOutputBytes / i42;
        if (i52 > 0) {
            long j3 = this.startTimeUs;
            long j4 = this.outputFrameCount;
            long j5 = (long) bsUTWEAMAI2.Wja3o2vx62;
            int i6 = C1919OooOo0o.HISPj7KHQ7;
            int i7 = i52 * i42;
            int i8 = this.pendingOutputBytes - i7;
            this.trackOutput.HISPj7KHQ7(j3 + C1919OooOo0o.OooOoo0(j4, 1000000, j5, RoundingMode.FLOOR), 1, i7, i8, (C2199Oooo) null);
            this.outputFrameCount += (long) i52;
            this.pendingOutputBytes = i8;
        }
        return i <= 0;
    }
}
