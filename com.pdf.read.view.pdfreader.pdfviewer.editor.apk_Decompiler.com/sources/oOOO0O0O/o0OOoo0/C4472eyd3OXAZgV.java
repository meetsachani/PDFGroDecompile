package oOOO0O0O.o0OOoo0;

import com.google.android.exoplayer2.ParserException;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4472eyd3OXAZgV implements C4471Wja3o2vx62 {
    private final C4319OooO0oo extractorOutput;
    private final Oooo000 format;
    private long outputFrameCount;
    private int pendingOutputBytes;
    private long startTimeUs;
    private final int targetSampleSizeBytes;
    private final C4336OooOoO0 trackOutput;
    private final C4467BsUTWEAMAI wavFormat;

    public C4472eyd3OXAZgV(C4319OooO0oo oooO0oo, C4336OooOoO0 oooOoO0, C4467BsUTWEAMAI bsUTWEAMAI, String str, int i) {
        this.extractorOutput = oooO0oo;
        this.trackOutput = oooOoO0;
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
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.OoooOO0(str);
            oooOooo.OooOo0o(i8);
            oooOooo.Oooo(i8);
            oooOooo.Oooo0o(max);
            oooOooo.OooOo(i3);
            oooOooo.o000oOoO(i6);
            oooOooo.Oooo0oo(i);
            this.format = new Oooo000(oooOooo);
            return;
        }
        throw ParserException.createForMalformedContainer("Expected block size: " + i4 + "; got: " + i5, (Throwable) null);
    }

    public final void HISPj7KHQ7(int i, long j) {
        this.extractorOutput.BsUTWEAMAI(new cWbN6pumKk(this.wavFormat, 1, (long) i, j));
        this.trackOutput.Wja3o2vx62(this.format);
    }

    public final void Wja3o2vx62(long j) {
        this.startTimeUs = j;
        this.pendingOutputBytes = 0;
        this.outputFrameCount = 0;
    }

    public final boolean eyd3OXAZgV(C4318OooO0oO oooO0oO, long j) {
        int i;
        int i2;
        int i3;
        long j2 = j;
        while (true) {
            i = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
            if (i <= 0 || (i2 = this.pendingOutputBytes) >= (i3 = this.targetSampleSizeBytes)) {
                C4467BsUTWEAMAI bsUTWEAMAI = this.wavFormat;
                int i4 = bsUTWEAMAI.eyd3OXAZgV;
                int i5 = this.pendingOutputBytes / i4;
            } else {
                int eyd3OXAZgV = this.trackOutput.eyd3OXAZgV(oooO0oO, (int) Math.min((long) (i3 - i2), j2), true);
                if (eyd3OXAZgV == -1) {
                    j2 = 0;
                } else {
                    this.pendingOutputBytes += eyd3OXAZgV;
                    j2 -= (long) eyd3OXAZgV;
                }
            }
        }
        C4467BsUTWEAMAI bsUTWEAMAI2 = this.wavFormat;
        int i42 = bsUTWEAMAI2.eyd3OXAZgV;
        int i52 = this.pendingOutputBytes / i42;
        if (i52 > 0) {
            int i6 = i52 * i42;
            int i7 = this.pendingOutputBytes - i6;
            this.trackOutput.HISPj7KHQ7(this.startTimeUs + C4650Oooo0o0.OooOoO0(this.outputFrameCount, 1000000, (long) bsUTWEAMAI2.Wja3o2vx62), 1, i6, i7, (C4330OooOo) null);
            this.outputFrameCount += (long) i52;
            this.pendingOutputBytes = i7;
        }
        return i <= 0;
    }
}
