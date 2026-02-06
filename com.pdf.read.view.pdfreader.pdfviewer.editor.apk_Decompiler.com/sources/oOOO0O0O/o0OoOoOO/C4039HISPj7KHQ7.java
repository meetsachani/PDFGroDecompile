package oOOO0O0O.o0OOOOoo;

import android.content.Context;
import android.view.View;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO.OooO0OO;
import oOOO0O0O.o0OO0oo0.R7N8DF4OVS;
import oOOO0O0O.o0OOOOo.C4029OooO0oO;

/* renamed from: oOOO0O0O.o0OOOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4039HISPj7KHQ7 {
    public final C4029OooO0oO BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final Context HISPj7KHQ7;
    public final R7N8DF4OVS OyIbF7L6XB;
    public View R7N8DF4OVS;
    public boolean SJowARcXwM = true;
    public final int Wja3o2vx62;
    public final Object cWbN6pumKk = new Object();
    public final double eyd3OXAZgV;

    static {
        C4039HISPj7KHQ7.class.toString();
    }

    public C4039HISPj7KHQ7(Context context, DxDJysLV5r dxDJysLV5r, C4029OooO0oO oooO0oO) {
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = dxDJysLV5r.DxDJysLV5r.DxDJysLV5r;
        OooO0OO oooO0OO = dxDJysLV5r.eyd3OXAZgV;
        this.eyd3OXAZgV = oooO0OO.eyd3OXAZgV.BsUTWEAMAI;
        this.DxDJysLV5r = oooO0OO.Wja3o2vx62.DxDJysLV5r;
        this.OyIbF7L6XB = new R7N8DF4OVS();
        this.BsUTWEAMAI = oooO0oO;
        this.R7N8DF4OVS = null;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.util.Pair HISPj7KHQ7(android.view.View r19, android.content.Context r20, java.util.HashSet r21) {
        /*
            r0 = r20
            r1 = r21
            boolean r2 = r19.isShown()
            r3 = 0
            java.lang.Double r5 = java.lang.Double.valueOf(r3)
            if (r2 != 0) goto L_0x0011
            goto L_0x0049
        L_0x0011:
            java.lang.String r2 = "power"
            java.lang.Object r2 = r0.getSystemService(r2)
            android.os.PowerManager r2 = (android.os.PowerManager) r2
            boolean r2 = r2.isScreenOn()
            if (r2 != 0) goto L_0x0020
            goto L_0x0049
        L_0x0020:
            java.lang.String r2 = "keyguard"
            java.lang.Object r0 = r0.getSystemService(r2)
            android.app.KeyguardManager r0 = (android.app.KeyguardManager) r0
            boolean r0 = r0.inKeyguardRestrictedInputMode()
            if (r0 == 0) goto L_0x002f
            goto L_0x0049
        L_0x002f:
            int r0 = r19.getWindowVisibility()
            if (r0 == 0) goto L_0x0036
            goto L_0x0049
        L_0x0036:
            r0 = r19
        L_0x0038:
            if (r0 == 0) goto L_0x0053
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L_0x0053
            android.view.View r0 = (android.view.View) r0
            float r2 = r0.getAlpha()
            r6 = 0
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 > 0) goto L_0x004e
        L_0x0049:
            android.util.Pair r0 = android.util.Pair.create(r5, r5)
            return r0
        L_0x004e:
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x0038
        L_0x0053:
            int r0 = r19.getWidth()
            int r2 = r19.getHeight()
            int r2 = r2 * r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6 = r19
            boolean r7 = r6.getGlobalVisibleRect(r0)
            if (r7 != 0) goto L_0x006e
            android.util.Pair r0 = android.util.Pair.create(r5, r5)
            return r0
        L_0x006e:
            int r7 = r0.bottom
            int r8 = r0.top
            int r7 = r7 - r8
            int r8 = r0.right
            int r9 = r0.left
            int r8 = r8 - r9
            int r8 = r8 * r7
            double r7 = (double) r8
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x007c:
            if (r6 == 0) goto L_0x01d9
            android.view.ViewParent r11 = r6.getParent()
            if (r11 == 0) goto L_0x01b8
            boolean r12 = r11 instanceof android.view.ViewGroup
            if (r12 == 0) goto L_0x01b8
            boolean r12 = r1.contains(r11)
            if (r12 == 0) goto L_0x0090
            goto L_0x01b8
        L_0x0090:
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            r12 = 1
            r14 = 0
        L_0x0094:
            int r15 = r11.getChildCount()
            if (r14 >= r15) goto L_0x01b8
            android.view.View r15 = r11.getChildAt(r14)
            if (r15 != r6) goto L_0x00a5
            r17 = r7
            r12 = 0
            goto L_0x01ae
        L_0x00a5:
            boolean r16 = r15.isShown()
            if (r16 == 0) goto L_0x01ac
            float r13 = r15.getAlpha()
            r17 = r7
            double r7 = (double) r13
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 <= 0) goto L_0x01ae
            boolean r7 = r15 instanceof android.view.ViewGroup
            if (r7 == 0) goto L_0x00c3
            r7 = r15
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            int r7 = r7.getChildCount()
            if (r7 == 0) goto L_0x01ae
        L_0x00c3:
            float r7 = r6.getZ()
            float r8 = r15.getZ()
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 > 0) goto L_0x01ae
            float r7 = r6.getZ()
            float r8 = r15.getZ()
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 != 0) goto L_0x00dd
            if (r12 != 0) goto L_0x01ae
        L_0x00dd:
            boolean r7 = r1.contains(r15)
            if (r7 == 0) goto L_0x00e5
            goto L_0x01ae
        L_0x00e5:
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            boolean r8 = r15.getGlobalVisibleRect(r7)
            if (r8 != 0) goto L_0x00f2
            goto L_0x01ae
        L_0x00f2:
            int r8 = r0.right
            int r13 = r7.left
            if (r8 <= r13) goto L_0x01ae
            int r8 = r0.bottom
            int r13 = r7.top
            if (r8 <= r13) goto L_0x01ae
            int r8 = r7.right
            int r13 = r0.left
            if (r8 <= r13) goto L_0x01ae
            int r8 = r7.bottom
            int r13 = r0.top
            if (r8 > r13) goto L_0x010c
            goto L_0x01ae
        L_0x010c:
            android.graphics.Rect r8 = new android.graphics.Rect
            r13 = 0
            r8.<init>(r13, r13, r13, r13)
            int r15 = r0.left
            int r13 = r7.left
            if (r15 >= r13) goto L_0x0125
            android.graphics.Rect r8 = new android.graphics.Rect
            int r13 = r0.left
            int r15 = r0.top
            int r3 = r7.left
            int r4 = r0.bottom
            r8.<init>(r13, r15, r3, r4)
        L_0x0125:
            int r3 = r7.right
            int r4 = r0.right
            if (r3 >= r4) goto L_0x0151
            android.graphics.Rect r3 = new android.graphics.Rect
            int r4 = r7.right
            int r13 = r0.top
            int r15 = r0.right
            int r1 = r0.bottom
            r3.<init>(r4, r13, r15, r1)
            int r1 = r8.bottom
            int r4 = r8.top
            int r1 = r1 - r4
            int r4 = r8.right
            int r13 = r8.left
            int r4 = r4 - r13
            int r4 = r4 * r1
            int r1 = r3.bottom
            int r13 = r3.top
            int r1 = r1 - r13
            int r13 = r3.right
            int r15 = r3.left
            int r13 = r13 - r15
            int r13 = r13 * r1
            if (r4 >= r13) goto L_0x0151
            r8 = r3
        L_0x0151:
            int r1 = r7.bottom
            int r3 = r0.bottom
            if (r1 >= r3) goto L_0x017d
            android.graphics.Rect r1 = new android.graphics.Rect
            int r3 = r0.left
            int r4 = r7.bottom
            int r13 = r0.right
            int r15 = r0.bottom
            r1.<init>(r3, r4, r13, r15)
            int r3 = r8.bottom
            int r4 = r8.top
            int r3 = r3 - r4
            int r4 = r8.right
            int r13 = r8.left
            int r4 = r4 - r13
            int r4 = r4 * r3
            int r3 = r1.bottom
            int r13 = r1.top
            int r3 = r3 - r13
            int r13 = r1.right
            int r15 = r1.left
            int r13 = r13 - r15
            int r13 = r13 * r3
            if (r4 >= r13) goto L_0x017d
            r8 = r1
        L_0x017d:
            int r1 = r0.top
            int r3 = r7.top
            if (r1 >= r3) goto L_0x01aa
            android.graphics.Rect r1 = new android.graphics.Rect
            int r3 = r0.left
            int r4 = r0.top
            int r0 = r0.right
            int r7 = r7.top
            r1.<init>(r3, r4, r0, r7)
            int r0 = r8.bottom
            int r3 = r8.top
            int r0 = r0 - r3
            int r3 = r8.right
            int r4 = r8.left
            int r3 = r3 - r4
            int r3 = r3 * r0
            int r0 = r1.bottom
            int r4 = r1.top
            int r0 = r0 - r4
            int r4 = r1.right
            int r7 = r1.left
            int r4 = r4 - r7
            int r4 = r4 * r0
            if (r3 >= r4) goto L_0x01aa
            r0 = r1
            goto L_0x01ae
        L_0x01aa:
            r0 = r8
            goto L_0x01ae
        L_0x01ac:
            r17 = r7
        L_0x01ae:
            int r14 = r14 + 1
            r1 = r21
            r7 = r17
            r3 = 0
            goto L_0x0094
        L_0x01b8:
            r17 = r7
            float r1 = r6.getScaleX()
            float r3 = r6.getScaleY()
            float r3 = r3 * r1
            double r3 = (double) r3
            double r9 = r9 * r3
            android.view.ViewParent r1 = r6.getParent()
            boolean r3 = r1 instanceof android.view.View
            if (r3 != 0) goto L_0x01ce
            goto L_0x01db
        L_0x01ce:
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            r1 = r21
            r7 = r17
            r3 = 0
            goto L_0x007c
        L_0x01d9:
            r17 = r7
        L_0x01db:
            double r1 = (double) r2
            double r1 = r1 * r9
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x01e8
            android.util.Pair r0 = android.util.Pair.create(r5, r5)
            return r0
        L_0x01e8:
            double r7 = r17 / r1
            java.lang.Double r3 = java.lang.Double.valueOf(r7)
            int r4 = r0.bottom
            int r5 = r0.top
            int r4 = r4 - r5
            int r5 = r0.right
            int r0 = r0.left
            int r5 = r5 - r0
            int r5 = r5 * r4
            double r4 = (double) r5
            double r4 = r4 / r1
            java.lang.Double r0 = java.lang.Double.valueOf(r4)
            android.util.Pair r0 = android.util.Pair.create(r3, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOOOoo.C4039HISPj7KHQ7.HISPj7KHQ7(android.view.View, android.content.Context, java.util.HashSet):android.util.Pair");
    }
}
