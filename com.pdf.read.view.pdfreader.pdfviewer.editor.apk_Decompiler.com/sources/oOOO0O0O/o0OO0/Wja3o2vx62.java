package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import oOOO0O0O.o0OOo0oO.C4311OooO;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOoOO.C4376DxDJysLV5r;

public final class Wja3o2vx62 implements C4527Oooo00o {
    @Nullable
    private C4316OooO0o extractor;
    @Nullable
    private C4318OooO0oO extractorInput;
    private final C4311OooO extractorsFactory;

    public Wja3o2vx62(C4311OooO oooO) {
        this.extractorsFactory = oooO;
    }

    public final void BsUTWEAMAI() {
        C4316OooO0o oooO0o = this.extractor;
        if (oooO0o != null) {
            oooO0o.release();
            this.extractor = null;
        }
        this.extractorInput = null;
    }

    public final int DxDJysLV5r(C4329OooOOoo oooOOoo) {
        C4316OooO0o oooO0o = this.extractor;
        oooO0o.getClass();
        C4318OooO0oO oooO0oO = this.extractorInput;
        oooO0oO.getClass();
        return oooO0o.eyd3OXAZgV(oooO0oO, oooOOoo);
    }

    public final void HISPj7KHQ7() {
        C4316OooO0o oooO0o = this.extractor;
        if (oooO0o instanceof C4376DxDJysLV5r) {
            ((C4376DxDJysLV5r) oooO0o).HISPj7KHQ7();
        }
    }

    public final void R7N8DF4OVS(long j, long j2) {
        C4316OooO0o oooO0o = this.extractor;
        oooO0o.getClass();
        oooO0o.seek(j, j2);
    }

    public final long Wja3o2vx62() {
        C4318OooO0oO oooO0oO = this.extractorInput;
        if (oooO0oO != null) {
            return oooO0oO.getPosition();
        }
        return -1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0043, code lost:
        if (r2.getPosition() != r14) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0046, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x006f, code lost:
        if (r2.getPosition() != r14) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo r11, android.net.Uri r12, java.util.Map r13, long r14, long r16, oOOO0O0O.o0OOo0oO.C4319OooO0oo r18) {
        /*
            r10 = this;
            r1 = r10
            r0 = r12
            r8 = 1
            oOOO0O0O.o0OOo0oO.OooO00o r9 = new oOOO0O0O.o0OOo0oO.OooO00o
            r2 = r9
            r3 = r11
            r4 = r14
            r6 = r16
            r2.<init>(r3, r4, r6)
            r1.extractorInput = r9
            oOOO0O0O.o0OOo0oO.OooO0o r2 = r1.extractor
            if (r2 == 0) goto L_0x0014
            return
        L_0x0014:
            oOOO0O0O.o0OOo0oO.OooO r2 = r1.extractorsFactory
            r3 = r13
            oOOO0O0O.o0OOo0oO.OooO0o[] r2 = r2.Wja3o2vx62(r12, r13)
            int r3 = r2.length
            r4 = 0
            if (r3 != r8) goto L_0x0025
            r0 = r2[r4]
            r1.extractor = r0
            goto L_0x00ba
        L_0x0025:
            int r3 = r2.length
            r5 = r4
        L_0x0027:
            if (r5 >= r3) goto L_0x0074
            r6 = r2[r5]
            boolean r7 = r6.DxDJysLV5r(r9)     // Catch:{ EOFException -> 0x0065, all -> 0x0037 }
            if (r7 == 0) goto L_0x0039
            r1.extractor = r6     // Catch:{ EOFException -> 0x0065, all -> 0x0037 }
            r9.resetPeekPosition()
            goto L_0x0074
        L_0x0037:
            r0 = move-exception
            goto L_0x0050
        L_0x0039:
            oOOO0O0O.o0OOo0oO.OooO0o r6 = r1.extractor
            if (r6 != 0) goto L_0x0048
            long r6 = r9.getPosition()
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 != 0) goto L_0x0046
            goto L_0x0048
        L_0x0046:
            r6 = r4
            goto L_0x0049
        L_0x0048:
            r6 = r8
        L_0x0049:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r6)
            r9.resetPeekPosition()
            goto L_0x0072
        L_0x0050:
            oOOO0O0O.o0OOo0oO.OooO0o r2 = r1.extractor
            if (r2 != 0) goto L_0x005e
            long r2 = r9.getPosition()
            int r2 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r2 != 0) goto L_0x005d
            goto L_0x005e
        L_0x005d:
            r8 = r4
        L_0x005e:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r8)
            r9.resetPeekPosition()
            throw r0
        L_0x0065:
            oOOO0O0O.o0OOo0oO.OooO0o r6 = r1.extractor
            if (r6 != 0) goto L_0x0048
            long r6 = r9.getPosition()
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 != 0) goto L_0x0046
            goto L_0x0048
        L_0x0072:
            int r5 = r5 + r8
            goto L_0x0027
        L_0x0074:
            oOOO0O0O.o0OOo0oO.OooO0o r3 = r1.extractor
            if (r3 != 0) goto L_0x00ba
            com.google.android.exoplayer2.source.UnrecognizedInputFormatException r3 = new com.google.android.exoplayer2.source.UnrecognizedInputFormatException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "None of the available extractors ("
            r5.<init>(r6)
            int r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
        L_0x0088:
            int r7 = r2.length
            if (r4 >= r7) goto L_0x00a3
            r7 = r2[r4]
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getSimpleName()
            r6.append(r7)
            int r7 = r2.length
            int r7 = r7 - r8
            if (r4 >= r7) goto L_0x00a1
            java.lang.String r7 = ", "
            r6.append(r7)
        L_0x00a1:
            int r4 = r4 + r8
            goto L_0x0088
        L_0x00a3:
            java.lang.String r2 = r6.toString()
            r5.append(r2)
            java.lang.String r2 = ") could read the stream."
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r12.getClass()
            r3.<init>(r2, r12)
            throw r3
        L_0x00ba:
            oOOO0O0O.o0OOo0oO.OooO0o r0 = r1.extractor
            r2 = r18
            r0.Wja3o2vx62(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.Wja3o2vx62.eyd3OXAZgV(oOOO0O0O.o0Oo0Oo0.OooO0Oo, android.net.Uri, java.util.Map, long, long, oOOO0O0O.o0OOo0oO.OooO0oo):void");
    }
}
