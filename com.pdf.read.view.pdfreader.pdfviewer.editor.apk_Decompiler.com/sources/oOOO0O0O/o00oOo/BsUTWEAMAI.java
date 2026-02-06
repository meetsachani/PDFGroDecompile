package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class BsUTWEAMAI implements OooO0O0 {
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private int bytesRead = 0;
    private Wja3o2vx62 format;
    private String formatId;
    private boolean hasCRC = false;
    private final OooOOOO headerScratchBits;
    private final C1913OooOOOo headerScratchBytes;
    private final String language;
    private boolean lastByteWasAC = false;
    private C2210OoooO00 output;
    private final int roleFlags;
    private long sampleDurationUs;
    private int sampleSize;
    private int state = 0;
    private long timeUs = C.TIME_UNSET;

    public BsUTWEAMAI(String str, int i) {
        OooOOOO oooOOOO = new OooOOOO(new byte[16], 16);
        this.headerScratchBits = oooOOOO;
        this.headerScratchBytes = new C1913OooOOOo(oooOOOO.HISPj7KHQ7);
        this.language = str;
        this.roleFlags = i;
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        this.output = oooOOo.track(oooo0o.eyd3OXAZgV(), 1);
    }

    public final void DxDJysLV5r(boolean z) {
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0116  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r12) {
        /*
            r11 = this;
            oOOO0O0O.o00O0OoO.OoooO00 r0 = r11.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r0)
        L_0x0005:
            int r0 = r12.HISPj7KHQ7()
            if (r0 <= 0) goto L_0x0138
            int r0 = r11.state
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x00e7
            if (r0 == r2) goto L_0x0058
            if (r0 == r1) goto L_0x0017
            goto L_0x0005
        L_0x0017:
            int r0 = r12.HISPj7KHQ7()
            int r1 = r11.sampleSize
            int r4 = r11.bytesRead
            int r1 = r1 - r4
            int r0 = java.lang.Math.min(r0, r1)
            oOOO0O0O.o00O0OoO.OoooO00 r1 = r11.output
            r1.eyd3OXAZgV(r12, r0, r3)
            int r1 = r11.bytesRead
            int r1 = r1 + r0
            r11.bytesRead = r1
            int r0 = r11.sampleSize
            if (r1 != r0) goto L_0x0005
            long r0 = r11.timeUs
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r2 = r3
        L_0x003f:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r2)
            oOOO0O0O.o00O0OoO.OoooO00 r4 = r11.output
            long r5 = r11.timeUs
            int r8 = r11.sampleSize
            r10 = 0
            r7 = 1
            r9 = 0
            r4.HISPj7KHQ7(r5, r7, r8, r9, r10)
            long r0 = r11.timeUs
            long r4 = r11.sampleDurationUs
            long r0 = r0 + r4
            r11.timeUs = r0
            r11.state = r3
            goto L_0x0005
        L_0x0058:
            oOOO0O0O.o00O00O.OooOOOo r0 = r11.headerScratchBytes
            byte[] r0 = r0.DxDJysLV5r()
            int r2 = r12.HISPj7KHQ7()
            int r4 = r11.bytesRead
            r5 = 16
            int r4 = 16 - r4
            int r2 = java.lang.Math.min(r2, r4)
            int r4 = r11.bytesRead
            r12.OooO00o(r0, r4, r2)
            int r0 = r11.bytesRead
            int r0 = r0 + r2
            r11.bytesRead = r0
            if (r0 != r5) goto L_0x0005
            oOOO0O0O.o00O00O.OooOOOO r0 = r11.headerScratchBits
            r0.OooO0o0(r3)
            oOOO0O0O.o00O00O.OooOOOO r0 = r11.headerScratchBits
            oOOO0O0O.o00O0OoO.BsUTWEAMAI r0 = oOOO0O0O.o00O0OoO.C2215R7N8DF4OVS.Wja3o2vx62(r0)
            androidx.media3.common.Wja3o2vx62 r2 = r11.format
            java.lang.String r4 = "audio/ac4"
            int r6 = r0.HISPj7KHQ7
            if (r2 == 0) goto L_0x009b
            int r7 = r2.OooOOoo
            if (r1 != r7) goto L_0x009b
            int r7 = r2.OooOo00
            if (r6 != r7) goto L_0x009b
            java.lang.String r2 = r2.OooO0o0
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x00c4
        L_0x009b:
            oOOO0O0O.o00O000.OooOO0O r2 = new oOOO0O0O.o00O000.OooOO0O
            r2.<init>()
            java.lang.String r7 = r11.formatId
            r2.OoooO0(r7)
            r2.OooooOo(r4)
            r2.OooOooo(r1)
            r2.Oooooo0(r6)
            java.lang.String r4 = r11.language
            r2.o000oOoO(r4)
            int r4 = r11.roleFlags
            r2.OooooO0(r4)
            androidx.media3.common.Wja3o2vx62 r4 = new androidx.media3.common.Wja3o2vx62
            r4.<init>(r2)
            r11.format = r4
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r11.output
            r2.Wja3o2vx62(r4)
        L_0x00c4:
            int r2 = r0.Wja3o2vx62
            r11.sampleSize = r2
            int r0 = r0.eyd3OXAZgV
            long r6 = (long) r0
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = r6 * r8
            androidx.media3.common.Wja3o2vx62 r0 = r11.format
            int r0 = r0.OooOo00
            long r8 = (long) r0
            long r6 = r6 / r8
            r11.sampleDurationUs = r6
            oOOO0O0O.o00O00O.OooOOOo r0 = r11.headerScratchBytes
            r0.OooOooO(r3)
            oOOO0O0O.o00O0OoO.OoooO00 r0 = r11.output
            oOOO0O0O.o00O00O.OooOOOo r2 = r11.headerScratchBytes
            r0.eyd3OXAZgV(r2, r5, r3)
            r11.state = r1
            goto L_0x0005
        L_0x00e7:
            int r0 = r12.HISPj7KHQ7()
            if (r0 <= 0) goto L_0x0005
            boolean r0 = r11.lastByteWasAC
            r4 = 172(0xac, float:2.41E-43)
            if (r0 != 0) goto L_0x00ff
            int r0 = r12.OooOOo()
            if (r0 != r4) goto L_0x00fb
            r0 = r2
            goto L_0x00fc
        L_0x00fb:
            r0 = r3
        L_0x00fc:
            r11.lastByteWasAC = r0
            goto L_0x00e7
        L_0x00ff:
            int r0 = r12.OooOOo()
            if (r0 != r4) goto L_0x0107
            r4 = r2
            goto L_0x0108
        L_0x0107:
            r4 = r3
        L_0x0108:
            r11.lastByteWasAC = r4
            r4 = 65
            r5 = 64
            if (r0 == r5) goto L_0x0112
            if (r0 != r4) goto L_0x00e7
        L_0x0112:
            if (r0 != r4) goto L_0x0116
            r0 = r2
            goto L_0x0117
        L_0x0116:
            r0 = r3
        L_0x0117:
            r11.hasCRC = r0
            r11.state = r2
            oOOO0O0O.o00O00O.OooOOOo r0 = r11.headerScratchBytes
            byte[] r0 = r0.DxDJysLV5r()
            r6 = -84
            r0[r3] = r6
            oOOO0O0O.o00O00O.OooOOOo r0 = r11.headerScratchBytes
            byte[] r0 = r0.DxDJysLV5r()
            boolean r3 = r11.hasCRC
            if (r3 == 0) goto L_0x0130
            goto L_0x0131
        L_0x0130:
            r4 = r5
        L_0x0131:
            byte r3 = (byte) r4
            r0[r2] = r3
            r11.bytesRead = r1
            goto L_0x0005
        L_0x0138:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.BsUTWEAMAI.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.timeUs = j;
    }

    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.lastByteWasAC = false;
        this.hasCRC = false;
        this.timeUs = C.TIME_UNSET;
    }
}
