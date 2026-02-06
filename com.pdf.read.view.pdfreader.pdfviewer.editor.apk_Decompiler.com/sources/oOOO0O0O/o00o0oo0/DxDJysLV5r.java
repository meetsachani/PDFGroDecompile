package oOOO0O0O.o00O0OO0;

import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.C1986Oooo0oO;
import oOOO0O0O.o00O00o0.o00Ooo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class DxDJysLV5r implements C2089OooOo0o, C2088OooOo0O {
    private C2088OooOo0O callback;
    private ClippingMediaSource$IllegalClippingException clippingError;
    public long o0000OO;
    public final C2089OooOo0o o0000OO0;
    public long o0000OOO;
    private long pendingInitialDiscontinuityPositionUs;
    private eyd3OXAZgV[] sampleStreams = new eyd3OXAZgV[0];

    public DxDJysLV5r(C2089OooOo0o oooOo0o, boolean z, long j, long j2) {
        this.o0000OO0 = oooOo0o;
        this.pendingInitialDiscontinuityPositionUs = z ? j : C.TIME_UNSET;
        this.o0000OO = j;
        this.o0000OOO = j2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:73:0x011f, code lost:
        if (r1 > r3) goto L_0x0122;
     */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x012b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long BsUTWEAMAI(oOOO0O0O.o00O0OOo.C2135OooOO0o[] r16, boolean[] r17, oOOO0O0O.o00O0OO0.C2117Ooooo0o[] r18, boolean[] r19, long r20) {
        /*
            r15 = this;
            r0 = r15
            r8 = r16
            r9 = r18
            r10 = 1
            int r1 = r9.length
            oOOO0O0O.o00O0OO0.eyd3OXAZgV[] r1 = new oOOO0O0O.o00O0OO0.eyd3OXAZgV[r1]
            r0.sampleStreams = r1
            int r1 = r9.length
            oOOO0O0O.o00O0OO0.Ooooo0o[] r11 = new oOOO0O0O.o00O0OO0.C2117Ooooo0o[r1]
            r12 = 0
            r1 = r12
        L_0x0010:
            int r2 = r9.length
            r13 = 0
            if (r1 >= r2) goto L_0x0024
            oOOO0O0O.o00O0OO0.eyd3OXAZgV[] r2 = r0.sampleStreams
            r3 = r9[r1]
            oOOO0O0O.o00O0OO0.eyd3OXAZgV r3 = (oOOO0O0O.o00O0OO0.eyd3OXAZgV) r3
            r2[r1] = r3
            if (r3 == 0) goto L_0x0020
            oOOO0O0O.o00O0OO0.Ooooo0o r13 = r3.o0000OO0
        L_0x0020:
            r11[r1] = r13
            int r1 = r1 + r10
            goto L_0x0010
        L_0x0024:
            oOOO0O0O.o00O0OO0.OooOo0o r1 = r0.o0000OO0
            r2 = r16
            r3 = r17
            r4 = r11
            r5 = r19
            r6 = r20
            long r1 = r1.BsUTWEAMAI(r2, r3, r4, r5, r6)
            boolean r3 = r15.cWbN6pumKk()
            if (r3 == 0) goto L_0x0104
            long r3 = r0.o0000OO
            int r5 = (r20 > r3 ? 1 : (r20 == r3 ? 0 : -1))
            if (r5 != 0) goto L_0x0104
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0104
            int r3 = r8.length
            r4 = r12
        L_0x0047:
            if (r4 >= r3) goto L_0x0104
            r5 = r8[r4]
            if (r5 == 0) goto L_0x0101
            androidx.media3.common.Wja3o2vx62 r5 = r5.getSelectedFormat()
            java.lang.String r6 = r5.OooO0o0
            int r7 = oOOO0O0O.o00O000.C1886Oooo00O.HISPj7KHQ7
            if (r6 != 0) goto L_0x0059
            goto L_0x00ff
        L_0x0059:
            r7 = -1
            int r14 = r6.hashCode()
            switch(r14) {
                case -2123537834: goto L_0x00da;
                case -432837260: goto L_0x00cf;
                case -432837259: goto L_0x00c4;
                case -53558318: goto L_0x00b9;
                case 187078296: goto L_0x00ae;
                case 187094639: goto L_0x00a3;
                case 1504578661: goto L_0x0098;
                case 1504619009: goto L_0x008d;
                case 1504831518: goto L_0x007f;
                case 1903231877: goto L_0x0071;
                case 1903589369: goto L_0x0063;
                default: goto L_0x0061;
            }
        L_0x0061:
            goto L_0x00e4
        L_0x0063:
            java.lang.String r14 = "audio/g711-mlaw"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x006d
            goto L_0x00e4
        L_0x006d:
            r7 = 10
            goto L_0x00e4
        L_0x0071:
            java.lang.String r14 = "audio/g711-alaw"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x007b
            goto L_0x00e4
        L_0x007b:
            r7 = 9
            goto L_0x00e4
        L_0x007f:
            java.lang.String r14 = "audio/mpeg"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x0089
            goto L_0x00e4
        L_0x0089:
            r7 = 8
            goto L_0x00e4
        L_0x008d:
            java.lang.String r14 = "audio/flac"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x0096
            goto L_0x00e4
        L_0x0096:
            r7 = 7
            goto L_0x00e4
        L_0x0098:
            java.lang.String r14 = "audio/eac3"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x00a1
            goto L_0x00e4
        L_0x00a1:
            r7 = 6
            goto L_0x00e4
        L_0x00a3:
            java.lang.String r14 = "audio/raw"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x00ac
            goto L_0x00e4
        L_0x00ac:
            r7 = 5
            goto L_0x00e4
        L_0x00ae:
            java.lang.String r14 = "audio/ac3"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x00b7
            goto L_0x00e4
        L_0x00b7:
            r7 = 4
            goto L_0x00e4
        L_0x00b9:
            java.lang.String r14 = "audio/mp4a-latm"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x00c2
            goto L_0x00e4
        L_0x00c2:
            r7 = 3
            goto L_0x00e4
        L_0x00c4:
            java.lang.String r14 = "audio/mpeg-L2"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x00cd
            goto L_0x00e4
        L_0x00cd:
            r7 = 2
            goto L_0x00e4
        L_0x00cf:
            java.lang.String r14 = "audio/mpeg-L1"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x00d8
            goto L_0x00e4
        L_0x00d8:
            r7 = r10
            goto L_0x00e4
        L_0x00da:
            java.lang.String r14 = "audio/eac3-joc"
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x00e3
            goto L_0x00e4
        L_0x00e3:
            r7 = r12
        L_0x00e4:
            switch(r7) {
                case 0: goto L_0x0101;
                case 1: goto L_0x0101;
                case 2: goto L_0x0101;
                case 3: goto L_0x00e8;
                case 4: goto L_0x0101;
                case 5: goto L_0x0101;
                case 6: goto L_0x0101;
                case 7: goto L_0x0101;
                case 8: goto L_0x0101;
                case 9: goto L_0x0101;
                case 10: goto L_0x0101;
                default: goto L_0x00e7;
            }
        L_0x00e7:
            goto L_0x00ff
        L_0x00e8:
            java.lang.String r5 = r5.OooO00o
            if (r5 != 0) goto L_0x00ed
            goto L_0x00ff
        L_0x00ed:
            oOOO0O0O.o00O000.Oooo000 r5 = oOOO0O0O.o00O000.C1886Oooo00O.eyd3OXAZgV(r5)
            if (r5 != 0) goto L_0x00f4
            goto L_0x00ff
        L_0x00f4:
            int r5 = r5.HISPj7KHQ7()
            if (r5 == 0) goto L_0x00ff
            r6 = 16
            if (r5 == r6) goto L_0x00ff
            goto L_0x0101
        L_0x00ff:
            r3 = r1
            goto L_0x0109
        L_0x0101:
            int r4 = r4 + r10
            goto L_0x0047
        L_0x0104:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0109:
            r0.pendingInitialDiscontinuityPositionUs = r3
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r3 == 0) goto L_0x0124
            long r3 = r0.o0000OO
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x0122
            long r3 = r0.o0000OOO
            r5 = -9223372036854775808
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x0124
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x0122
            goto L_0x0124
        L_0x0122:
            r3 = r12
            goto L_0x0125
        L_0x0124:
            r3 = r10
        L_0x0125:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r3)
        L_0x0128:
            int r3 = r9.length
            if (r12 >= r3) goto L_0x014d
            r3 = r11[r12]
            if (r3 != 0) goto L_0x0134
            oOOO0O0O.o00O0OO0.eyd3OXAZgV[] r3 = r0.sampleStreams
            r3[r12] = r13
            goto L_0x0145
        L_0x0134:
            oOOO0O0O.o00O0OO0.eyd3OXAZgV[] r4 = r0.sampleStreams
            r5 = r4[r12]
            if (r5 == 0) goto L_0x013e
            oOOO0O0O.o00O0OO0.Ooooo0o r5 = r5.o0000OO0
            if (r5 == r3) goto L_0x0145
        L_0x013e:
            oOOO0O0O.o00O0OO0.eyd3OXAZgV r5 = new oOOO0O0O.o00O0OO0.eyd3OXAZgV
            r5.<init>(r15, r3)
            r4[r12] = r5
        L_0x0145:
            oOOO0O0O.o00O0OO0.eyd3OXAZgV[] r3 = r0.sampleStreams
            r3 = r3[r12]
            r9[r12] = r3
            int r12 = r12 + r10
            goto L_0x0128
        L_0x014d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.DxDJysLV5r.BsUTWEAMAI(oOOO0O0O.o00O0OOo.OooOO0o[], boolean[], oOOO0O0O.o00O0OO0.Ooooo0o[], boolean[], long):long");
    }

    public final void DxDJysLV5r(C2118OooooO0 oooooO0) {
        C2089OooOo0o oooOo0o = (C2089OooOo0o) oooooO0;
        C2088OooOo0O oooOo0O = this.callback;
        oooOo0O.getClass();
        oooOo0O.DxDJysLV5r(this);
    }

    public final boolean HISPj7KHQ7(C1986Oooo0oO oooo0oO) {
        return this.o0000OO0.HISPj7KHQ7(oooo0oO);
    }

    public final long R7N8DF4OVS(long j, o00Ooo o00ooo) {
        long j2 = this.o0000OO;
        if (j == j2) {
            return j2;
        }
        long OyIbF7L6XB = C1919OooOo0o.OyIbF7L6XB(o00ooo.HISPj7KHQ7, 0, j - j2);
        long j3 = this.o0000OOO;
        long OyIbF7L6XB2 = C1919OooOo0o.OyIbF7L6XB(o00ooo.Wja3o2vx62, 0, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (!(OyIbF7L6XB == o00ooo.HISPj7KHQ7 && OyIbF7L6XB2 == o00ooo.Wja3o2vx62)) {
            o00ooo = new o00Ooo(OyIbF7L6XB, OyIbF7L6XB2);
        }
        return this.o0000OO0.R7N8DF4OVS(j, o00ooo);
    }

    public final void SJowARcXwM(ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException) {
        this.clippingError = clippingMediaSource$IllegalClippingException;
    }

    public final void Wja3o2vx62(C2088OooOo0O oooOo0O, long j) {
        this.callback = oooOo0O;
        this.o0000OO0.Wja3o2vx62(this, j);
    }

    public final boolean cWbN6pumKk() {
        return this.pendingInitialDiscontinuityPositionUs != C.TIME_UNSET;
    }

    public final void discardBuffer(long j, boolean z) {
        this.o0000OO0.discardBuffer(j, z);
    }

    public final void eyd3OXAZgV(C2089OooOo0o oooOo0o) {
        if (this.clippingError == null) {
            C2088OooOo0O oooOo0O = this.callback;
            oooOo0O.getClass();
            oooOo0O.eyd3OXAZgV(this);
        }
    }

    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.o0000OO0.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.o0000OOO;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.o0000OO0.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.o0000OOO;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    public final C2126o00ooo getTrackGroups() {
        return this.o0000OO0.getTrackGroups();
    }

    public final boolean isLoading() {
        return this.o0000OO0.isLoading();
    }

    public final void maybeThrowPrepareError() {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.clippingError;
        if (clippingMediaSource$IllegalClippingException == null) {
            this.o0000OO0.maybeThrowPrepareError();
            return;
        }
        throw clippingMediaSource$IllegalClippingException;
    }

    public final long readDiscontinuity() {
        if (cWbN6pumKk()) {
            long j = this.pendingInitialDiscontinuityPositionUs;
            this.pendingInitialDiscontinuityPositionUs = C.TIME_UNSET;
            long readDiscontinuity = readDiscontinuity();
            return readDiscontinuity != C.TIME_UNSET ? readDiscontinuity : j;
        }
        long readDiscontinuity2 = this.o0000OO0.readDiscontinuity();
        if (readDiscontinuity2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        boolean z = false;
        C8253OooO0Oo.OooOOO0(readDiscontinuity2 >= this.o0000OO);
        long j2 = this.o0000OOO;
        if (j2 == Long.MIN_VALUE || readDiscontinuity2 <= j2) {
            z = true;
        }
        C8253OooO0Oo.OooOOO0(z);
        return readDiscontinuity2;
    }

    public final void reevaluateBuffer(long j) {
        this.o0000OO0.reevaluateBuffer(j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0032, code lost:
        if (r0 > r6) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long seekToUs(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.pendingInitialDiscontinuityPositionUs = r0
            oOOO0O0O.o00O0OO0.eyd3OXAZgV[] r0 = r5.sampleStreams
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L_0x000c:
            if (r3 >= r1) goto L_0x0018
            r4 = r0[r3]
            if (r4 == 0) goto L_0x0015
            r4.HISPj7KHQ7()
        L_0x0015:
            int r3 = r3 + 1
            goto L_0x000c
        L_0x0018:
            oOOO0O0O.o00O0OO0.OooOo0o r0 = r5.o0000OO0
            long r0 = r0.seekToUs(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L_0x0034
            long r6 = r5.o0000OO
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x0035
            long r6 = r5.o0000OOO
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x0034
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L_0x0035
        L_0x0034:
            r2 = 1
        L_0x0035:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.DxDJysLV5r.seekToUs(long):long");
    }
}
