package androidx.compose.ui.text.android;

import android.text.TextPaint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class LayoutIntrinsics$maxIntrinsicWidth$2 extends Lambda implements Function0<Float> {
    final /* synthetic */ CharSequence $charSequence;
    final /* synthetic */ TextPaint $textPaint;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutIntrinsics$maxIntrinsicWidth$2(HISPj7KHQ7 hISPj7KHQ7, CharSequence charSequence, TextPaint textPaint) {
        super(0);
        this.this$0 = hISPj7KHQ7;
        this.$charSequence = charSequence;
        this.$textPaint = textPaint;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0056, code lost:
        if (r1.nextSpanTransition(-1, r1.length(), oOOO0O0O.o0000oO0.C1330eyd3OXAZgV.class) != r1.length()) goto L_0x0058;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Float invoke() {
        /*
            r5 = this;
            androidx.compose.ui.text.android.HISPj7KHQ7 r0 = r5.this$0
            android.text.BoringLayout$Metrics r0 = r0.HISPj7KHQ7()
            if (r0 == 0) goto L_0x000c
            int r0 = r0.width
            float r0 = (float) r0
            goto L_0x0019
        L_0x000c:
            java.lang.CharSequence r0 = r5.$charSequence
            int r1 = r0.length()
            android.text.TextPaint r2 = r5.$textPaint
            r3 = 0
            float r0 = android.text.Layout.getDesiredWidth(r0, r3, r1, r2)
        L_0x0019:
            java.lang.CharSequence r1 = r5.$charSequence
            android.text.TextPaint r2 = r5.$textPaint
            r3 = 0
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 != 0) goto L_0x0023
            goto L_0x005b
        L_0x0023:
            boolean r4 = r1 instanceof android.text.Spanned
            if (r4 == 0) goto L_0x005b
            float r2 = r2.getLetterSpacing()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0058
            android.text.Spanned r1 = (android.text.Spanned) r1
            java.lang.String r2 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            int r2 = r1.length()
            r3 = -1
            java.lang.Class<oOOO0O0O.o0000oO0.DxDJysLV5r> r4 = oOOO0O0O.o0000oO0.C1321DxDJysLV5r.class
            int r2 = r1.nextSpanTransition(r3, r2, r4)
            int r4 = r1.length()
            if (r2 == r4) goto L_0x0048
            goto L_0x0058
        L_0x0048:
            int r2 = r1.length()
            java.lang.Class<oOOO0O0O.o0000oO0.eyd3OXAZgV> r4 = oOOO0O0O.o0000oO0.C1330eyd3OXAZgV.class
            int r2 = r1.nextSpanTransition(r3, r2, r4)
            int r1 = r1.length()
            if (r2 == r1) goto L_0x005b
        L_0x0058:
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
        L_0x005b:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.android.LayoutIntrinsics$maxIntrinsicWidth$2.invoke():java.lang.Float");
    }
}
