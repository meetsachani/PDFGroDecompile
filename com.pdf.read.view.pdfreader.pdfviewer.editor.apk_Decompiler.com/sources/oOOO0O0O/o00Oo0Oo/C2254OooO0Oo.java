package oOOO0O0O.o00OO0OO;

import java.util.Arrays;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2208OoooO;
import oOOO0O0O.o00O0OoO.o000oOoO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OO0OO.OooO0Oo  reason: case insensitive filesystem */
public final class C2254OooO0Oo extends OooO0O0 {
    private C2208OoooO commentHeader;
    private int previousPacketBlockSize;
    private boolean seenFirstAudioPacket;
    private o000oOoO vorbisIdHeader;
    private OooO0OO vorbisSetup;

    public final long BsUTWEAMAI(C1913OooOOOo oooOOOo) {
        int i = 0;
        if ((oooOOOo.DxDJysLV5r()[0] & 1) == 1) {
            return -1;
        }
        byte b2 = oooOOOo.DxDJysLV5r()[0];
        OooO0OO oooO0OO = this.vorbisSetup;
        C8253OooO0Oo.OooOOOO(oooO0OO);
        boolean z = oooO0OO.DxDJysLV5r[(b2 >> 1) & (255 >>> (8 - oooO0OO.BsUTWEAMAI))].HISPj7KHQ7;
        o000oOoO o000oooo = oooO0OO.HISPj7KHQ7;
        int i2 = !z ? o000oooo.BsUTWEAMAI : o000oooo.R7N8DF4OVS;
        if (this.seenFirstAudioPacket) {
            i = (this.previousPacketBlockSize + i2) / 4;
        }
        long j = (long) i;
        if (oooOOOo.Wja3o2vx62() < oooOOOo.R7N8DF4OVS() + 4) {
            byte[] copyOf = Arrays.copyOf(oooOOOo.DxDJysLV5r(), oooOOOo.R7N8DF4OVS() + 4);
            oooOOOo.OooOoo0(copyOf, copyOf.length);
        } else {
            oooOOOo.OooOoo(oooOOOo.R7N8DF4OVS() + 4);
        }
        byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
        DxDJysLV5r[oooOOOo.R7N8DF4OVS() - 4] = (byte) ((int) (j & 255));
        DxDJysLV5r[oooOOOo.R7N8DF4OVS() - 3] = (byte) ((int) ((j >>> 8) & 255));
        DxDJysLV5r[oooOOOo.R7N8DF4OVS() - 2] = (byte) ((int) ((j >>> 16) & 255));
        DxDJysLV5r[oooOOOo.R7N8DF4OVS() - 1] = (byte) ((int) ((j >>> 24) & 255));
        this.seenFirstAudioPacket = true;
        this.previousPacketBlockSize = i2;
        return j;
    }

    public final void DxDJysLV5r(long j) {
        super.DxDJysLV5r(j);
        int i = 0;
        this.seenFirstAudioPacket = j != 0;
        o000oOoO o000oooo = this.vorbisIdHeader;
        if (o000oooo != null) {
            i = o000oooo.BsUTWEAMAI;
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

    /* JADX WARNING: Removed duplicated region for block: B:151:0x036f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0370  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cWbN6pumKk(oOOO0O0O.o00O00O.C1913OooOOOo r23, long r24, oOOO0O0O.o00OO0OO.OooO00o r26) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r26
            oOOO0O0O.o00OO0OO.OooO0OO r3 = r0.vorbisSetup
            r4 = 0
            if (r3 == 0) goto L_0x0011
            androidx.media3.common.Wja3o2vx62 r1 = r2.HISPj7KHQ7
            r1.getClass()
            return r4
        L_0x0011:
            oOOO0O0O.o00O0OoO.o000oOoO r6 = r0.vorbisIdHeader
            r3 = 1
            r5 = 4
            if (r6 != 0) goto L_0x006c
            oOOO0O0O.o00O0OoO.C2213OoooOOO.DxDJysLV5r(r3, r1, r4)
            r23.OooOO0()
            int r10 = r23.OooOOo()
            int r11 = r23.OooOO0()
            int r4 = r23.OooO0o()
            if (r4 > 0) goto L_0x002d
            r12 = -1
            goto L_0x002e
        L_0x002d:
            r12 = r4
        L_0x002e:
            int r4 = r23.OooO0o()
            if (r4 > 0) goto L_0x0036
            r13 = -1
            goto L_0x0037
        L_0x0036:
            r13 = r4
        L_0x0037:
            r23.OooO0o()
            int r4 = r23.OooOOo()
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
            r23.OooOOo()
            byte[] r4 = r23.DxDJysLV5r()
            int r1 = r23.R7N8DF4OVS()
            byte[] r16 = java.util.Arrays.copyOf(r4, r1)
            oOOO0O0O.o00O0OoO.o000oOoO r1 = new oOOO0O0O.o00O0OoO.o000oOoO
            r9 = r1
            r14 = r6
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r0.vorbisIdHeader = r1
        L_0x0069:
            r8 = 0
            goto L_0x036b
        L_0x006c:
            oOOO0O0O.o00O0OoO.OoooO r9 = r0.commentHeader
            if (r9 != 0) goto L_0x0077
            oOOO0O0O.o00O0OoO.OoooO r1 = oOOO0O0O.o00O0OoO.C2213OoooOOO.eyd3OXAZgV(r1, r3, r3)
            r0.commentHeader = r1
            goto L_0x0069
        L_0x0077:
            int r10 = r23.R7N8DF4OVS()
            byte[] r10 = new byte[r10]
            byte[] r11 = r23.DxDJysLV5r()
            int r12 = r23.R7N8DF4OVS()
            java.lang.System.arraycopy(r11, r4, r10, r4, r12)
            r11 = 5
            oOOO0O0O.o00O0OoO.C2213OoooOOO.DxDJysLV5r(r11, r1, r4)
            int r12 = r23.OooOOo()
            int r12 = r12 + r3
            oOOO0O0O.o00O0OoO.OoooO0O r13 = new oOOO0O0O.o00O0OoO.OoooO0O
            byte[] r14 = r23.DxDJysLV5r()
            r13.<init>(r14)
            int r1 = r23.BsUTWEAMAI()
            r14 = 8
            int r1 = r1 * r14
            r13.DxDJysLV5r(r1)
            r1 = r4
        L_0x00a5:
            r15 = 24
            r4 = 2
            r7 = 16
            if (r1 >= r12) goto L_0x015d
            int r14 = r13.eyd3OXAZgV(r15)
            r8 = 5653314(0x564342, float:7.92198E-39)
            if (r14 != r8) goto L_0x0145
            int r7 = r13.eyd3OXAZgV(r7)
            int r8 = r13.eyd3OXAZgV(r15)
            boolean r14 = r13.Wja3o2vx62()
            if (r14 != 0) goto L_0x00dc
            boolean r14 = r13.Wja3o2vx62()
            r15 = 0
        L_0x00c8:
            if (r15 >= r8) goto L_0x00ee
            if (r14 == 0) goto L_0x00d6
            boolean r17 = r13.Wja3o2vx62()
            if (r17 == 0) goto L_0x00d9
            r13.DxDJysLV5r(r11)
            goto L_0x00d9
        L_0x00d6:
            r13.DxDJysLV5r(r11)
        L_0x00d9:
            int r15 = r15 + 1
            goto L_0x00c8
        L_0x00dc:
            r13.DxDJysLV5r(r11)
            r14 = 0
        L_0x00e0:
            if (r14 >= r8) goto L_0x00ee
            int r15 = r8 - r14
            int r15 = oOOO0O0O.o00O0OoO.C2213OoooOOO.HISPj7KHQ7(r15)
            int r15 = r13.eyd3OXAZgV(r15)
            int r14 = r14 + r15
            goto L_0x00e0
        L_0x00ee:
            int r14 = r13.eyd3OXAZgV(r5)
            if (r14 > r4) goto L_0x0131
            if (r14 == r3) goto L_0x00f8
            if (r14 != r4) goto L_0x012a
        L_0x00f8:
            r4 = 32
            r13.DxDJysLV5r(r4)
            r13.DxDJysLV5r(r4)
            int r4 = r13.eyd3OXAZgV(r5)
            int r4 = r4 + r3
            r13.DxDJysLV5r(r3)
            if (r14 != r3) goto L_0x0121
            if (r7 == 0) goto L_0x011e
            long r14 = (long) r8
            long r7 = (long) r7
            double r14 = (double) r14
            r17 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = (double) r7
            double r7 = r17 / r7
            double r7 = java.lang.Math.pow(r14, r7)
            double r7 = java.lang.Math.floor(r7)
            long r7 = (long) r7
            goto L_0x0124
        L_0x011e:
            r7 = 0
            goto L_0x0124
        L_0x0121:
            long r14 = (long) r8
            long r7 = (long) r7
            long r7 = r7 * r14
        L_0x0124:
            long r14 = (long) r4
            long r7 = r7 * r14
            int r4 = (int) r7
            r13.DxDJysLV5r(r4)
        L_0x012a:
            int r1 = r1 + 1
            r4 = 0
            r14 = 8
            goto L_0x00a5
        L_0x0131:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "lookup type greater than 2 not decodable: "
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0145:
            r2 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "expected code book to start with [0x56, 0x43, 0x42] at "
            r1.<init>(r3)
            int r3 = r13.HISPj7KHQ7()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x015d:
            r1 = 6
            int r8 = r13.eyd3OXAZgV(r1)
            int r8 = r8 + r3
            r12 = 0
        L_0x0164:
            if (r12 >= r8) goto L_0x0177
            int r14 = r13.eyd3OXAZgV(r7)
            if (r14 != 0) goto L_0x016f
            int r12 = r12 + 1
            goto L_0x0164
        L_0x016f:
            java.lang.String r1 = "placeholder of time domain transforms not zeroed out"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0177:
            int r8 = r13.eyd3OXAZgV(r1)
            int r8 = r8 + r3
            r12 = 0
        L_0x017d:
            r14 = 3
            if (r12 >= r8) goto L_0x0234
            int r15 = r13.eyd3OXAZgV(r7)
            if (r15 == 0) goto L_0x0203
            if (r15 != r3) goto L_0x01ef
            int r15 = r13.eyd3OXAZgV(r11)
            int[] r11 = new int[r15]
            r1 = 0
            r7 = -1
        L_0x0190:
            if (r1 >= r15) goto L_0x019f
            int r4 = r13.eyd3OXAZgV(r5)
            r11[r1] = r4
            if (r4 <= r7) goto L_0x019b
            r7 = r4
        L_0x019b:
            int r1 = r1 + 1
            r4 = 2
            goto L_0x0190
        L_0x019f:
            int r7 = r7 + 1
            int[] r1 = new int[r7]
            r4 = 0
        L_0x01a4:
            if (r4 >= r7) goto L_0x01d0
            int r19 = r13.eyd3OXAZgV(r14)
            int r19 = r19 + 1
            r1[r4] = r19
            r14 = 2
            int r20 = r13.eyd3OXAZgV(r14)
            r14 = 8
            if (r20 <= 0) goto L_0x01ba
            r13.DxDJysLV5r(r14)
        L_0x01ba:
            r21 = r7
            r5 = 0
        L_0x01bd:
            int r7 = r3 << r20
            if (r5 >= r7) goto L_0x01c9
            r13.DxDJysLV5r(r14)
            int r5 = r5 + 1
            r14 = 8
            goto L_0x01bd
        L_0x01c9:
            int r4 = r4 + 1
            r7 = r21
            r5 = 4
            r14 = 3
            goto L_0x01a4
        L_0x01d0:
            r4 = 2
            r13.DxDJysLV5r(r4)
            r4 = 4
            int r5 = r13.eyd3OXAZgV(r4)
            r4 = 0
            r7 = 0
            r14 = 0
        L_0x01dc:
            if (r4 >= r15) goto L_0x0228
            r19 = r11[r4]
            r19 = r1[r19]
            int r7 = r7 + r19
        L_0x01e4:
            if (r14 >= r7) goto L_0x01ec
            r13.DxDJysLV5r(r5)
            int r14 = r14 + 1
            goto L_0x01e4
        L_0x01ec:
            int r4 = r4 + 1
            goto L_0x01dc
        L_0x01ef:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "floor type greater than 1 not decodable: "
            r1.<init>(r2)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0203:
            r1 = 8
            r13.DxDJysLV5r(r1)
            r4 = 16
            r13.DxDJysLV5r(r4)
            r13.DxDJysLV5r(r4)
            r4 = 6
            r13.DxDJysLV5r(r4)
            r13.DxDJysLV5r(r1)
            r4 = 4
            int r5 = r13.eyd3OXAZgV(r4)
            int r5 = r5 + r3
            r4 = 0
        L_0x021e:
            if (r4 >= r5) goto L_0x0228
            r13.DxDJysLV5r(r1)
            int r4 = r4 + 1
            r1 = 8
            goto L_0x021e
        L_0x0228:
            int r12 = r12 + 1
            r1 = 6
            r4 = 2
            r5 = 4
            r7 = 16
            r11 = 5
            r15 = 24
            goto L_0x017d
        L_0x0234:
            int r4 = r13.eyd3OXAZgV(r1)
            int r4 = r4 + r3
            r5 = 0
        L_0x023a:
            if (r5 >= r4) goto L_0x02a6
            r7 = 16
            int r8 = r13.eyd3OXAZgV(r7)
            r7 = 2
            if (r8 > r7) goto L_0x029e
            r7 = 24
            r13.DxDJysLV5r(r7)
            r13.DxDJysLV5r(r7)
            r13.DxDJysLV5r(r7)
            int r8 = r13.eyd3OXAZgV(r1)
            int r8 = r8 + r3
            r1 = 8
            r13.DxDJysLV5r(r1)
            int[] r11 = new int[r8]
            r12 = 0
        L_0x025d:
            if (r12 >= r8) goto L_0x027d
            r14 = 3
            int r15 = r13.eyd3OXAZgV(r14)
            boolean r17 = r13.Wja3o2vx62()
            r7 = 5
            if (r17 == 0) goto L_0x0270
            int r18 = r13.eyd3OXAZgV(r7)
            goto L_0x0272
        L_0x0270:
            r18 = 0
        L_0x0272:
            int r18 = r18 * 8
            int r18 = r18 + r15
            r11[r12] = r18
            int r12 = r12 + 1
            r7 = 24
            goto L_0x025d
        L_0x027d:
            r7 = 5
            r14 = 3
            r12 = 0
        L_0x0280:
            if (r12 >= r8) goto L_0x029a
            r15 = 0
        L_0x0283:
            if (r15 >= r1) goto L_0x0295
            r18 = r11[r12]
            int r19 = r3 << r15
            r18 = r18 & r19
            if (r18 == 0) goto L_0x0290
            r13.DxDJysLV5r(r1)
        L_0x0290:
            int r15 = r15 + 1
            r1 = 8
            goto L_0x0283
        L_0x0295:
            int r12 = r12 + 1
            r1 = 8
            goto L_0x0280
        L_0x029a:
            int r5 = r5 + 1
            r1 = 6
            goto L_0x023a
        L_0x029e:
            java.lang.String r1 = "residueType greater than 2 is not decodable"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x02a6:
            int r4 = r13.eyd3OXAZgV(r1)
            int r4 = r4 + r3
            r1 = 0
        L_0x02ac:
            if (r1 >= r4) goto L_0x032f
            r5 = 16
            int r7 = r13.eyd3OXAZgV(r5)
            if (r7 == 0) goto L_0x02cc
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r8 = "mapping type other than 0 not supported: "
            r5.<init>(r8)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            java.lang.String r7 = "VorbisUtil"
            oOOO0O0O.o00O00O.OooO.eyd3OXAZgV(r7, r5)
            r5 = 2
            r12 = 4
            goto L_0x0324
        L_0x02cc:
            boolean r5 = r13.Wja3o2vx62()
            if (r5 == 0) goto L_0x02d9
            r5 = 4
            int r7 = r13.eyd3OXAZgV(r5)
            int r7 = r7 + r3
            goto L_0x02da
        L_0x02d9:
            r7 = r3
        L_0x02da:
            boolean r5 = r13.Wja3o2vx62()
            int r8 = r6.HISPj7KHQ7
            if (r5 == 0) goto L_0x02ff
            r5 = 8
            int r11 = r13.eyd3OXAZgV(r5)
            int r11 = r11 + r3
            r5 = 0
        L_0x02ea:
            if (r5 >= r11) goto L_0x02ff
            int r12 = r8 + -1
            int r14 = oOOO0O0O.o00O0OoO.C2213OoooOOO.HISPj7KHQ7(r12)
            r13.DxDJysLV5r(r14)
            int r12 = oOOO0O0O.o00O0OoO.C2213OoooOOO.HISPj7KHQ7(r12)
            r13.DxDJysLV5r(r12)
            int r5 = r5 + 1
            goto L_0x02ea
        L_0x02ff:
            r5 = 2
            int r11 = r13.eyd3OXAZgV(r5)
            if (r11 != 0) goto L_0x0327
            if (r7 <= r3) goto L_0x0312
            r11 = 0
        L_0x0309:
            if (r11 >= r8) goto L_0x0312
            r12 = 4
            r13.DxDJysLV5r(r12)
            int r11 = r11 + 1
            goto L_0x0309
        L_0x0312:
            r12 = 4
            r8 = 0
        L_0x0314:
            if (r8 >= r7) goto L_0x0324
            r11 = 8
            r13.DxDJysLV5r(r11)
            r13.DxDJysLV5r(r11)
            r13.DxDJysLV5r(r11)
            int r8 = r8 + 1
            goto L_0x0314
        L_0x0324:
            int r1 = r1 + 1
            goto L_0x02ac
        L_0x0327:
            java.lang.String r1 = "to reserved bits must be zero after mapping coupling steps"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x032f:
            r1 = 6
            int r1 = r13.eyd3OXAZgV(r1)
            int r4 = r1 + 1
            oOOO0O0O.o00O0OoO.OoooOO0[] r11 = new oOOO0O0O.o00O0OoO.C2212OoooOO0[r4]
            r5 = 0
        L_0x0339:
            if (r5 >= r4) goto L_0x0356
            boolean r7 = r13.Wja3o2vx62()
            r8 = 16
            r13.eyd3OXAZgV(r8)
            r13.eyd3OXAZgV(r8)
            r12 = 8
            r13.eyd3OXAZgV(r12)
            oOOO0O0O.o00O0OoO.OoooOO0 r14 = new oOOO0O0O.o00O0OoO.OoooOO0
            r14.<init>(r7)
            r11[r5] = r14
            int r5 = r5 + 1
            goto L_0x0339
        L_0x0356:
            boolean r4 = r13.Wja3o2vx62()
            if (r4 == 0) goto L_0x03b9
            int r1 = oOOO0O0O.o00O0OoO.C2213OoooOOO.HISPj7KHQ7(r1)
            oOOO0O0O.o00OO0OO.OooO0OO r4 = new oOOO0O0O.o00OO0OO.OooO0OO
            r5 = r4
            r7 = r9
            r8 = r10
            r9 = r11
            r10 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            r8 = r4
        L_0x036b:
            r0.vorbisSetup = r8
            if (r8 != 0) goto L_0x0370
            return r3
        L_0x0370:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            oOOO0O0O.o00O0OoO.o000oOoO r4 = r8.HISPj7KHQ7
            byte[] r5 = r4.cWbN6pumKk
            r1.add(r5)
            byte[] r5 = r8.eyd3OXAZgV
            r1.add(r5)
            oOOO0O0O.o00O0OoO.OoooO r5 = r8.Wja3o2vx62
            java.lang.String[] r5 = r5.HISPj7KHQ7
            com.google.common.collect.ImmutableList r5 = com.google.common.collect.ImmutableList.copyOf((E[]) r5)
            androidx.media3.common.Metadata r5 = oOOO0O0O.o00O0OoO.C2213OoooOOO.Wja3o2vx62(r5)
            oOOO0O0O.o00O000.OooOO0O r6 = new oOOO0O0O.o00O000.OooOO0O
            r6.<init>()
            java.lang.String r7 = "audio/vorbis"
            r6.OooooOo(r7)
            int r7 = r4.DxDJysLV5r
            r6.OooOooO(r7)
            int r7 = r4.eyd3OXAZgV
            r6.OoooOoo(r7)
            int r7 = r4.HISPj7KHQ7
            r6.OooOooo(r7)
            int r4 = r4.Wja3o2vx62
            r6.Oooooo0(r4)
            r6.OoooO0O(r1)
            r6.OoooOo0(r5)
            androidx.media3.common.Wja3o2vx62 r1 = new androidx.media3.common.Wja3o2vx62
            r1.<init>(r6)
            r2.HISPj7KHQ7 = r1
            return r3
        L_0x03b9:
            java.lang.String r1 = "framing bit after modes not set as expected"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OO0OO.C2254OooO0Oo.cWbN6pumKk(oOOO0O0O.o00O00O.OooOOOo, long, oOOO0O0O.o00OO0OO.OooO00o):boolean");
    }
}
