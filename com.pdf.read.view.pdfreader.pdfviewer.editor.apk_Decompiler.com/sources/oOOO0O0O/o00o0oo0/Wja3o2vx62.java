package oOOO0O0O.o00O0OO0;

import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2188OooOOoo;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00OO0O0.DxDJysLV5r;

public final class Wja3o2vx62 implements C2101Oooo0OO {
    private C2185OooOOOo extractor;
    private C2187OooOOo0 extractorInput;
    private final C2188OooOOoo extractorsFactory;

    public Wja3o2vx62(C2188OooOOoo oooOOoo) {
        this.extractorsFactory = oooOOoo;
    }

    public final void BsUTWEAMAI() {
        C2185OooOOOo oooOOOo = this.extractor;
        if (oooOOOo != null) {
            oooOOOo.release();
            this.extractor = null;
        }
        this.extractorInput = null;
    }

    public final int DxDJysLV5r(C2201Oooo00o oooo00o) {
        C2185OooOOOo oooOOOo = this.extractor;
        oooOOOo.getClass();
        C2187OooOOo0 oooOOo0 = this.extractorInput;
        oooOOo0.getClass();
        return oooOOOo.Wja3o2vx62(oooOOo0, oooo00o);
    }

    public final void HISPj7KHQ7() {
        C2185OooOOOo oooOOOo = this.extractor;
        if (oooOOOo != null) {
            C2185OooOOOo DxDJysLV5r = oooOOOo.DxDJysLV5r();
            if (DxDJysLV5r instanceof DxDJysLV5r) {
                ((DxDJysLV5r) DxDJysLV5r).HISPj7KHQ7();
            }
        }
    }

    public final void R7N8DF4OVS(long j, long j2) {
        C2185OooOOOo oooOOOo = this.extractor;
        oooOOOo.getClass();
        oooOOOo.seek(j, j2);
    }

    public final long Wja3o2vx62() {
        C2187OooOOo0 oooOOo0 = this.extractorInput;
        if (oooOOo0 != null) {
            return oooOOo0.getPosition();
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004a, code lost:
        if (r0.getPosition() != r11) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004d, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0076, code lost:
        if (r0.getPosition() != r11) goto L_0x004d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(oOOO0O0O.o00O00OO.R7N8DF4OVS r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, oOOO0O0O.o00O0OoO.C2186OooOOo r15) {
        /*
            r7 = this;
            oOOO0O0O.o00O0OoO.OooO0oo r6 = new oOOO0O0O.o00O0OoO.OooO0oo
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.extractorInput = r6
            oOOO0O0O.o00O0OoO.OooOOOo r8 = r7.extractor
            if (r8 == 0) goto L_0x0010
            return
        L_0x0010:
            oOOO0O0O.o00O0OoO.OooOOoo r8 = r7.extractorsFactory
            oOOO0O0O.o00O0OoO.OooOOOo[] r8 = r8.Wja3o2vx62(r9, r10)
            int r10 = r8.length
            oOOO0O0O.o0Ooo.o00O0O r10 = com.google.common.collect.ImmutableList.builderWithExpectedSize(r10)
            int r13 = r8.length
            r14 = 1
            r0 = 0
            if (r13 != r14) goto L_0x0025
            r8 = r8[r0]
            r7.extractor = r8
            goto L_0x0080
        L_0x0025:
            int r13 = r8.length
            r1 = r0
        L_0x0027:
            if (r1 >= r13) goto L_0x007c
            r2 = r8[r1]
            boolean r3 = r2.R7N8DF4OVS(r6)     // Catch:{ EOFException -> 0x006c, all -> 0x0037 }
            if (r3 == 0) goto L_0x0039
            r7.extractor = r2     // Catch:{ EOFException -> 0x006c, all -> 0x0037 }
            r6.resetPeekPosition()
            goto L_0x007c
        L_0x0037:
            r8 = move-exception
            goto L_0x0057
        L_0x0039:
            com.google.common.collect.ImmutableList r2 = r2.BsUTWEAMAI()     // Catch:{ EOFException -> 0x006c, all -> 0x0037 }
            r10.OooooOo(r2)     // Catch:{ EOFException -> 0x006c, all -> 0x0037 }
            oOOO0O0O.o00O0OoO.OooOOOo r2 = r7.extractor
            if (r2 != 0) goto L_0x004f
            long r2 = r6.getPosition()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r2 = r0
            goto L_0x0050
        L_0x004f:
            r2 = r14
        L_0x0050:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r2)
            r6.resetPeekPosition()
            goto L_0x0079
        L_0x0057:
            oOOO0O0O.o00O0OoO.OooOOOo r9 = r7.extractor
            if (r9 != 0) goto L_0x0065
            long r9 = r6.getPosition()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L_0x0064
            goto L_0x0065
        L_0x0064:
            r14 = r0
        L_0x0065:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r14)
            r6.resetPeekPosition()
            throw r8
        L_0x006c:
            oOOO0O0O.o00O0OoO.OooOOOo r2 = r7.extractor
            if (r2 != 0) goto L_0x004f
            long r2 = r6.getPosition()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L_0x004d
            goto L_0x004f
        L_0x0079:
            int r1 = r1 + 1
            goto L_0x0027
        L_0x007c:
            oOOO0O0O.o00O0OoO.OooOOOo r11 = r7.extractor
            if (r11 == 0) goto L_0x0086
        L_0x0080:
            oOOO0O0O.o00O0OoO.OooOOOo r8 = r7.extractor
            r8.eyd3OXAZgV(r15)
            return
        L_0x0086:
            androidx.media3.exoplayer.source.UnrecognizedInputFormatException r11 = new androidx.media3.exoplayer.source.UnrecognizedInputFormatException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "None of the available extractors ("
            r12.<init>(r13)
            oOOO0O0O.o0Ooo0oO.OooOO0 r13 = new oOOO0O0O.o0Ooo0oO.OooOO0
            java.lang.String r14 = ", "
            r13.<init>((java.lang.String) r14)
            com.google.common.collect.ImmutableList r8 = com.google.common.collect.ImmutableList.copyOf((E[]) r8)
            oOOO0O0O.o00O00o0.OooOO0o r14 = new oOOO0O0O.o00O00o0.OooOO0o
            r15 = 1
            r14.<init>(r15)
            java.util.AbstractList r8 = com.google.common.collect.C4924OoooOoO.OooOo0(r8, r14)
            java.lang.String r8 = r13.Wja3o2vx62(r8)
            r12.append(r8)
            java.lang.String r8 = ") could read the stream."
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            r9.getClass()
            com.google.common.collect.ImmutableList r10 = r10.OoooooO()
            r11.<init>(r8, r9, r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.Wja3o2vx62.eyd3OXAZgV(oOOO0O0O.o00O00OO.R7N8DF4OVS, android.net.Uri, java.util.Map, long, long, oOOO0O0O.o00O0OoO.OooOOo):void");
    }
}
