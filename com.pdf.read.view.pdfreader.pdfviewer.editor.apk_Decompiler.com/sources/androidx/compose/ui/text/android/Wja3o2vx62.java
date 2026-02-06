package androidx.compose.ui.text.android;

import android.graphics.Canvas;
import android.graphics.Path;
import android.text.Layout;
import oOOO0O0O.o0000o0o.C1317eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 {
    private final int bottomPadding;
    private final boolean didExceedMaxLines;
    private final boolean fallbackLineSpacing = true;
    private final boolean includePadding;
    private final boolean isBoringLayout;
    private final Layout layout;
    private final C8218SJowARcXwM layoutHelper$delegate;
    private final HISPj7KHQ7 layoutIntrinsics;
    private final int lineCount;
    private final int topPadding;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: android.text.StaticLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: android.text.BoringLayout} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Wja3o2vx62(java.lang.CharSequence r24, float r25, oOOO0O0O.o000.Wja3o2vx62 r26, int r27, android.text.TextUtils.TruncateAt r28, int r29, boolean r30, int r31, int r32, androidx.compose.ui.text.android.HISPj7KHQ7 r33) {
        /*
            r23 = this;
            r0 = r23
            r14 = r24
            r1 = r25
            r13 = r31
            r2 = r33
            java.lang.String r3 = "charSequence"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r3)
            java.lang.String r3 = "textPaint"
            r4 = r26
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r3)
            java.lang.String r3 = "layoutIntrinsics"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            r23.<init>()
            r12 = r30
            r0.includePadding = r12
            r8 = 1
            r0.fallbackLineSpacing = r8
            r0.layoutIntrinsics = r2
            int r3 = r24.length()
            android.text.TextDirectionHeuristic r5 = oOOO0O0O.o0000o0o.C1311OooO0OO.eyd3OXAZgV(r29)
            android.text.Layout$Alignment r6 = oOOO0O0O.o0000o0o.C1310OooO0O0.HISPj7KHQ7(r27)
            boolean r7 = r14 instanceof android.text.Spanned
            r15 = 0
            if (r7 == 0) goto L_0x0046
            r7 = r14
            android.text.Spanned r7 = (android.text.Spanned) r7
            r9 = -1
            java.lang.Class<oOOO0O0O.o0000oO0.HISPj7KHQ7> r10 = oOOO0O0O.o0000oO0.C1322HISPj7KHQ7.class
            int r7 = r7.nextSpanTransition(r9, r3, r10)
            if (r7 >= r3) goto L_0x0046
            r3 = 1
            goto L_0x0047
        L_0x0046:
            r3 = r15
        L_0x0047:
            android.text.BoringLayout$Metrics r9 = r33.HISPj7KHQ7()
            double r11 = (double) r1
            r29 = r9
            double r8 = java.lang.Math.ceil(r11)
            float r7 = (float) r8
            int r10 = (int) r7
            if (r29 == 0) goto L_0x00c1
            float r2 = r33.Wja3o2vx62()
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 > 0) goto L_0x00c1
            if (r3 != 0) goto L_0x00c1
            r9 = 1
            r0.isBoringLayout = r9
            java.lang.String r1 = "alignment"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r1)
            java.lang.String r1 = "Failed requirement."
            if (r10 < 0) goto L_0x00b7
            if (r10 < 0) goto L_0x00ad
            if (r28 != 0) goto L_0x0089
            android.text.BoringLayout r11 = new android.text.BoringLayout
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r1 = r11
            r2 = r24
            r3 = r26
            r4 = r10
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r29
            r12 = r9
            r9 = r30
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r21 = r12
            goto L_0x00aa
        L_0x0089:
            r12 = r9
            android.text.BoringLayout r16 = new android.text.BoringLayout
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r1 = r16
            r2 = r24
            r3 = r26
            r4 = r10
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r29
            r9 = r30
            r20 = r10
            r10 = r28
            r21 = r12
            r11 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r11 = r16
        L_0x00aa:
            r22 = r15
            goto L_0x00f4
        L_0x00ad:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x00b7:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x00c1:
            r20 = r10
            r21 = 1
            r0.isBoringLayout = r15
            int r2 = r24.length()
            double r7 = java.lang.Math.ceil(r11)
            float r1 = (float) r7
            int r9 = (int) r1
            r10 = 1065353216(0x3f800000, float:1.0)
            r11 = 0
            r1 = 0
            r22 = r15
            r15 = r1
            r16 = 0
            r17 = 0
            r18 = 0
            r1 = r24
            r3 = r26
            r4 = r20
            r7 = r31
            r19 = 1
            r8 = r28
            r12 = r32
            r13 = r30
            r14 = r19
            android.text.StaticLayout r11 = oOOO0O0O.o0000o0o.C1314SJowARcXwM.HISPj7KHQ7(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L_0x00f4:
            r0.layout = r11
            int r1 = r11.getLineCount()
            r2 = r31
            int r1 = java.lang.Math.min(r1, r2)
            r0.lineCount = r1
            if (r1 >= r2) goto L_0x0107
        L_0x0104:
            r15 = r22
            goto L_0x011b
        L_0x0107:
            int r1 = r1 + -1
            int r2 = r11.getEllipsisCount(r1)
            if (r2 > 0) goto L_0x0119
            int r1 = r11.getLineEnd(r1)
            int r2 = r24.length()
            if (r1 == r2) goto L_0x0104
        L_0x0119:
            r15 = r21
        L_0x011b:
            r0.didExceedMaxLines = r15
            kotlin.Pair r1 = oOOO0O0O.o0000o0o.C1311OooO0OO.Wja3o2vx62(r23)
            kotlin.Pair r2 = oOOO0O0O.o0000o0o.C1311OooO0OO.HISPj7KHQ7(r23)
            java.lang.Object r3 = r1.getFirst()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r4 = r2.getFirst()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            int r3 = java.lang.Math.max(r3, r4)
            r0.topPadding = r3
            java.lang.Object r1 = r1.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r2 = r2.getSecond()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r1 = java.lang.Math.max(r1, r2)
            r0.bottomPadding = r1
            kotlin.LazyThreadSafetyMode r1 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.ui.text.android.TextLayout$layoutHelper$2 r2 = new androidx.compose.ui.text.android.TextLayout$layoutHelper$2
            r2.<init>(r0)
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r1, r2)
            r0.layoutHelper$delegate = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.android.Wja3o2vx62.<init>(java.lang.CharSequence, float, oOOO0O0O.o000.Wja3o2vx62, int, android.text.TextUtils$TruncateAt, int, boolean, int, int, androidx.compose.ui.text.android.HISPj7KHQ7):void");
    }

    public static float OooOO0o(Wja3o2vx62 wja3o2vx62, int i) {
        return wja3o2vx62.BsUTWEAMAI().HISPj7KHQ7(i, true, false);
    }

    public final C1317eyd3OXAZgV BsUTWEAMAI() {
        return (C1317eyd3OXAZgV) this.layoutHelper$delegate.getValue();
    }

    public final Layout DxDJysLV5r() {
        return this.layout;
    }

    public final boolean HISPj7KHQ7() {
        return this.didExceedMaxLines;
    }

    public final int OooO(int i) {
        if (this.layout.getEllipsisStart(i) == 0) {
            return this.layout.getLineVisibleEnd(i);
        }
        return this.layout.getEllipsisStart(i) + this.layout.getLineStart(i);
    }

    public final int OooO00o(int i) {
        return this.layout.getEllipsisStart(i);
    }

    public final int OooO0O0(int i) {
        return this.layout.getEllipsisStart(i) == 0 ? this.layout.getLineEnd(i) : this.layout.getText().length();
    }

    public final int OooO0OO(int i) {
        return this.layout.getLineForOffset(i);
    }

    public final int OooO0Oo(int i) {
        return this.layout.getLineForVertical(this.topPadding + i);
    }

    public final float OooO0o(int i) {
        return this.layout.getLineRight(i);
    }

    public final float OooO0o0(int i) {
        return this.layout.getLineLeft(i);
    }

    public final int OooO0oO(int i) {
        return this.layout.getLineStart(i);
    }

    public final float OooO0oo(int i) {
        return ((float) this.layout.getLineTop(i)) + ((float) (i == 0 ? 0 : this.topPadding));
    }

    public final int OooOO0(float f, int i) {
        return this.layout.getOffsetForHorizontal(i, f);
    }

    public final int OooOO0O(int i) {
        return this.layout.getParagraphDirection(i);
    }

    public final CharSequence OooOOO() {
        CharSequence text = this.layout.getText();
        C8255OooO0o0.OooOO0o(text, "layout.text");
        return text;
    }

    public final void OooOOO0(int i, int i2, Path path) {
        this.layout.getSelectionPath(i, i2, path);
        if (this.topPadding != 0 && !path.isEmpty()) {
            path.offset(0.0f, (float) this.topPadding);
        }
    }

    public final boolean OooOOOO() {
        return this.fallbackLineSpacing && !this.isBoringLayout;
    }

    public final boolean OooOOOo(int i) {
        return this.layout.isRtlCharAt(i);
    }

    public final void OooOOo0(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        int i = this.topPadding;
        if (i != 0) {
            canvas.translate(0.0f, (float) i);
        }
        this.layout.draw(canvas);
        int i2 = this.topPadding;
        if (i2 != 0) {
            canvas.translate(0.0f, ((float) -1) * ((float) i2));
        }
    }

    public final int OyIbF7L6XB(int i) {
        return this.layout.getEllipsisCount(i);
    }

    public final float R7N8DF4OVS(int i) {
        return ((float) this.topPadding) + ((float) this.layout.getLineBaseline(i));
    }

    public final int SJowARcXwM() {
        return this.lineCount;
    }

    public final int Wja3o2vx62() {
        return (this.didExceedMaxLines ? this.layout.getLineBottom(this.lineCount - 1) : this.layout.getHeight()) + this.topPadding + this.bottomPadding;
    }

    public final float cWbN6pumKk(int i) {
        return ((float) this.topPadding) + ((float) this.layout.getLineBottom(i)) + ((float) (i == this.lineCount + -1 ? this.bottomPadding : 0));
    }

    public final boolean eyd3OXAZgV() {
        return this.includePadding;
    }
}
