package com.artifex.sonui.editor.a;

import android.graphics.Path;
import android.graphics.RectF;
import com.artifex.sonui.editor.SlideShowConductorView;

public class o extends k {
    public o(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
        super(i, z, i2, slideShowConductorView);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x004b, code lost:
        if (r0 != 4) goto L_0x0059;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(float r10) {
        /*
            r9 = this;
            android.graphics.Path r6 = new android.graphics.Path
            r6.<init>()
            int r0 = r9.c
            r7 = 1
            if (r0 != r7) goto L_0x0018
            int r0 = r9.g
            float r3 = (float) r0
            int r0 = r9.f
            float r4 = (float) r0
            android.graphics.Path$Direction r5 = android.graphics.Path.Direction.CCW
            r1 = 0
            r2 = 0
            r0 = r6
            r0.addRect(r1, r2, r3, r4, r5)
        L_0x0018:
            int r0 = r9.f
            int r0 = r0 * r0
            int r1 = r9.g
            int r1 = r1 * r1
            int r1 = r1 + r0
            double r0 = (double) r1
            double r0 = java.lang.Math.sqrt(r0)
            int r0 = (int) r0
            android.graphics.RectF r1 = new android.graphics.RectF
            int r2 = r9.g
            int r3 = r2 / 2
            int r3 = r3 - r0
            float r3 = (float) r3
            int r4 = r9.f
            int r5 = r4 / 2
            int r5 = r5 - r0
            float r5 = (float) r5
            r8 = 2
            int r2 = r2 / r8
            int r2 = r2 + r0
            float r2 = (float) r2
            int r4 = r4 / r8
            int r4 = r4 + r0
            float r0 = (float) r4
            r1.<init>(r3, r5, r2, r0)
            int r0 = r9.d
            r2 = 8
            if (r0 == r2) goto L_0x004e
            if (r0 == r7) goto L_0x0056
            if (r0 == r8) goto L_0x0052
            r2 = 3
            if (r0 == r2) goto L_0x004e
            r2 = 4
            if (r0 == r2) goto L_0x004e
            goto L_0x0059
        L_0x004e:
            r9.a(r2, r6, r1, r10)
            goto L_0x0059
        L_0x0052:
            r9.a(r8, r6, r1, r10)
            goto L_0x0059
        L_0x0056:
            r9.a(r7, r6, r1, r10)
        L_0x0059:
            com.artifex.sonui.editor.SlideShowConductorView r10 = r9.e
            if (r10 == 0) goto L_0x0065
            r10.setClipPath(r6)
            com.artifex.sonui.editor.SlideShowConductorView r10 = r9.e
            r10.invalidate()
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.a.o.a(float):void");
    }

    private void a(int i, Path path, RectF rectF, float f) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 360 / i;
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, (float) ((i2 * i3) - 90), (((float) i3) * f) - 0.05f);
            path.lineTo(rectF.centerX(), rectF.centerY());
        }
    }
}
