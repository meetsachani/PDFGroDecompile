package oOOO0O0O.o0OOoOo0;

import androidx.annotation.Nullable;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4338OooOoo;
import oOOO0O0O.o0OOo0oO.C4339OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo0.OooO0o0  reason: case insensitive filesystem */
public final class C4459OooO0o0 extends C4457OooO0OO {
    @Nullable
    private C4339OooOoo0 commentHeader;
    private int previousPacketBlockSize;
    private boolean seenFirstAudioPacket;
    @Nullable
    private C4338OooOoo vorbisIdHeader;
    @Nullable
    private C4458OooO0Oo vorbisSetup;

    public final long BsUTWEAMAI(C4643OooOoo0 oooOoo0) {
        int i = 0;
        if ((oooOoo0.DxDJysLV5r()[0] & 1) == 1) {
            return -1;
        }
        byte b2 = oooOoo0.DxDJysLV5r()[0];
        C4458OooO0Oo oooO0Oo = this.vorbisSetup;
        C3607eyd3OXAZgV.OooO0o0(oooO0Oo);
        boolean z = oooO0Oo.DxDJysLV5r[(b2 >> 1) & (255 >>> (8 - oooO0Oo.BsUTWEAMAI))].HISPj7KHQ7;
        C4338OooOoo oooOoo = oooO0Oo.HISPj7KHQ7;
        int i2 = !z ? oooOoo.BsUTWEAMAI : oooOoo.R7N8DF4OVS;
        if (this.seenFirstAudioPacket) {
            i = (this.previousPacketBlockSize + i2) / 4;
        }
        long j = (long) i;
        if (oooOoo0.Wja3o2vx62() < oooOoo0.R7N8DF4OVS() + 4) {
            byte[] copyOf = Arrays.copyOf(oooOoo0.DxDJysLV5r(), oooOoo0.R7N8DF4OVS() + 4);
            oooOoo0.OooOoO0(copyOf, copyOf.length);
        } else {
            oooOoo0.OooOoO(oooOoo0.R7N8DF4OVS() + 4);
        }
        byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
        DxDJysLV5r[oooOoo0.R7N8DF4OVS() - 4] = (byte) ((int) (j & 255));
        DxDJysLV5r[oooOoo0.R7N8DF4OVS() - 3] = (byte) ((int) ((j >>> 8) & 255));
        DxDJysLV5r[oooOoo0.R7N8DF4OVS() - 2] = (byte) ((int) ((j >>> 16) & 255));
        DxDJysLV5r[oooOoo0.R7N8DF4OVS() - 1] = (byte) ((int) ((j >>> 24) & 255));
        this.seenFirstAudioPacket = true;
        this.previousPacketBlockSize = i2;
        return j;
    }

    public final void DxDJysLV5r(long j) {
        super.DxDJysLV5r(j);
        int i = 0;
        this.seenFirstAudioPacket = j != 0;
        C4338OooOoo oooOoo = this.vorbisIdHeader;
        if (oooOoo != null) {
            i = oooOoo.BsUTWEAMAI;
        }
        this.previousPacketBlockSize = i;
    }

    public final void SJowARcXwM(boolean z) {
        super.SJowARcXwM(z);
        if (z) {
            this.vorbisSetup = null;
            this.vorbisIdHeader = null;
            this.commentHeader = null;
        }
        this.previousPacketBlockSize = 0;
        this.seenFirstAudioPacket = false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:158:0x03b4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x03b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cWbN6pumKk(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r23, long r24, oOOO0O0O.o0OOoOo0.C4455OooO00o r26) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r26
            oOOO0O0O.o0OOoOo0.OooO0Oo r3 = r0.vorbisSetup
            r4 = 0
            if (r3 == 0) goto L_0x0011
            oOOO0O0O.o0OOo0O.Oooo000 r1 = r2.HISPj7KHQ7
            r1.getClass()
            return r4
        L_0x0011:
            oOOO0O0O.o0OOo0oO.OooOoo r6 = r0.vorbisIdHeader
            r3 = 1
            r5 = 4
            if (r6 != 0) goto L_0x006c
            oOOO0O0O.o0OOo0oO.C4340OooOooO.DxDJysLV5r(r3, r1, r4)
            r23.OooO0oo()
            int r10 = r23.OooOOOo()
            int r11 = r23.OooO0oo()
            int r4 = r23.OooO0Oo()
            if (r4 > 0) goto L_0x002d
            r12 = -1
            goto L_0x002e
        L_0x002d:
            r12 = r4
        L_0x002e:
            int r4 = r23.OooO0Oo()
            if (r4 > 0) goto L_0x0036
            r13 = -1
            goto L_0x0037
        L_0x0036:
            r13 = r4
        L_0x0037:
            r23.OooO0Oo()
            int r4 = r23.OooOOOo()
            r6 = r4 & 15
            double r6 = (double) r6
            r14 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r6 = java.lang.Math.pow(r14, r6)
            int r6 = (int) r6
            r4 = r4 & 240(0xf0, float:3.36E-43)
            int r4 = r4 >> r5
            double r4 = (double) r4
            double r4 = java.lang.Math.pow(r14, r4)
            int r15 = (int) r4
            r23.OooOOOo()
            byte[] r4 = r23.DxDJysLV5r()
            int r1 = r23.R7N8DF4OVS()
            byte[] r16 = java.util.Arrays.copyOf(r4, r1)
            oOOO0O0O.o0OOo0oO.OooOoo r1 = new oOOO0O0O.o0OOo0oO.OooOoo
            r9 = r1
            r14 = r6
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r0.vorbisIdHeader = r1
        L_0x0069:
            r8 = 0
            goto L_0x03b0
        L_0x006c:
            oOOO0O0O.o0OOo0oO.OooOoo0 r9 = r0.commentHeader
            if (r9 != 0) goto L_0x0077
            oOOO0O0O.o0OOo0oO.OooOoo0 r1 = oOOO0O0O.o0OOo0oO.C4340OooOooO.eyd3OXAZgV(r1, r3, r3)
            r0.commentHeader = r1
            goto L_0x0069
        L_0x0077:
            int r10 = r23.R7N8DF4OVS()
            byte[] r10 = new byte[r10]
            byte[] r11 = r23.DxDJysLV5r()
            int r12 = r23.R7N8DF4OVS()
            java.lang.System.arraycopy(r11, r4, r10, r4, r12)
            r11 = 5
            oOOO0O0O.o0OOo0oO.C4340OooOooO.DxDJysLV5r(r11, r1, r4)
            int r12 = r23.OooOOOo()
            int r12 = r12 + r3
            oOOO0O0O.o0OOo0oO.OooOoOO r13 = new oOOO0O0O.o0OOo0oO.OooOoOO
            byte[] r14 = r23.DxDJysLV5r()
            r13.<init>(r14)
            int r1 = r23.BsUTWEAMAI()
            r14 = 8
            int r1 = r1 * r14
            r13.DxDJysLV5r(r1)
            r1 = r4
        L_0x00a5:
            r15 = 24
            r7 = 16
            if (r1 >= r12) goto L_0x01a4
            int r14 = r13.eyd3OXAZgV(r15)
            r8 = 5653314(0x564342, float:7.92198E-39)
            if (r14 != r8) goto L_0x018c
            int r7 = r13.eyd3OXAZgV(r7)
            int r8 = r13.eyd3OXAZgV(r15)
            long[] r14 = new long[r8]
            boolean r15 = r13.Wja3o2vx62()
            r17 = 0
            if (r15 != 0) goto L_0x00ff
            boolean r15 = r13.Wja3o2vx62()
            r4 = 0
        L_0x00cb:
            if (r4 >= r8) goto L_0x00f9
            if (r15 == 0) goto L_0x00e7
            boolean r19 = r13.Wja3o2vx62()
            if (r19 == 0) goto L_0x00e2
            int r19 = r13.eyd3OXAZgV(r11)
            int r5 = r19 + 1
            r20 = r12
            long r11 = (long) r5
            r14[r4] = r11
        L_0x00e0:
            r5 = 5
            goto L_0x00f2
        L_0x00e2:
            r20 = r12
            r14[r4] = r17
            goto L_0x00e0
        L_0x00e7:
            r5 = r11
            r20 = r12
            int r11 = r13.eyd3OXAZgV(r5)
            int r11 = r11 + r3
            long r11 = (long) r11
            r14[r4] = r11
        L_0x00f2:
            int r4 = r4 + 1
            r11 = r5
            r12 = r20
            r5 = 4
            goto L_0x00cb
        L_0x00f9:
            r20 = r12
        L_0x00fb:
            r21 = r10
            r4 = 4
            goto L_0x012e
        L_0x00ff:
            r5 = r11
            r20 = r12
            int r4 = r13.eyd3OXAZgV(r5)
            int r4 = r4 + r3
            r5 = 0
        L_0x0108:
            if (r5 >= r8) goto L_0x00fb
            int r11 = r8 - r5
            int r11 = oOOO0O0O.o0OOo0oO.C4340OooOooO.HISPj7KHQ7(r11)
            int r11 = r13.eyd3OXAZgV(r11)
            r12 = 0
        L_0x0115:
            if (r12 >= r11) goto L_0x0127
            if (r5 >= r8) goto L_0x0127
            r21 = r10
            r15 = r11
            long r10 = (long) r4
            r14[r5] = r10
            int r5 = r5 + 1
            int r12 = r12 + 1
            r11 = r15
            r10 = r21
            goto L_0x0115
        L_0x0127:
            r21 = r10
            int r4 = r4 + 1
            r10 = r21
            goto L_0x0108
        L_0x012e:
            int r5 = r13.eyd3OXAZgV(r4)
            r10 = 2
            if (r5 > r10) goto L_0x0178
            if (r5 == r3) goto L_0x0139
            if (r5 != r10) goto L_0x016b
        L_0x0139:
            r10 = 32
            r13.DxDJysLV5r(r10)
            r13.DxDJysLV5r(r10)
            int r10 = r13.eyd3OXAZgV(r4)
            int r10 = r10 + r3
            r13.DxDJysLV5r(r3)
            if (r5 != r3) goto L_0x0160
            if (r7 == 0) goto L_0x0164
            long r4 = (long) r8
            long r7 = (long) r7
            double r4 = (double) r4
            r11 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = (double) r7
            double r11 = r11 / r7
            double r4 = java.lang.Math.pow(r4, r11)
            double r4 = java.lang.Math.floor(r4)
            long r4 = (long) r4
            r17 = r4
            goto L_0x0164
        L_0x0160:
            long r4 = (long) r8
            long r7 = (long) r7
            long r17 = r4 * r7
        L_0x0164:
            long r4 = (long) r10
            long r4 = r4 * r17
            int r4 = (int) r4
            r13.DxDJysLV5r(r4)
        L_0x016b:
            int r1 = r1 + 1
            r12 = r20
            r10 = r21
            r4 = 0
            r5 = 4
            r11 = 5
            r14 = 8
            goto L_0x00a5
        L_0x0178:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "lookup type greater than 2 not decodable: "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x018c:
            r2 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "expected code book to start with [0x56, 0x43, 0x42] at "
            r1.<init>(r3)
            int r3 = r13.HISPj7KHQ7()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x01a4:
            r21 = r10
            r1 = 6
            int r4 = r13.eyd3OXAZgV(r1)
            int r4 = r4 + r3
            r5 = 0
        L_0x01ad:
            if (r5 >= r4) goto L_0x01c0
            int r8 = r13.eyd3OXAZgV(r7)
            if (r8 != 0) goto L_0x01b8
            int r5 = r5 + 1
            goto L_0x01ad
        L_0x01b8:
            java.lang.String r1 = "placeholder of time domain transforms not zeroed out"
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x01c0:
            int r4 = r13.eyd3OXAZgV(r1)
            int r4 = r4 + r3
            r5 = 0
        L_0x01c6:
            r8 = 3
            if (r5 >= r4) goto L_0x0279
            int r10 = r13.eyd3OXAZgV(r7)
            if (r10 == 0) goto L_0x024b
            if (r10 != r3) goto L_0x0237
            r11 = 5
            int r10 = r13.eyd3OXAZgV(r11)
            int[] r11 = new int[r10]
            r12 = 0
            r14 = -1
        L_0x01da:
            if (r12 >= r10) goto L_0x01ec
            r15 = 4
            int r1 = r13.eyd3OXAZgV(r15)
            r11[r12] = r1
            if (r1 <= r14) goto L_0x01e6
            r14 = r1
        L_0x01e6:
            int r12 = r12 + 1
            r1 = 6
            r15 = 24
            goto L_0x01da
        L_0x01ec:
            int r14 = r14 + 1
            int[] r1 = new int[r14]
            r12 = 0
        L_0x01f1:
            if (r12 >= r14) goto L_0x0219
            int r15 = r13.eyd3OXAZgV(r8)
            int r15 = r15 + r3
            r1[r12] = r15
            r15 = 2
            int r20 = r13.eyd3OXAZgV(r15)
            r15 = 8
            if (r20 <= 0) goto L_0x0206
            r13.DxDJysLV5r(r15)
        L_0x0206:
            r8 = 0
        L_0x0207:
            int r7 = r3 << r20
            if (r8 >= r7) goto L_0x0213
            r13.DxDJysLV5r(r15)
            int r8 = r8 + 1
            r15 = 8
            goto L_0x0207
        L_0x0213:
            int r12 = r12 + 1
            r7 = 16
            r8 = 3
            goto L_0x01f1
        L_0x0219:
            r7 = 2
            r13.DxDJysLV5r(r7)
            r7 = 4
            int r8 = r13.eyd3OXAZgV(r7)
            r7 = 0
            r12 = 0
            r14 = 0
        L_0x0225:
            if (r7 >= r10) goto L_0x0270
            r15 = r11[r7]
            r15 = r1[r15]
            int r12 = r12 + r15
        L_0x022c:
            if (r14 >= r12) goto L_0x0234
            r13.DxDJysLV5r(r8)
            int r14 = r14 + 1
            goto L_0x022c
        L_0x0234:
            int r7 = r7 + 1
            goto L_0x0225
        L_0x0237:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "floor type greater than 1 not decodable: "
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x024b:
            r1 = 8
            r13.DxDJysLV5r(r1)
            r7 = 16
            r13.DxDJysLV5r(r7)
            r13.DxDJysLV5r(r7)
            r7 = 6
            r13.DxDJysLV5r(r7)
            r13.DxDJysLV5r(r1)
            r7 = 4
            int r8 = r13.eyd3OXAZgV(r7)
            int r8 = r8 + r3
            r7 = 0
        L_0x0266:
            if (r7 >= r8) goto L_0x0270
            r13.DxDJysLV5r(r1)
            int r7 = r7 + 1
            r1 = 8
            goto L_0x0266
        L_0x0270:
            int r5 = r5 + 1
            r1 = 6
            r7 = 16
            r15 = 24
            goto L_0x01c6
        L_0x0279:
            int r4 = r13.eyd3OXAZgV(r1)
            int r4 = r4 + r3
            r5 = 0
        L_0x027f:
            if (r5 >= r4) goto L_0x02ea
            r7 = 16
            int r8 = r13.eyd3OXAZgV(r7)
            r7 = 2
            if (r8 > r7) goto L_0x02e2
            r7 = 24
            r13.DxDJysLV5r(r7)
            r13.DxDJysLV5r(r7)
            r13.DxDJysLV5r(r7)
            int r8 = r13.eyd3OXAZgV(r1)
            int r8 = r8 + r3
            r1 = 8
            r13.DxDJysLV5r(r1)
            int[] r10 = new int[r8]
            r11 = 0
        L_0x02a2:
            if (r11 >= r8) goto L_0x02c1
            r12 = 3
            int r14 = r13.eyd3OXAZgV(r12)
            boolean r15 = r13.Wja3o2vx62()
            if (r15 == 0) goto L_0x02b5
            r15 = 5
            int r17 = r13.eyd3OXAZgV(r15)
            goto L_0x02b8
        L_0x02b5:
            r15 = 5
            r17 = 0
        L_0x02b8:
            int r17 = r17 * 8
            int r17 = r17 + r14
            r10[r11] = r17
            int r11 = r11 + 1
            goto L_0x02a2
        L_0x02c1:
            r12 = 3
            r15 = 5
            r11 = 0
        L_0x02c4:
            if (r11 >= r8) goto L_0x02de
            r14 = 0
        L_0x02c7:
            if (r14 >= r1) goto L_0x02d9
            r17 = r10[r11]
            int r19 = r3 << r14
            r17 = r17 & r19
            if (r17 == 0) goto L_0x02d4
            r13.DxDJysLV5r(r1)
        L_0x02d4:
            int r14 = r14 + 1
            r1 = 8
            goto L_0x02c7
        L_0x02d9:
            int r11 = r11 + 1
            r1 = 8
            goto L_0x02c4
        L_0x02de:
            int r5 = r5 + 1
            r1 = 6
            goto L_0x027f
        L_0x02e2:
            java.lang.String r1 = "residueType greater than 2 is not decodable"
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x02ea:
            int r4 = r13.eyd3OXAZgV(r1)
            int r4 = r4 + r3
            r1 = 0
        L_0x02f0:
            if (r1 >= r4) goto L_0x0373
            r5 = 16
            int r7 = r13.eyd3OXAZgV(r5)
            if (r7 == 0) goto L_0x0310
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "mapping type other than 0 not supported: "
            r5.<init>(r8)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            java.lang.String r7 = "VorbisUtil"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.eyd3OXAZgV(r7, r5)
            r5 = 2
            r11 = 4
            goto L_0x0368
        L_0x0310:
            boolean r5 = r13.Wja3o2vx62()
            if (r5 == 0) goto L_0x031d
            r5 = 4
            int r7 = r13.eyd3OXAZgV(r5)
            int r7 = r7 + r3
            goto L_0x031e
        L_0x031d:
            r7 = r3
        L_0x031e:
            boolean r5 = r13.Wja3o2vx62()
            int r8 = r6.HISPj7KHQ7
            if (r5 == 0) goto L_0x0343
            r5 = 8
            int r10 = r13.eyd3OXAZgV(r5)
            int r10 = r10 + r3
            r5 = 0
        L_0x032e:
            if (r5 >= r10) goto L_0x0343
            int r11 = r8 + -1
            int r12 = oOOO0O0O.o0OOo0oO.C4340OooOooO.HISPj7KHQ7(r11)
            r13.DxDJysLV5r(r12)
            int r11 = oOOO0O0O.o0OOo0oO.C4340OooOooO.HISPj7KHQ7(r11)
            r13.DxDJysLV5r(r11)
            int r5 = r5 + 1
            goto L_0x032e
        L_0x0343:
            r5 = 2
            int r10 = r13.eyd3OXAZgV(r5)
            if (r10 != 0) goto L_0x036b
            if (r7 <= r3) goto L_0x0356
            r10 = 0
        L_0x034d:
            if (r10 >= r8) goto L_0x0356
            r11 = 4
            r13.DxDJysLV5r(r11)
            int r10 = r10 + 1
            goto L_0x034d
        L_0x0356:
            r11 = 4
            r8 = 0
        L_0x0358:
            if (r8 >= r7) goto L_0x0368
            r10 = 8
            r13.DxDJysLV5r(r10)
            r13.DxDJysLV5r(r10)
            r13.DxDJysLV5r(r10)
            int r8 = r8 + 1
            goto L_0x0358
        L_0x0368:
            int r1 = r1 + 1
            goto L_0x02f0
        L_0x036b:
            java.lang.String r1 = "to reserved bits must be zero after mapping coupling steps"
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0373:
            r1 = 6
            int r1 = r13.eyd3OXAZgV(r1)
            int r4 = r1 + 1
            oOOO0O0O.o00O0OoO.OoooOO0[] r10 = new oOOO0O0O.o00O0OoO.C2212OoooOO0[r4]
            r5 = 0
        L_0x037d:
            if (r5 >= r4) goto L_0x039a
            boolean r7 = r13.Wja3o2vx62()
            r8 = 16
            r13.eyd3OXAZgV(r8)
            r13.eyd3OXAZgV(r8)
            r11 = 8
            r13.eyd3OXAZgV(r11)
            oOOO0O0O.o00O0OoO.OoooOO0 r12 = new oOOO0O0O.o00O0OoO.OoooOO0
            r12.<init>(r7)
            r10[r5] = r12
            int r5 = r5 + 1
            goto L_0x037d
        L_0x039a:
            boolean r4 = r13.Wja3o2vx62()
            if (r4 == 0) goto L_0x03fe
            int r1 = oOOO0O0O.o0OOo0oO.C4340OooOooO.HISPj7KHQ7(r1)
            oOOO0O0O.o0OOoOo0.OooO0Oo r4 = new oOOO0O0O.o0OOoOo0.OooO0Oo
            r5 = r4
            r7 = r9
            r8 = r21
            r9 = r10
            r10 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            r8 = r4
        L_0x03b0:
            r0.vorbisSetup = r8
            if (r8 != 0) goto L_0x03b5
            return r3
        L_0x03b5:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            oOOO0O0O.o0OOo0oO.OooOoo r4 = r8.HISPj7KHQ7
            byte[] r5 = r4.cWbN6pumKk
            r1.add(r5)
            byte[] r5 = r8.eyd3OXAZgV
            r1.add(r5)
            oOOO0O0O.o0OOo0oO.OooOoo0 r5 = r8.Wja3o2vx62
            java.lang.String[] r5 = r5.HISPj7KHQ7
            com.google.common.collect.ImmutableList r5 = com.google.common.collect.ImmutableList.copyOf((E[]) r5)
            com.google.android.exoplayer2.metadata.Metadata r5 = oOOO0O0O.o0OOo0oO.C4340OooOooO.Wja3o2vx62(r5)
            oOOO0O0O.o0OOo0O.OooOooo r6 = new oOOO0O0O.o0OOo0O.OooOooo
            r6.<init>()
            java.lang.String r7 = "audio/vorbis"
            r6.OoooOO0(r7)
            int r7 = r4.DxDJysLV5r
            r6.OooOo0o(r7)
            int r7 = r4.eyd3OXAZgV
            r6.Oooo(r7)
            int r7 = r4.HISPj7KHQ7
            r6.OooOo(r7)
            int r4 = r4.Wja3o2vx62
            r6.o000oOoO(r4)
            r6.Oooo0O0(r1)
            r6.Oooo0oO(r5)
            oOOO0O0O.o0OOo0O.Oooo000 r1 = new oOOO0O0O.o0OOo0O.Oooo000
            r1.<init>(r6)
            r2.HISPj7KHQ7 = r1
            return r3
        L_0x03fe:
            java.lang.String r1 = "framing bit after modes not set as expected"
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo0.C4459OooO0o0.cWbN6pumKk(oOOO0O0O.o0Oo0Oo.OooOoo0, long, oOOO0O0O.o0OOoOo0.OooO00o):boolean");
    }
}
