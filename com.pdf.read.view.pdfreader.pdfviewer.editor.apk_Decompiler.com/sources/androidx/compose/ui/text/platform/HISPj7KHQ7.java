package androidx.compose.ui.text.platform;

import android.graphics.Canvas;
import android.graphics.Path;
import androidx.compose.ui.text.android.Wja3o2vx62;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1114Oooo0o0;
import oOOO0O0O.o00000Oo.C1123eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o0000o.C1290HISPj7KHQ7;
import oOOO0O0O.o0000o0O.cWbN6pumKk;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class HISPj7KHQ7 implements cWbN6pumKk {
    private final long constraints;
    private final boolean ellipsis;
    /* access modifiers changed from: private */
    public final Wja3o2vx62 layout;
    private final int maxLines;
    private final Wja3o2vx62 paragraphIntrinsics;
    private final List<DxDJysLV5r> placeholderRects;
    private final C8218SJowARcXwM wordBoundary$delegate;

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01fc, code lost:
        r13 = r13 + r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0237, code lost:
        r13 = r6 - ((float) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0249, code lost:
        r7 = new oOOO0O0O.o00000OO.DxDJysLV5r(r8, r13, r12, ((float) r7.Wja3o2vx62()) + r13);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HISPj7KHQ7(androidx.compose.ui.text.platform.Wja3o2vx62 r17, int r18, boolean r19, long r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r19
            r16.<init>()
            r3 = r17
            r0.paragraphIntrinsics = r3
            r0.maxLines = r1
            r0.ellipsis = r2
            r4 = r20
            r0.constraints = r4
            int r6 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO00o(r20)
            if (r6 != 0) goto L_0x027b
            int r6 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO0O0(r20)
            if (r6 != 0) goto L_0x027b
            r6 = 1
            if (r1 < r6) goto L_0x026f
            oOOO0O0O.o0000o0O.OooOOO r3 = r17.SJowARcXwM()
            oOOO0O0O.o000O0o.cWbN6pumKk r7 = r3.OooO0oO()
            int r8 = oOOO0O0O.o000O0o.cWbN6pumKk.Left
            r9 = 0
            if (r7 != 0) goto L_0x0035
            r8 = r9
            goto L_0x003d
        L_0x0035:
            int r10 = r7.SJowARcXwM()
            boolean r8 = oOOO0O0O.o000O0o.cWbN6pumKk.cWbN6pumKk(r10, r8)
        L_0x003d:
            r10 = 2
            if (r8 == 0) goto L_0x0042
            r7 = 3
            goto L_0x0091
        L_0x0042:
            int r8 = oOOO0O0O.o000O0o.cWbN6pumKk.Right
            if (r7 != 0) goto L_0x004a
            r8 = r9
            goto L_0x0052
        L_0x004a:
            int r11 = r7.SJowARcXwM()
            boolean r8 = oOOO0O0O.o000O0o.cWbN6pumKk.cWbN6pumKk(r11, r8)
        L_0x0052:
            if (r8 == 0) goto L_0x0056
            r7 = 4
            goto L_0x0091
        L_0x0056:
            int r8 = oOOO0O0O.o000O0o.cWbN6pumKk.Center
            if (r7 != 0) goto L_0x005e
            r8 = r9
            goto L_0x0066
        L_0x005e:
            int r11 = r7.SJowARcXwM()
            boolean r8 = oOOO0O0O.o000O0o.cWbN6pumKk.cWbN6pumKk(r11, r8)
        L_0x0066:
            if (r8 == 0) goto L_0x006a
            r7 = r10
            goto L_0x0091
        L_0x006a:
            int r8 = oOOO0O0O.o000O0o.cWbN6pumKk.Start
            if (r7 != 0) goto L_0x0072
            r8 = r9
            goto L_0x007a
        L_0x0072:
            int r11 = r7.SJowARcXwM()
            boolean r8 = oOOO0O0O.o000O0o.cWbN6pumKk.cWbN6pumKk(r11, r8)
        L_0x007a:
            if (r8 == 0) goto L_0x007e
        L_0x007c:
            r7 = r9
            goto L_0x0091
        L_0x007e:
            int r8 = oOOO0O0O.o000O0o.cWbN6pumKk.End
            if (r7 != 0) goto L_0x0086
            r7 = r9
            goto L_0x008e
        L_0x0086:
            int r7 = r7.SJowARcXwM()
            boolean r7 = oOOO0O0O.o000O0o.cWbN6pumKk.cWbN6pumKk(r7, r8)
        L_0x008e:
            if (r7 == 0) goto L_0x007c
            r7 = r6
        L_0x0091:
            oOOO0O0O.o000O0o.cWbN6pumKk r8 = r3.OooO0oO()
            int r11 = oOOO0O0O.o000O0o.cWbN6pumKk.Justify
            if (r8 != 0) goto L_0x009d
            r8 = r9
            goto L_0x00a5
        L_0x009d:
            int r8 = r8.SJowARcXwM()
            boolean r8 = oOOO0O0O.o000O0o.cWbN6pumKk.cWbN6pumKk(r8, r11)
        L_0x00a5:
            r11 = 0
            if (r2 == 0) goto L_0x00ab
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.END
            goto L_0x00ac
        L_0x00ab:
            r12 = r11
        L_0x00ac:
            androidx.compose.ui.text.android.Wja3o2vx62 r13 = r0.Wja3o2vx62(r7, r8, r12, r1)
            if (r2 == 0) goto L_0x00e7
            int r2 = r13.Wja3o2vx62()
            int r14 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r20)
            if (r2 <= r14) goto L_0x00e7
            if (r1 <= r6) goto L_0x00e7
            int r1 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.SJowARcXwM(r20)
            int r2 = r13.SJowARcXwM()
            r4 = r9
        L_0x00c7:
            if (r4 >= r2) goto L_0x00d6
            float r5 = r13.cWbN6pumKk(r4)
            float r14 = (float) r1
            int r5 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r5 <= 0) goto L_0x00d3
            goto L_0x00da
        L_0x00d3:
            int r4 = r4 + 1
            goto L_0x00c7
        L_0x00d6:
            int r4 = r13.SJowARcXwM()
        L_0x00da:
            if (r4 <= 0) goto L_0x00e4
            int r1 = r0.maxLines
            if (r4 == r1) goto L_0x00e4
            androidx.compose.ui.text.android.Wja3o2vx62 r13 = r0.Wja3o2vx62(r7, r8, r12, r4)
        L_0x00e4:
            r0.layout = r13
            goto L_0x00e9
        L_0x00e7:
            r0.layout = r13
        L_0x00e9:
            androidx.compose.ui.text.platform.Wja3o2vx62 r1 = r0.paragraphIntrinsics
            oOOO0O0O.o000.Wja3o2vx62 r1 = r1.OooO00o()
            oOOO0O0O.o00000Oo.OooO0Oo r2 = r3.eyd3OXAZgV()
            float r3 = r16.OooOOo0()
            float r4 = r16.SJowARcXwM()
            long r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(r3, r4)
            r1.HISPj7KHQ7(r2, r3)
            androidx.compose.ui.text.android.Wja3o2vx62 r1 = r0.layout
            java.lang.CharSequence r2 = r1.OooOOO()
            boolean r2 = r2 instanceof android.text.Spanned
            if (r2 != 0) goto L_0x010f
            oOOO0O0O.o000OoO.HISPj7KHQ7[] r1 = new oOOO0O0O.o000OoO.C1455HISPj7KHQ7[r9]
            goto L_0x012f
        L_0x010f:
            java.lang.CharSequence r2 = r1.OooOOO()
            android.text.Spanned r2 = (android.text.Spanned) r2
            java.lang.CharSequence r1 = r1.OooOOO()
            int r1 = r1.length()
            java.lang.Class<oOOO0O0O.o000OoO.HISPj7KHQ7> r3 = oOOO0O0O.o000OoO.C1455HISPj7KHQ7.class
            java.lang.Object[] r1 = r2.getSpans(r9, r1, r3)
            oOOO0O0O.o000OoO.HISPj7KHQ7[] r1 = (oOOO0O0O.o000OoO.C1455HISPj7KHQ7[]) r1
            java.lang.String r2 = "brushSpans"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            int r2 = r1.length
            if (r2 != 0) goto L_0x012f
            oOOO0O0O.o000OoO.HISPj7KHQ7[] r1 = new oOOO0O0O.o000OoO.C1455HISPj7KHQ7[r9]
        L_0x012f:
            int r2 = r1.length
            r3 = r9
        L_0x0131:
            if (r3 >= r2) goto L_0x014c
            r4 = r1[r3]
            float r5 = r16.OooOOo0()
            float r7 = r16.SJowARcXwM()
            long r7 = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(r5, r7)
            oOOO0O0O.o00000OO.R7N8DF4OVS r5 = new oOOO0O0O.o00000OO.R7N8DF4OVS
            r5.<init>(r7)
            r4.HISPj7KHQ7(r5)
            int r3 = r3 + 1
            goto L_0x0131
        L_0x014c:
            androidx.compose.ui.text.platform.Wja3o2vx62 r1 = r0.paragraphIntrinsics
            java.lang.CharSequence r1 = r1.BsUTWEAMAI()
            boolean r2 = r1 instanceof android.text.Spanned
            if (r2 != 0) goto L_0x015a
            kotlin.collections.EmptyList r1 = kotlin.collections.EmptyList.INSTANCE
            goto L_0x025f
        L_0x015a:
            r2 = r1
            android.text.Spanned r2 = (android.text.Spanned) r2
            int r1 = r1.length()
            java.lang.Class<oOOO0O0O.o0000oO0.cWbN6pumKk> r3 = oOOO0O0O.o0000oO0.C1329cWbN6pumKk.class
            java.lang.Object[] r1 = r2.getSpans(r9, r1, r3)
            java.lang.String r3 = "getSpans(0, length, PlaceholderSpan::class.java)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r1.length
            r3.<init>(r4)
            int r4 = r1.length
            r5 = r9
        L_0x0174:
            if (r5 >= r4) goto L_0x025e
            r7 = r1[r5]
            oOOO0O0O.o0000oO0.cWbN6pumKk r7 = (oOOO0O0O.o0000oO0.C1329cWbN6pumKk) r7
            int r8 = r2.getSpanStart(r7)
            int r12 = r2.getSpanEnd(r7)
            androidx.compose.ui.text.android.Wja3o2vx62 r13 = r0.layout
            int r13 = r13.OooO0OO(r8)
            androidx.compose.ui.text.android.Wja3o2vx62 r14 = r0.layout
            int r14 = r14.OyIbF7L6XB(r13)
            if (r14 <= 0) goto L_0x019a
            androidx.compose.ui.text.android.Wja3o2vx62 r14 = r0.layout
            int r14 = r14.OooO00o(r13)
            if (r12 <= r14) goto L_0x019a
            r14 = r6
            goto L_0x019b
        L_0x019a:
            r14 = r9
        L_0x019b:
            androidx.compose.ui.text.android.Wja3o2vx62 r15 = r0.layout
            int r15 = r15.OooO0O0(r13)
            if (r12 <= r15) goto L_0x01a5
            r12 = r6
            goto L_0x01a6
        L_0x01a5:
            r12 = r9
        L_0x01a6:
            if (r14 != 0) goto L_0x0255
            if (r12 == 0) goto L_0x01ac
            goto L_0x0255
        L_0x01ac:
            androidx.compose.ui.text.style.ResolvedTextDirection r12 = r0.eyd3OXAZgV(r8)
            int[] r14 = oOOO0O0O.o000.HISPj7KHQ7.HISPj7KHQ7
            int r12 = r12.ordinal()
            r12 = r14[r12]
            if (r12 == r6) goto L_0x01cd
            if (r12 != r10) goto L_0x01c7
            float r8 = r0.OyIbF7L6XB(r8, r6)
            int r12 = r7.DxDJysLV5r()
            float r12 = (float) r12
            float r8 = r8 - r12
            goto L_0x01d1
        L_0x01c7:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L_0x01cd:
            float r8 = r0.OyIbF7L6XB(r8, r6)
        L_0x01d1:
            int r12 = r7.DxDJysLV5r()
            float r12 = (float) r12
            float r12 = r12 + r8
            androidx.compose.ui.text.android.Wja3o2vx62 r14 = r0.layout
            int r15 = r7.eyd3OXAZgV()
            switch(r15) {
                case 0: goto L_0x0240;
                case 1: goto L_0x023b;
                case 2: goto L_0x022f;
                case 3: goto L_0x021d;
                case 4: goto L_0x0211;
                case 5: goto L_0x01fe;
                case 6: goto L_0x01e8;
                default: goto L_0x01e0;
            }
        L_0x01e0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "unexpected verticalAlignment"
            r1.<init>(r2)
            throw r1
        L_0x01e8:
            android.graphics.Paint$FontMetricsInt r15 = r7.HISPj7KHQ7()
            int r6 = r15.ascent
            int r15 = r15.descent
            int r6 = r6 + r15
            int r15 = r7.Wja3o2vx62()
            int r6 = r6 - r15
            int r6 = r6 / r10
            float r6 = (float) r6
            float r13 = r14.R7N8DF4OVS(r13)
        L_0x01fc:
            float r13 = r13 + r6
            goto L_0x0249
        L_0x01fe:
            android.graphics.Paint$FontMetricsInt r6 = r7.HISPj7KHQ7()
            int r6 = r6.descent
            float r6 = (float) r6
            float r13 = r14.R7N8DF4OVS(r13)
            float r13 = r13 + r6
            int r6 = r7.Wja3o2vx62()
            float r6 = (float) r6
            float r13 = r13 - r6
            goto L_0x0249
        L_0x0211:
            android.graphics.Paint$FontMetricsInt r6 = r7.HISPj7KHQ7()
            int r6 = r6.ascent
            float r6 = (float) r6
            float r13 = r14.R7N8DF4OVS(r13)
            goto L_0x01fc
        L_0x021d:
            float r6 = r14.OooO0oo(r13)
            float r13 = r14.cWbN6pumKk(r13)
            float r13 = r13 + r6
            int r6 = r7.Wja3o2vx62()
            float r6 = (float) r6
            float r13 = r13 - r6
            float r6 = (float) r10
            float r13 = r13 / r6
            goto L_0x0249
        L_0x022f:
            float r6 = r14.cWbN6pumKk(r13)
            int r13 = r7.Wja3o2vx62()
        L_0x0237:
            float r13 = (float) r13
            float r13 = r6 - r13
            goto L_0x0249
        L_0x023b:
            float r13 = r14.OooO0oo(r13)
            goto L_0x0249
        L_0x0240:
            float r6 = r14.R7N8DF4OVS(r13)
            int r13 = r7.Wja3o2vx62()
            goto L_0x0237
        L_0x0249:
            int r6 = r7.Wja3o2vx62()
            float r6 = (float) r6
            float r6 = r6 + r13
            oOOO0O0O.o00000OO.DxDJysLV5r r7 = new oOOO0O0O.o00000OO.DxDJysLV5r
            r7.<init>(r8, r13, r12, r6)
            goto L_0x0256
        L_0x0255:
            r7 = r11
        L_0x0256:
            r3.add(r7)
            int r5 = r5 + 1
            r6 = 1
            goto L_0x0174
        L_0x025e:
            r1 = r3
        L_0x025f:
            r0.placeholderRects = r1
            kotlin.LazyThreadSafetyMode r1 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.ui.text.platform.AndroidParagraph$wordBoundary$2 r2 = new androidx.compose.ui.text.platform.AndroidParagraph$wordBoundary$2
            r2.<init>(r0)
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r1, r2)
            r0.wordBoundary$delegate = r1
            return
        L_0x026f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "maxLines should be greater than 0"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x027b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.HISPj7KHQ7.<init>(androidx.compose.ui.text.platform.Wja3o2vx62, int, boolean, long):void");
    }

    public final DxDJysLV5r BsUTWEAMAI(int i) {
        if (i < 0 || i > this.paragraphIntrinsics.BsUTWEAMAI().length()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "offset(", ") is out of bounds (0,");
            OooOO0.append(this.paragraphIntrinsics.BsUTWEAMAI().length());
            throw new AssertionError(OooOO0.toString());
        }
        float OooOO0o = Wja3o2vx62.OooOO0o(this.layout, i);
        int OooO0OO = this.layout.OooO0OO(i);
        return new DxDJysLV5r(OooOO0o, this.layout.OooO0oo(OooO0OO), OooOO0o, this.layout.cWbN6pumKk(OooO0OO));
    }

    public final DxDJysLV5r DxDJysLV5r(int i) {
        float OooOO0o = Wja3o2vx62.OooOO0o(this.layout, i);
        float OooOO0o2 = Wja3o2vx62.OooOO0o(this.layout, i + 1);
        int OooO0OO = this.layout.OooO0OO(i);
        return new DxDJysLV5r(OooOO0o, this.layout.OooO0oo(OooO0OO), OooOO0o2, this.layout.cWbN6pumKk(OooO0OO));
    }

    public final int OooO(int i) {
        return this.layout.OooO0oO(i);
    }

    public final float OooO00o() {
        if (this.maxLines < this.layout.SJowARcXwM()) {
            return this.layout.R7N8DF4OVS(this.maxLines - 1);
        }
        return this.layout.R7N8DF4OVS(this.layout.SJowARcXwM() - 1);
    }

    public final float OooO0O0(int i) {
        return this.layout.cWbN6pumKk(i);
    }

    public final int OooO0OO() {
        return this.layout.SJowARcXwM();
    }

    public final int OooO0Oo(int i, boolean z) {
        return z ? this.layout.OooO(i) : this.layout.OooO0O0(i);
    }

    public final int OooO0o(float f) {
        return this.layout.OooO0Oo((int) f);
    }

    public final int OooO0o0(int i) {
        return this.layout.OooO0OO(i);
    }

    public final float OooO0oO(int i) {
        return this.layout.OooO0o0(i);
    }

    public final float OooO0oo(int i) {
        return this.layout.OooO0o(i);
    }

    public final float OooOO0(int i) {
        return this.layout.OooO0oo(i);
    }

    public final float OooOO0O() {
        return this.paragraphIntrinsics.eyd3OXAZgV();
    }

    public final int OooOO0o(long j) {
        return this.layout.OooOO0(eyd3OXAZgV.R7N8DF4OVS(j), this.layout.OooO0Oo((int) eyd3OXAZgV.cWbN6pumKk(j)));
    }

    public final oOOO0O0O.o00000Oo.cWbN6pumKk OooOOO(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.paragraphIntrinsics.BsUTWEAMAI().length()) {
            StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "Start(", ") or End(", ") is out of Range(0..");
            BsUTWEAMAI.append(this.paragraphIntrinsics.BsUTWEAMAI().length());
            BsUTWEAMAI.append("), or start > end!");
            throw new AssertionError(BsUTWEAMAI.toString());
        }
        Path path = new Path();
        this.layout.OooOOO0(i, i2, path);
        return new oOOO0O0O.o00000Oo.cWbN6pumKk(path);
    }

    public final ResolvedTextDirection OooOOO0(int i) {
        return this.layout.OooOO0O(this.layout.OooO0OO(i)) == 1 ? ResolvedTextDirection.Ltr : ResolvedTextDirection.Rtl;
    }

    public final List OooOOOO() {
        return this.placeholderRects;
    }

    public final Locale OooOOOo() {
        Locale textLocale = this.paragraphIntrinsics.OooO00o().getTextLocale();
        C8255OooO0o0.OooOO0o(textLocale, "paragraphIntrinsics.textPaint.textLocale");
        return textLocale;
    }

    public final C1290HISPj7KHQ7 OooOOo() {
        return (C1290HISPj7KHQ7) this.wordBoundary$delegate.getValue();
    }

    public final float OooOOo0() {
        return (float) C1483HISPj7KHQ7.OyIbF7L6XB(this.constraints);
    }

    public final void OooOOoo(OooO0o oooO0o, C1089OooO0Oo oooO0Oo, C1114Oooo0o0 oooo0o0, SJowARcXwM sJowARcXwM) {
        oOOO0O0O.o000.Wja3o2vx62 OooO00o = this.paragraphIntrinsics.OooO00o();
        OooO00o.HISPj7KHQ7(oooO0Oo, oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(OooOOo0(), SJowARcXwM()));
        OooO00o.eyd3OXAZgV(oooo0o0);
        OooO00o.DxDJysLV5r(sJowARcXwM);
        Canvas Wja3o2vx62 = C1123eyd3OXAZgV.Wja3o2vx62(oooO0o);
        if (this.layout.HISPj7KHQ7()) {
            Wja3o2vx62.save();
            Wja3o2vx62.clipRect(0.0f, 0.0f, OooOOo0(), SJowARcXwM());
        }
        this.layout.OooOOo0(Wja3o2vx62);
        if (this.layout.HISPj7KHQ7()) {
            Wja3o2vx62.restore();
        }
    }

    public final void OooOo00(OooO0o oooO0o, long j, C1114Oooo0o0 oooo0o0, SJowARcXwM sJowARcXwM) {
        oOOO0O0O.o000.Wja3o2vx62 OooO00o = this.paragraphIntrinsics.OooO00o();
        OooO00o.Wja3o2vx62(j);
        OooO00o.eyd3OXAZgV(oooo0o0);
        OooO00o.DxDJysLV5r(sJowARcXwM);
        Canvas Wja3o2vx62 = C1123eyd3OXAZgV.Wja3o2vx62(oooO0o);
        if (this.layout.HISPj7KHQ7()) {
            Wja3o2vx62.save();
            Wja3o2vx62.clipRect(0.0f, 0.0f, OooOOo0(), SJowARcXwM());
        }
        this.layout.OooOOo0(Wja3o2vx62);
        if (this.layout.HISPj7KHQ7()) {
            Wja3o2vx62.restore();
        }
    }

    public final float OyIbF7L6XB(int i, boolean z) {
        return z ? Wja3o2vx62.OooOO0o(this.layout, i) : this.layout.BsUTWEAMAI().HISPj7KHQ7(i, false, false);
    }

    public final boolean R7N8DF4OVS() {
        return this.layout.HISPj7KHQ7();
    }

    public final float SJowARcXwM() {
        return (float) this.layout.Wja3o2vx62();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x002e, code lost:
        r1 = r1.HISPj7KHQ7();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.compose.ui.text.android.Wja3o2vx62 Wja3o2vx62(int r14, int r15, android.text.TextUtils.TruncateAt r16, int r17) {
        /*
            r13 = this;
            r0 = r13
            androidx.compose.ui.text.platform.Wja3o2vx62 r1 = r0.paragraphIntrinsics
            java.lang.CharSequence r3 = r1.BsUTWEAMAI()
            float r4 = r13.OooOOo0()
            androidx.compose.ui.text.platform.Wja3o2vx62 r1 = r0.paragraphIntrinsics
            oOOO0O0O.o000.Wja3o2vx62 r5 = r1.OooO00o()
            androidx.compose.ui.text.platform.Wja3o2vx62 r1 = r0.paragraphIntrinsics
            int r8 = r1.OyIbF7L6XB()
            androidx.compose.ui.text.platform.Wja3o2vx62 r1 = r0.paragraphIntrinsics
            androidx.compose.ui.text.android.HISPj7KHQ7 r12 = r1.cWbN6pumKk()
            androidx.compose.ui.text.platform.Wja3o2vx62 r1 = r0.paragraphIntrinsics
            oOOO0O0O.o0000o0O.OooOOO r1 = r1.SJowARcXwM()
            java.lang.String r2 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            oOOO0O0O.o0000o0O.OooO0oO r1 = r1.OooO0Oo()
            if (r1 == 0) goto L_0x003a
            oOOO0O0O.o0000o0O.OooO0Oo r1 = r1.HISPj7KHQ7()
            if (r1 == 0) goto L_0x003a
            boolean r1 = r1.Wja3o2vx62()
        L_0x0038:
            r9 = r1
            goto L_0x003c
        L_0x003a:
            r1 = 1
            goto L_0x0038
        L_0x003c:
            androidx.compose.ui.text.android.Wja3o2vx62 r1 = new androidx.compose.ui.text.android.Wja3o2vx62
            r2 = r1
            r6 = r14
            r7 = r16
            r10 = r17
            r11 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.HISPj7KHQ7.Wja3o2vx62(int, int, android.text.TextUtils$TruncateAt, int):androidx.compose.ui.text.android.Wja3o2vx62");
    }

    public final float cWbN6pumKk() {
        return this.layout.R7N8DF4OVS(0);
    }

    public final ResolvedTextDirection eyd3OXAZgV(int i) {
        return this.layout.OooOOOo(i) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr;
    }
}
