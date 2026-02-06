package com.bytedance.sdk.component.eV.eV;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.rJU;

public class nO extends Is {
    private Bitmap Eq(Eq eq) {
        return (Bitmap) eq.ID().Is(eq.Dv()).Is(eq.nO());
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x0010 A[LOOP:0: B:4:0x0010->B:7:0x0026, LOOP_START, PHI: r1 
      PHI: (r1v1 android.graphics.Bitmap) = (r1v0 android.graphics.Bitmap), (r1v6 android.graphics.Bitmap) binds: [B:3:0x000c, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.Bitmap vDE(com.bytedance.sdk.component.eV.Eq.Eq r4) {
        /*
            r3 = this;
            com.bytedance.sdk.component.eV.Eq.rJU r0 = r4.ID()
            java.util.Collection r0 = r0.Is()
            r1 = 0
            if (r0 != 0) goto L_0x000c
            return r1
        L_0x000c:
            java.util.Iterator r0 = r0.iterator()
        L_0x0010:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0028
            java.lang.Object r1 = r0.next()
            com.bytedance.sdk.component.eV.uQ r1 = (com.bytedance.sdk.component.eV.uQ) r1
            java.lang.String r2 = r4.nO()
            java.lang.Object r1 = r1.Is(r2)
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 == 0) goto L_0x0010
        L_0x0028:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.eV.eV.nO.vDE(com.bytedance.sdk.component.eV.Eq.Eq):android.graphics.Bitmap");
    }

    public void Is(Eq eq) {
        Bitmap bitmap;
        int eAq = eq.eAq();
        if (eAq != 2 && eAq != 1) {
            bitmap = null;
        } else if (eq.ySz() || eq.Dv().VH()) {
            bitmap = vDE(eq);
        } else {
            bitmap = Eq(eq);
        }
        if (bitmap == null) {
            eq.Is((VH) new eAq());
        } else {
            eq.Is((VH) new vZ(bitmap, (rJU) null, false));
        }
    }

    public String Is() {
        return "memory_cache";
    }
}
