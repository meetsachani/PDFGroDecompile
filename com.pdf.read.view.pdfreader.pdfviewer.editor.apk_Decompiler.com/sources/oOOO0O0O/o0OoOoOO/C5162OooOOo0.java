package oOOO0O0O.o0OoOooO;

import android.view.View;
import oOOO0O0O.o0OoOO0o.C5038eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OoOooO.OooOOo0  reason: case insensitive filesystem */
public final class C5162OooOOo0 extends C5160OooOOOo {
    private boolean canUseViewOutline = false;
    /* access modifiers changed from: private */
    public float cornerRadius = 0.0f;

    public C5162OooOOo0(View view) {
        BsUTWEAMAI(view);
    }

    private void BsUTWEAMAI(View view) {
        view.setOutlineProvider(new C5038eyd3OXAZgV(this, 1));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r2 = r9.DxDJysLV5r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00f9, code lost:
        if (r0 == false) goto L_0x00fc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(android.view.View r10) {
        /*
            r9 = this;
            oOOO0O0O.o0OoOooO.OooO0OO r0 = r9.eyd3OXAZgV
            r1 = 0
            if (r0 == 0) goto L_0x0011
            android.graphics.RectF r2 = r9.DxDJysLV5r
            if (r2 != 0) goto L_0x000a
            goto L_0x0011
        L_0x000a:
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r0 = r0.R7N8DF4OVS
            float r0 = r0.HISPj7KHQ7(r2)
            goto L_0x0012
        L_0x0011:
            r0 = r1
        L_0x0012:
            r9.cornerRadius = r0
            android.graphics.RectF r0 = r9.DxDJysLV5r
            boolean r0 = r0.isEmpty()
            r2 = 0
            if (r0 != 0) goto L_0x0029
            oOOO0O0O.o0OoOooO.OooO0OO r0 = r9.eyd3OXAZgV
            if (r0 != 0) goto L_0x0022
            goto L_0x0029
        L_0x0022:
            android.graphics.RectF r3 = r9.DxDJysLV5r
            boolean r0 = r0.DxDJysLV5r(r3)
            goto L_0x002a
        L_0x0029:
            r0 = r2
        L_0x002a:
            r3 = 1
            if (r0 != 0) goto L_0x00fb
            android.graphics.RectF r0 = r9.DxDJysLV5r
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00f8
            oOOO0O0O.o0OoOooO.OooO0OO r0 = r9.eyd3OXAZgV
            if (r0 == 0) goto L_0x00f8
            boolean r4 = r9.Wja3o2vx62
            if (r4 == 0) goto L_0x00f8
            android.graphics.RectF r4 = r9.DxDJysLV5r
            boolean r0 = r0.DxDJysLV5r(r4)
            if (r0 != 0) goto L_0x00f8
            oOOO0O0O.o0OoOooO.OooO0OO r0 = r9.eyd3OXAZgV
            oOOO0O0O.o0OoOooO.DxDJysLV5r r4 = r0.HISPj7KHQ7
            boolean r4 = r4 instanceof oOOO0O0O.o0OoOooO.C5146OooO00o
            if (r4 == 0) goto L_0x00f8
            oOOO0O0O.o0OoOooO.DxDJysLV5r r4 = r0.Wja3o2vx62
            boolean r4 = r4 instanceof oOOO0O0O.o0OoOooO.C5146OooO00o
            if (r4 == 0) goto L_0x00f8
            oOOO0O0O.o0OoOooO.DxDJysLV5r r4 = r0.DxDJysLV5r
            boolean r4 = r4 instanceof oOOO0O0O.o0OoOooO.C5146OooO00o
            if (r4 == 0) goto L_0x00f8
            oOOO0O0O.o0OoOooO.DxDJysLV5r r4 = r0.eyd3OXAZgV
            boolean r4 = r4 instanceof oOOO0O0O.o0OoOooO.C5146OooO00o
            if (r4 == 0) goto L_0x00f8
            android.graphics.RectF r4 = r9.DxDJysLV5r
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r0 = r0.BsUTWEAMAI
            float r0 = r0.HISPj7KHQ7(r4)
            oOOO0O0O.o0OoOooO.OooO0OO r4 = r9.eyd3OXAZgV
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r4 = r4.R7N8DF4OVS
            android.graphics.RectF r5 = r9.DxDJysLV5r
            float r4 = r4.HISPj7KHQ7(r5)
            oOOO0O0O.o0OoOooO.OooO0OO r5 = r9.eyd3OXAZgV
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r5 = r5.SJowARcXwM
            android.graphics.RectF r6 = r9.DxDJysLV5r
            float r5 = r5.HISPj7KHQ7(r6)
            oOOO0O0O.o0OoOooO.OooO0OO r6 = r9.eyd3OXAZgV
            oOOO0O0O.o0OoOooO.eyd3OXAZgV r6 = r6.cWbN6pumKk
            android.graphics.RectF r7 = r9.DxDJysLV5r
            float r6 = r6.HISPj7KHQ7(r7)
            int r7 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x00a2
            int r8 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r8 != 0) goto L_0x00a2
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L_0x00a2
            android.graphics.RectF r0 = r9.DxDJysLV5r
            float r1 = r0.left
            float r1 = r1 - r4
            float r5 = r0.top
            float r6 = r0.right
            float r7 = r0.bottom
            r0.set(r1, r5, r6, r7)
            r9.cornerRadius = r4
            goto L_0x00f6
        L_0x00a2:
            if (r7 != 0) goto L_0x00bd
            int r7 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x00bd
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 != 0) goto L_0x00bd
            android.graphics.RectF r0 = r9.DxDJysLV5r
            float r1 = r0.left
            float r4 = r0.top
            float r4 = r4 - r5
            float r6 = r0.right
            float r7 = r0.bottom
            r0.set(r1, r4, r6, r7)
            r9.cornerRadius = r5
            goto L_0x00f6
        L_0x00bd:
            int r7 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x00da
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 != 0) goto L_0x00da
            int r7 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x00da
            android.graphics.RectF r1 = r9.DxDJysLV5r
            float r4 = r1.left
            float r5 = r1.top
            float r6 = r1.right
            float r6 = r6 + r0
            float r7 = r1.bottom
            r1.set(r4, r5, r6, r7)
            r9.cornerRadius = r0
            goto L_0x00f6
        L_0x00da:
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x00f8
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x00f8
            int r1 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r1 != 0) goto L_0x00f8
            android.graphics.RectF r1 = r9.DxDJysLV5r
            float r4 = r1.left
            float r5 = r1.top
            float r6 = r1.right
            float r7 = r1.bottom
            float r7 = r7 + r0
            r1.set(r4, r5, r6, r7)
            r9.cornerRadius = r0
        L_0x00f6:
            r0 = r3
            goto L_0x00f9
        L_0x00f8:
            r0 = r2
        L_0x00f9:
            if (r0 == 0) goto L_0x00fc
        L_0x00fb:
            r2 = r3
        L_0x00fc:
            r9.canUseViewOutline = r2
            boolean r0 = r9.Wja3o2vx62()
            r0 = r0 ^ r3
            r10.setClipToOutline(r0)
            boolean r0 = r9.Wja3o2vx62()
            if (r0 == 0) goto L_0x0110
            r10.invalidate()
            goto L_0x0113
        L_0x0110:
            r10.invalidateOutline()
        L_0x0113:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOooO.C5162OooOOo0.HISPj7KHQ7(android.view.View):void");
    }

    public final boolean Wja3o2vx62() {
        return !this.canUseViewOutline || this.HISPj7KHQ7;
    }
}
