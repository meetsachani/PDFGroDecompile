package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class WindowInsetsConnection_androidKt$imeNestedScroll$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    public static final WindowInsetsConnection_androidKt$imeNestedScroll$2 INSTANCE = new WindowInsetsConnection_androidKt$imeNestedScroll$2();

    public WindowInsetsConnection_androidKt$imeNestedScroll$2() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: androidx.compose.foundation.layout.OooOOO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: androidx.compose.foundation.layout.OooOOO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: oOOO0O0O.OooooOo.OooOOOO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000000o.OooO0O0 invoke(oOOO0O0O.o000000o.OooO0O0 r9, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r10, int r11) {
        /*
            r8 = this;
            java.lang.String r11 = "$this$composed"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r11)
            androidx.compose.runtime.DxDJysLV5r r10 = (androidx.compose.runtime.DxDJysLV5r) r10
            r11 = -369978792(0xffffffffe9f29258, float:-3.6656392E25)
            r10.o0ooOO0(r11)
            int r11 = oOOO0O0O.OooooOo.C0990OoooO00.HISPj7KHQ7
            oOOO0O0O.OooooOo.OoooO00 r11 = androidx.compose.foundation.layout.C0298OooOO0o.eyd3OXAZgV(r10)
            oOOO0O0O.OooooOo.Wja3o2vx62 r11 = r11.R7N8DF4OVS()
            int r0 = oOOO0O0O.OooooOo.C0989OoooO0.Bottom
            int r1 = oOOO0O0O.OooooOo.C0978Oooo.HISPj7KHQ7
            java.lang.String r1 = "windowInsets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r1)
            r1 = -1011341039(0xffffffffc3b82911, float:-368.32083)
            r10.o0ooOO0(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            r3 = 0
            if (r1 >= r2) goto L_0x0035
            oOOO0O0O.OooooOo.OooOOOO r11 = oOOO0O0O.OooooOo.C0961OooOOOO.o0000OO0
            r10.OooOo(r3)
            goto L_0x009a
        L_0x0035:
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r1 = r10.OooOOOO(r1)
            androidx.compose.ui.unit.LayoutDirection r1 = (androidx.compose.ui.unit.LayoutDirection) r1
            oOOO0O0O.OooooOo.Oooo0 r2 = oOOO0O0O.OooooOo.C0983Oooo0O0.HISPj7KHQ7
            r2.getClass()
            oOOO0O0O.OooooOo.Oooo0O0 r0 = oOOO0O0O.OooooOo.C0979Oooo0.HISPj7KHQ7(r0, r1)
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.cWbN6pumKk()
            java.lang.Object r1 = r10.OooOOOO(r1)
            android.view.View r1 = (android.view.View) r1
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r2 = r10.OooOOOO(r2)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r2 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r2
            java.lang.Object[] r4 = new java.lang.Object[]{r11, r1, r0, r2}
            r5 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r10.o0ooOO0(r5)
            r5 = r3
            r6 = r5
        L_0x0068:
            r7 = 4
            if (r5 >= r7) goto L_0x0075
            r7 = r4[r5]
            boolean r7 = r10.OooO0oO(r7)
            r6 = r6 | r7
            int r5 = r5 + 1
            goto L_0x0068
        L_0x0075:
            java.lang.Object r4 = r10.OooooOo()
            if (r6 != 0) goto L_0x0081
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r4 != r5) goto L_0x0089
        L_0x0081:
            androidx.compose.foundation.layout.OooOOO0 r4 = new androidx.compose.foundation.layout.OooOOO0
            r4.<init>(r11, r1, r0, r2)
            r10.o000000(r4)
        L_0x0089:
            r10.OooOo(r3)
            r11 = r4
            androidx.compose.foundation.layout.OooOOO0 r11 = (androidx.compose.foundation.layout.OooOOO0) r11
            androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1 r0 = new androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1
            r0.<init>(r11)
            oOOO0O0O.o00oO0o.C3017OooOo.Wja3o2vx62(r11, r0, r10)
            r10.OooOo(r3)
        L_0x009a:
            r0 = 0
            oOOO0O0O.o000000o.OooO0O0 r9 = androidx.compose.ui.input.nestedscroll.Wja3o2vx62.HISPj7KHQ7(r9, r11, r0)
            r10.OooOo(r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$imeNestedScroll$2.invoke(oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk, int):oOOO0O0O.o000000o.OooO0O0");
    }
}
