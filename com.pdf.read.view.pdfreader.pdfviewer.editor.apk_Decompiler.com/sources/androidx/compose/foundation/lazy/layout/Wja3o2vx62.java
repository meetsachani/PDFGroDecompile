package androidx.compose.foundation.lazy.layout;

public abstract class Wja3o2vx62 {
    private static final int MaxItemsToRetainForReuse = 7;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(oOOO0O0O.OoooooO.C1059cWbN6pumKk r13, oOOO0O0O.o000000o.OooO0O0 r14, oOOO0O0O.OoooooO.C1049OooO0OO r15, kotlin.jvm.functions.Function2 r16, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r17, int r18, int r19) {
        /*
            r1 = r13
            r4 = r16
            r5 = r18
            r0 = 8
            r2 = 2
            r3 = 4
            java.lang.String r6 = "itemProvider"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r6)
            java.lang.String r6 = "measurePolicy"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r6)
            r12 = r17
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r6 = 852831187(0x32d52bd3, float:2.4816392E-8)
            r12.o0ooOOo(r6)
            r6 = r19 & 1
            if (r6 == 0) goto L_0x0024
            r6 = r5 | 6
            goto L_0x0034
        L_0x0024:
            r6 = r5 & 14
            if (r6 != 0) goto L_0x0033
            boolean r6 = r12.OooO0oO(r13)
            if (r6 == 0) goto L_0x0030
            r6 = r3
            goto L_0x0031
        L_0x0030:
            r6 = r2
        L_0x0031:
            r6 = r6 | r5
            goto L_0x0034
        L_0x0033:
            r6 = r5
        L_0x0034:
            r2 = r19 & 2
            if (r2 == 0) goto L_0x003c
            r6 = r6 | 48
        L_0x003a:
            r7 = r14
            goto L_0x004d
        L_0x003c:
            r7 = r5 & 112(0x70, float:1.57E-43)
            if (r7 != 0) goto L_0x003a
            r7 = r14
            boolean r8 = r12.OooO0oO(r14)
            if (r8 == 0) goto L_0x004a
            r8 = 32
            goto L_0x004c
        L_0x004a:
            r8 = 16
        L_0x004c:
            r6 = r6 | r8
        L_0x004d:
            r3 = r19 & 4
            if (r3 == 0) goto L_0x0055
            r6 = r6 | 384(0x180, float:5.38E-43)
        L_0x0053:
            r8 = r15
            goto L_0x0066
        L_0x0055:
            r8 = r5 & 896(0x380, float:1.256E-42)
            if (r8 != 0) goto L_0x0053
            r8 = r15
            boolean r9 = r12.OooO0oO(r15)
            if (r9 == 0) goto L_0x0063
            r9 = 256(0x100, float:3.59E-43)
            goto L_0x0065
        L_0x0063:
            r9 = 128(0x80, float:1.794E-43)
        L_0x0065:
            r6 = r6 | r9
        L_0x0066:
            r9 = r19 & 8
            if (r9 == 0) goto L_0x006d
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L_0x007d
        L_0x006d:
            r9 = r5 & 7168(0x1c00, float:1.0045E-41)
            if (r9 != 0) goto L_0x007d
            boolean r9 = r12.OooO0oO(r4)
            if (r9 == 0) goto L_0x007a
            r9 = 2048(0x800, float:2.87E-42)
            goto L_0x007c
        L_0x007a:
            r9 = 1024(0x400, float:1.435E-42)
        L_0x007c:
            r6 = r6 | r9
        L_0x007d:
            r9 = r6 & 5851(0x16db, float:8.199E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r9 != r10) goto L_0x0091
            boolean r9 = r12.OoooO0()
            if (r9 != 0) goto L_0x008a
            goto L_0x0091
        L_0x008a:
            r12.o0OoOo0()
            r2 = r7
            r3 = r8
            goto L_0x0132
        L_0x0091:
            if (r2 == 0) goto L_0x0096
            oOOO0O0O.o000000o.OyIbF7L6XB r2 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x0097
        L_0x0096:
            r2 = r7
        L_0x0097:
            if (r3 == 0) goto L_0x009b
            r3 = 0
            goto L_0x009c
        L_0x009b:
            r3 = r8
        L_0x009c:
            oOOO0O0O.o00oO0o.Oooo0oO r7 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r13, r12)
            androidx.compose.runtime.saveable.BsUTWEAMAI r8 = androidx.compose.runtime.saveable.HISPj7KHQ7.Wja3o2vx62(r12)
            r9 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r12.o0ooOO0(r9)
            java.lang.Object r10 = r12.OooooOo()
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r10 != r11) goto L_0x00c1
            oOOO0O0O.OoooooO.R7N8DF4OVS r10 = new oOOO0O0O.OoooooO.R7N8DF4OVS
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$itemContentFactory$1$1 r11 = new androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$itemContentFactory$1$1
            r11.<init>(r7)
            r10.<init>(r8, r11)
            r12.o000000(r10)
        L_0x00c1:
            r7 = 0
            r12.OooOo(r7)
            oOOO0O0O.OoooooO.R7N8DF4OVS r10 = (oOOO0O0O.OoooooO.C1056R7N8DF4OVS) r10
            r12.o0ooOO0(r9)
            java.lang.Object r8 = r12.OooooOo()
            java.lang.Object r9 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r8 != r9) goto L_0x00e1
            androidx.compose.ui.layout.OooO00o r8 = new androidx.compose.ui.layout.OooO00o
            oOOO0O0O.OoooooO.SJowARcXwM r9 = new oOOO0O0O.OoooooO.SJowARcXwM
            r9.<init>(r10)
            r8.<init>(r9)
            r12.o000000(r8)
        L_0x00e1:
            r12.OooOo(r7)
            androidx.compose.ui.layout.OooO00o r8 = (androidx.compose.ui.layout.OooO00o) r8
            r9 = 617316839(0x24cb81e7, float:8.825728E-17)
            r12.o0ooOO0(r9)
            if (r3 != 0) goto L_0x00ef
            goto L_0x00fa
        L_0x00ef:
            int r9 = r6 >> 6
            r9 = r9 & 14
            r9 = r9 | 576(0x240, float:8.07E-43)
            androidx.compose.foundation.lazy.layout.eyd3OXAZgV.HISPj7KHQ7(r3, r10, r8, r12, r9)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
        L_0x00fa:
            r12.OooOo(r7)
            r9 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r12.o0ooOO0(r9)
            boolean r9 = r12.OooO0oO(r10)
            boolean r11 = r12.OooO0oO(r4)
            r9 = r9 | r11
            java.lang.Object r11 = r12.OooooOo()
            if (r9 != 0) goto L_0x0118
            java.lang.Object r9 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r11 != r9) goto L_0x0120
        L_0x0118:
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2$1 r11 = new androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2$1
            r11.<init>(r10, r4)
            r12.o000000(r11)
        L_0x0120:
            r12.OooOo(r7)
            r9 = r11
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r6 = r6 & 112(0x70, float:1.57E-43)
            r10 = r0 | r6
            r11 = 0
            r6 = r8
            r7 = r2
            r8 = r9
            r9 = r12
            androidx.compose.ui.layout.DxDJysLV5r.HISPj7KHQ7(r6, r7, r8, r9, r10, r11)
        L_0x0132:
            androidx.compose.runtime.OooO0Oo r7 = r12.OooOoo0()
            if (r7 != 0) goto L_0x0139
            goto L_0x0149
        L_0x0139:
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3 r8 = new androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3
            r0 = r8
            r1 = r13
            r4 = r16
            r5 = r18
            r6 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.OooOoO0(r8)
        L_0x0149:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.Wja3o2vx62.HISPj7KHQ7(oOOO0O0O.OoooooO.cWbN6pumKk, oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.OoooooO.OooO0OO, kotlin.jvm.functions.Function2, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
