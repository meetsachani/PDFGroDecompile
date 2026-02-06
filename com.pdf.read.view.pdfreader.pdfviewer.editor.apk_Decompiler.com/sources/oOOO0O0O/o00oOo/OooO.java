package oOOO0O0O.o00OOO;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oOO00O.BsUTWEAMAI;
import oOOO0O0O.oOO00O.Wja3o2vx62;
import oOOO0O0O.oOO00O.eyd3OXAZgV;

public final class OooO {
    private static final int DEFAULT_BUFFER_SIZE = 128;
    private final boolean allowNonIdrKeyframes;
    private final BsUTWEAMAI bitArray;
    private byte[] buffer;
    private int bufferLength;
    private final boolean detectAccessUnits;
    private boolean isFilling;
    private long nalUnitStartPosition;
    private long nalUnitTimeUs;
    private int nalUnitType;
    private final C2210OoooO00 output;
    private final SparseArray<Wja3o2vx62> pps = new SparseArray<>();
    private C2299OooO0oo previousSliceHeader = new Object();
    private boolean randomAccessIndicator;
    private boolean readingSample;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private C2299OooO0oo sliceHeader = new Object();
    private final SparseArray<eyd3OXAZgV> sps = new SparseArray<>();

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, oOOO0O0O.o00OOO.OooO0oo] */
    /* JADX WARNING: type inference failed for: r1v4, types: [java.lang.Object, oOOO0O0O.o00OOO.OooO0oo] */
    public OooO(C2210OoooO00 ooooO00, boolean z, boolean z2) {
        this.output = ooooO00;
        this.allowNonIdrKeyframes = z;
        this.detectAccessUnits = z2;
        byte[] bArr = new byte[128];
        this.buffer = bArr;
        this.bitArray = new BsUTWEAMAI(bArr, 0, 0);
        cWbN6pumKk();
    }

    public final void BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        this.pps.append(wja3o2vx62.HISPj7KHQ7, wja3o2vx62);
    }

    public final boolean DxDJysLV5r() {
        return this.detectAccessUnits;
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0153  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(byte[] r24, int r25, int r26) {
        /*
            r23 = this;
            r0 = r23
            r1 = r25
            boolean r2 = r0.isFilling
            if (r2 != 0) goto L_0x0009
            return
        L_0x0009:
            int r2 = r26 - r1
            byte[] r3 = r0.buffer
            int r4 = r3.length
            int r5 = r0.bufferLength
            int r6 = r5 + r2
            r7 = 2
            if (r4 >= r6) goto L_0x001d
            int r5 = r5 + r2
            int r5 = r5 * r7
            byte[] r3 = java.util.Arrays.copyOf(r3, r5)
            r0.buffer = r3
        L_0x001d:
            byte[] r3 = r0.buffer
            int r4 = r0.bufferLength
            r5 = r24
            java.lang.System.arraycopy(r5, r1, r3, r4, r2)
            int r1 = r0.bufferLength
            int r1 = r1 + r2
            r0.bufferLength = r1
            oOOO0O0O.oOO00O.BsUTWEAMAI r2 = r0.bitArray
            byte[] r3 = r0.buffer
            r4 = 0
            r2.SJowARcXwM(r3, r4, r1)
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            r2 = 8
            boolean r1 = r1.Wja3o2vx62(r2)
            if (r1 != 0) goto L_0x003e
            return
        L_0x003e:
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            r1.OooO00o()
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            int r10 = r1.BsUTWEAMAI(r7)
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            r2 = 5
            r1.OooO0O0(r2)
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 != 0) goto L_0x0058
            return
        L_0x0058:
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            r1.R7N8DF4OVS()
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 != 0) goto L_0x0066
            return
        L_0x0066:
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            int r11 = r1.R7N8DF4OVS()
            boolean r1 = r0.detectAccessUnits
            if (r1 != 0) goto L_0x0078
            r0.isFilling = r4
            oOOO0O0O.o00OOO.OooO0oo r1 = r0.sliceHeader
            r1.BsUTWEAMAI(r11)
            return
        L_0x0078:
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 != 0) goto L_0x0081
            return
        L_0x0081:
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            int r13 = r1.R7N8DF4OVS()
            android.util.SparseArray<oOOO0O0O.oOO00O.Wja3o2vx62> r1 = r0.pps
            int r1 = r1.indexOfKey(r13)
            if (r1 >= 0) goto L_0x0092
            r0.isFilling = r4
            return
        L_0x0092:
            android.util.SparseArray<oOOO0O0O.oOO00O.Wja3o2vx62> r1 = r0.pps
            java.lang.Object r1 = r1.get(r13)
            oOOO0O0O.oOO00O.Wja3o2vx62 r1 = (oOOO0O0O.oOO00O.Wja3o2vx62) r1
            android.util.SparseArray<oOOO0O0O.oOO00O.eyd3OXAZgV> r3 = r0.sps
            int r5 = r1.Wja3o2vx62
            java.lang.Object r3 = r3.get(r5)
            r9 = r3
            oOOO0O0O.oOO00O.eyd3OXAZgV r9 = (oOOO0O0O.oOO00O.eyd3OXAZgV) r9
            boolean r3 = r9.OooO00o
            if (r3 == 0) goto L_0x00b7
            oOOO0O0O.oOO00O.BsUTWEAMAI r3 = r0.bitArray
            boolean r3 = r3.Wja3o2vx62(r7)
            if (r3 != 0) goto L_0x00b2
            return
        L_0x00b2:
            oOOO0O0O.oOO00O.BsUTWEAMAI r3 = r0.bitArray
            r3.OooO0O0(r7)
        L_0x00b7:
            oOOO0O0O.oOO00O.BsUTWEAMAI r3 = r0.bitArray
            int r5 = r9.OooO0OO
            boolean r3 = r3.Wja3o2vx62(r5)
            if (r3 != 0) goto L_0x00c2
            return
        L_0x00c2:
            oOOO0O0O.oOO00O.BsUTWEAMAI r3 = r0.bitArray
            int r12 = r3.BsUTWEAMAI(r5)
            boolean r3 = r9.OooO0O0
            r5 = 1
            if (r3 != 0) goto L_0x00f7
            oOOO0O0O.oOO00O.BsUTWEAMAI r3 = r0.bitArray
            boolean r3 = r3.Wja3o2vx62(r5)
            if (r3 != 0) goto L_0x00d6
            return
        L_0x00d6:
            oOOO0O0O.oOO00O.BsUTWEAMAI r3 = r0.bitArray
            boolean r3 = r3.DxDJysLV5r()
            if (r3 == 0) goto L_0x00f2
            oOOO0O0O.oOO00O.BsUTWEAMAI r6 = r0.bitArray
            boolean r6 = r6.Wja3o2vx62(r5)
            if (r6 != 0) goto L_0x00e7
            return
        L_0x00e7:
            oOOO0O0O.oOO00O.BsUTWEAMAI r6 = r0.bitArray
            boolean r6 = r6.DxDJysLV5r()
            r14 = r3
            r15 = r5
            r16 = r6
            goto L_0x00fa
        L_0x00f2:
            r14 = r3
            r15 = r4
        L_0x00f4:
            r16 = r15
            goto L_0x00fa
        L_0x00f7:
            r14 = r4
            r15 = r14
            goto L_0x00f4
        L_0x00fa:
            int r3 = r0.nalUnitType
            if (r3 != r2) goto L_0x0101
            r17 = r5
            goto L_0x0103
        L_0x0101:
            r17 = r4
        L_0x0103:
            if (r17 == 0) goto L_0x0117
            oOOO0O0O.oOO00O.BsUTWEAMAI r2 = r0.bitArray
            boolean r2 = r2.eyd3OXAZgV()
            if (r2 != 0) goto L_0x010e
            return
        L_0x010e:
            oOOO0O0O.oOO00O.BsUTWEAMAI r2 = r0.bitArray
            int r2 = r2.R7N8DF4OVS()
            r18 = r2
            goto L_0x0119
        L_0x0117:
            r18 = r4
        L_0x0119:
            boolean r1 = r1.eyd3OXAZgV
            int r2 = r9.OooO0Oo
            if (r2 != 0) goto L_0x0153
            oOOO0O0O.oOO00O.BsUTWEAMAI r2 = r0.bitArray
            int r3 = r9.OooO0o0
            boolean r2 = r2.Wja3o2vx62(r3)
            if (r2 != 0) goto L_0x012a
            return
        L_0x012a:
            oOOO0O0O.oOO00O.BsUTWEAMAI r2 = r0.bitArray
            int r2 = r2.BsUTWEAMAI(r3)
            if (r1 == 0) goto L_0x014c
            if (r14 != 0) goto L_0x014c
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 != 0) goto L_0x013d
            return
        L_0x013d:
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            int r1 = r1.cWbN6pumKk()
            r20 = r1
            r19 = r2
            r21 = r4
        L_0x0149:
            r22 = r21
            goto L_0x0192
        L_0x014c:
            r19 = r2
            r20 = r4
        L_0x0150:
            r21 = r20
            goto L_0x0149
        L_0x0153:
            if (r2 != r5) goto L_0x018d
            boolean r2 = r9.OooO0o
            if (r2 != 0) goto L_0x018d
            oOOO0O0O.oOO00O.BsUTWEAMAI r2 = r0.bitArray
            boolean r2 = r2.eyd3OXAZgV()
            if (r2 != 0) goto L_0x0162
            return
        L_0x0162:
            oOOO0O0O.oOO00O.BsUTWEAMAI r2 = r0.bitArray
            int r2 = r2.cWbN6pumKk()
            if (r1 == 0) goto L_0x0184
            if (r14 != 0) goto L_0x0184
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 != 0) goto L_0x0175
            return
        L_0x0175:
            oOOO0O0O.oOO00O.BsUTWEAMAI r1 = r0.bitArray
            int r1 = r1.cWbN6pumKk()
            r22 = r1
            r21 = r2
            r19 = r4
            r20 = r19
            goto L_0x0192
        L_0x0184:
            r21 = r2
            r19 = r4
            r20 = r19
            r22 = r20
            goto L_0x0192
        L_0x018d:
            r19 = r4
            r20 = r19
            goto L_0x0150
        L_0x0192:
            oOOO0O0O.o00OOO.OooO0oo r8 = r0.sliceHeader
            r8.DxDJysLV5r(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r0.isFilling = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.OooO.HISPj7KHQ7(byte[], int, int):void");
    }

    public final void OyIbF7L6XB(long j, int i, long j2, boolean z) {
        this.nalUnitType = i;
        this.nalUnitTimeUs = j2;
        this.nalUnitStartPosition = j;
        this.randomAccessIndicator = z;
        if (!this.allowNonIdrKeyframes || i != 1) {
            if (!this.detectAccessUnits) {
                return;
            }
            if (!(i == 5 || i == 1 || i == 2)) {
                return;
            }
        }
        C2299OooO0oo oooO0oo = this.previousSliceHeader;
        this.previousSliceHeader = this.sliceHeader;
        this.sliceHeader = oooO0oo;
        oooO0oo.Wja3o2vx62();
        this.bufferLength = 0;
        this.isFilling = true;
    }

    public final void R7N8DF4OVS(eyd3OXAZgV eyd3oxazgv) {
        this.sps.append(eyd3oxazgv.DxDJysLV5r, eyd3oxazgv);
    }

    public final void SJowARcXwM() {
        boolean eyd3OXAZgV = this.allowNonIdrKeyframes ? this.sliceHeader.eyd3OXAZgV() : this.randomAccessIndicator;
        boolean z = this.sampleIsKeyframe;
        int i = this.nalUnitType;
        boolean z2 = true;
        if (i != 5 && (!eyd3OXAZgV || i != 1)) {
            z2 = false;
        }
        this.sampleIsKeyframe = z | z2;
    }

    public final void Wja3o2vx62(long j) {
        SJowARcXwM();
        this.nalUnitStartPosition = j;
        long j2 = this.sampleTimeUs;
        if (j2 != C.TIME_UNSET) {
            boolean z = this.sampleIsKeyframe;
            this.output.HISPj7KHQ7(j2, z ? 1 : 0, (int) (j - this.samplePosition), 0, (C2199Oooo) null);
        }
        this.readingSample = false;
    }

    public final void cWbN6pumKk() {
        this.isFilling = false;
        this.readingSample = false;
        this.sliceHeader.Wja3o2vx62();
    }

    public final boolean eyd3OXAZgV(long j, int i, boolean z) {
        if (this.nalUnitType == 9 || (this.detectAccessUnits && C2299OooO0oo.HISPj7KHQ7(this.sliceHeader, this.previousSliceHeader))) {
            if (z && this.readingSample) {
                long j2 = this.nalUnitStartPosition;
                int i2 = i + ((int) (j - j2));
                long j3 = this.sampleTimeUs;
                if (j3 != C.TIME_UNSET) {
                    boolean z2 = this.sampleIsKeyframe;
                    this.output.HISPj7KHQ7(j3, z2 ? 1 : 0, (int) (j2 - this.samplePosition), i2, (C2199Oooo) null);
                }
            }
            this.samplePosition = this.nalUnitStartPosition;
            this.sampleTimeUs = this.nalUnitTimeUs;
            this.sampleIsKeyframe = false;
            this.readingSample = true;
        }
        SJowARcXwM();
        return this.sampleIsKeyframe;
    }
}
