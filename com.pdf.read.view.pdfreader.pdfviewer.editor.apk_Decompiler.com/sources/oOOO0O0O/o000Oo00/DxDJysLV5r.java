package oOOO0O0O.o000Oo00;

import oOOO0O0O.o000OooO.C1506eyd3OXAZgV;

public abstract class DxDJysLV5r {
    private static final String EM_STRING = "m";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TOFU_STRING = "󟿽";
    private static final ThreadLocal<C1506eyd3OXAZgV> sRectThreadLocal = new ThreadLocal<>();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: android.graphics.PorterDuffXfermode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.graphics.PorterDuffXfermode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: android.graphics.PorterDuffXfermode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: android.graphics.PorterDuffXfermode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: android.graphics.PorterDuffXfermode} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(android.graphics.Paint r3, androidx.core.graphics.BlendModeCompat r4) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L_0x0011
            if (r4 == 0) goto L_0x000d
            java.lang.Object r2 = oOOO0O0O.o000OOO.R7N8DF4OVS.OyIbF7L6XB(r4)
        L_0x000d:
            oOOO0O0O.o000OOO.R7N8DF4OVS.OooO0OO(r3, r2)
            return
        L_0x0011:
            if (r4 == 0) goto L_0x0060
            int[] r0 = oOOO0O0O.o000Oo00.C1449HISPj7KHQ7.HISPj7KHQ7
            int r4 = r4.ordinal()
            r4 = r0[r4]
            switch(r4) {
                case 1: goto L_0x0053;
                case 2: goto L_0x0050;
                case 3: goto L_0x004d;
                case 4: goto L_0x004a;
                case 5: goto L_0x0047;
                case 6: goto L_0x0044;
                case 7: goto L_0x0041;
                case 8: goto L_0x003e;
                case 9: goto L_0x003b;
                case 10: goto L_0x0038;
                case 11: goto L_0x0035;
                case 12: goto L_0x0032;
                case 13: goto L_0x002f;
                case 14: goto L_0x002c;
                case 15: goto L_0x0029;
                case 16: goto L_0x0026;
                case 17: goto L_0x0023;
                case 18: goto L_0x0020;
                default: goto L_0x001e;
            }
        L_0x001e:
            r4 = r2
            goto L_0x0055
        L_0x0020:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.LIGHTEN
            goto L_0x0055
        L_0x0023:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.DARKEN
            goto L_0x0055
        L_0x0026:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.OVERLAY
            goto L_0x0055
        L_0x0029:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SCREEN
            goto L_0x0055
        L_0x002c:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L_0x0055
        L_0x002f:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.ADD
            goto L_0x0055
        L_0x0032:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.XOR
            goto L_0x0055
        L_0x0035:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.DST_ATOP
            goto L_0x0055
        L_0x0038:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_ATOP
            goto L_0x0055
        L_0x003b:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.DST_OUT
            goto L_0x0055
        L_0x003e:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_OUT
            goto L_0x0055
        L_0x0041:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.DST_IN
            goto L_0x0055
        L_0x0044:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_IN
            goto L_0x0055
        L_0x0047:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.DST_OVER
            goto L_0x0055
        L_0x004a:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_OVER
            goto L_0x0055
        L_0x004d:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.DST
            goto L_0x0055
        L_0x0050:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC
            goto L_0x0055
        L_0x0053:
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.CLEAR
        L_0x0055:
            if (r4 == 0) goto L_0x005c
            android.graphics.PorterDuffXfermode r2 = new android.graphics.PorterDuffXfermode
            r2.<init>(r4)
        L_0x005c:
            r3.setXfermode(r2)
            return
        L_0x0060:
            r3.setXfermode(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000Oo00.DxDJysLV5r.HISPj7KHQ7(android.graphics.Paint, androidx.core.graphics.BlendModeCompat):void");
    }
}
