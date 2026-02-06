package com.artifex.sonui.editor.b;

import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

public class m extends h {
    public m(String str, View view, View view2, int i) {
        super(str, view, view2, i);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(float r9) {
        /*
            r8 = this;
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            int r1 = r8.f
            int r1 = r1 * r1
            int r2 = r8.g
            int r2 = r2 * r2
            int r2 = r2 + r1
            double r1 = (double) r2
            double r1 = java.lang.Math.sqrt(r1)
            int r1 = (int) r1
            android.graphics.RectF r2 = new android.graphics.RectF
            int r3 = r8.g
            int r4 = r3 / 2
            int r4 = r4 - r1
            float r4 = (float) r4
            int r5 = r8.f
            int r6 = r5 / 2
            int r6 = r6 - r1
            float r6 = (float) r6
            r7 = 2
            int r3 = r3 / r7
            int r3 = r3 + r1
            float r3 = (float) r3
            int r5 = r5 / r7
            int r5 = r5 + r1
            float r1 = (float) r5
            r2.<init>(r4, r6, r3, r1)
            java.lang.String r1 = r8.e
            int r3 = r1.hashCode()
            r4 = 3
            r5 = 4
            r6 = 1
            switch(r3) {
                case -1055763538: goto L_0x005f;
                case 338780454: goto L_0x0055;
                case 1185388381: goto L_0x004b;
                case 1828778944: goto L_0x0041;
                case 2020771814: goto L_0x0037;
                default: goto L_0x0036;
            }
        L_0x0036:
            goto L_0x0069
        L_0x0037:
            java.lang.String r3 = "onespoke"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0069
            r1 = 0
            goto L_0x006a
        L_0x0041:
            java.lang.String r3 = "twospoke"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0069
            r1 = r6
            goto L_0x006a
        L_0x004b:
            java.lang.String r3 = "eightspoke"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0069
            r1 = r5
            goto L_0x006a
        L_0x0055:
            java.lang.String r3 = "fourspoke"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0069
            r1 = r4
            goto L_0x006a
        L_0x005f:
            java.lang.String r3 = "threespoke"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0069
            r1 = r7
            goto L_0x006a
        L_0x0069:
            r1 = -1
        L_0x006a:
            if (r1 == 0) goto L_0x0087
            if (r1 == r6) goto L_0x0083
            if (r1 == r7) goto L_0x007f
            if (r1 == r4) goto L_0x007b
            if (r1 == r5) goto L_0x0075
            goto L_0x008a
        L_0x0075:
            r1 = 8
            r8.a(r1, r0, r2, r9)
            goto L_0x008a
        L_0x007b:
            r8.a(r5, r0, r2, r9)
            goto L_0x008a
        L_0x007f:
            r8.a(r4, r0, r2, r9)
            goto L_0x008a
        L_0x0083:
            r8.a(r7, r0, r2, r9)
            goto L_0x008a
        L_0x0087:
            r8.a(r6, r0, r2, r9)
        L_0x008a:
            com.artifex.sonui.editor.AnimatableView r9 = r8.d
            r9.setClipPath(r0)
            com.artifex.sonui.editor.AnimatableView r9 = r8.d
            r9.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.b.m.a(float):void");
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
