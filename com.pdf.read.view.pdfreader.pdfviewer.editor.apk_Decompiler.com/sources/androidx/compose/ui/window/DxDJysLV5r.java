package androidx.compose.ui.window;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3045OoooOo0;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class DxDJysLV5r {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C3045OoooOo0 LocalPopupTestTag = BsUTWEAMAI.DxDJysLV5r(AndroidPopup_androidKt$LocalPopupTestTag$1.INSTANCE);

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01c2  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(oOOO0O0O.o000O00.OooO0O0 r23, kotlin.jvm.functions.Function0 r24, oOOO0O0O.o000O00.OooO0OO r25, kotlin.jvm.functions.Function2 r26, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r27, int r28, int r29) {
        /*
            r8 = r23
            r9 = r26
            r10 = r28
            java.lang.String r0 = "popupPositionProvider"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            r11 = r27
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            r0 = -830247068(0xffffffffce836f64, float:-1.1025577E9)
            r11.o0ooOOo(r0)
            r0 = r29 & 1
            if (r0 == 0) goto L_0x0021
            r0 = r10 | 6
            goto L_0x0031
        L_0x0021:
            r0 = r10 & 14
            if (r0 != 0) goto L_0x0030
            boolean r0 = r11.OooO0oO(r8)
            if (r0 == 0) goto L_0x002d
            r0 = 4
            goto L_0x002e
        L_0x002d:
            r0 = 2
        L_0x002e:
            r0 = r0 | r10
            goto L_0x0031
        L_0x0030:
            r0 = r10
        L_0x0031:
            r1 = r29 & 2
            if (r1 == 0) goto L_0x003a
            r0 = r0 | 48
        L_0x0037:
            r2 = r24
            goto L_0x004c
        L_0x003a:
            r2 = r10 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x0037
            r2 = r24
            boolean r3 = r11.OooO0oO(r2)
            if (r3 == 0) goto L_0x0049
            r3 = 32
            goto L_0x004b
        L_0x0049:
            r3 = 16
        L_0x004b:
            r0 = r0 | r3
        L_0x004c:
            r3 = r10 & 896(0x380, float:1.256E-42)
            if (r3 != 0) goto L_0x0065
            r3 = r29 & 4
            if (r3 != 0) goto L_0x005f
            r3 = r25
            boolean r4 = r11.OooO0oO(r3)
            if (r4 == 0) goto L_0x0061
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x0063
        L_0x005f:
            r3 = r25
        L_0x0061:
            r4 = 128(0x80, float:1.794E-43)
        L_0x0063:
            r0 = r0 | r4
            goto L_0x0067
        L_0x0065:
            r3 = r25
        L_0x0067:
            r4 = r29 & 8
            if (r4 == 0) goto L_0x006e
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L_0x007e
        L_0x006e:
            r4 = r10 & 7168(0x1c00, float:1.0045E-41)
            if (r4 != 0) goto L_0x007e
            boolean r4 = r11.OooO0oO(r9)
            if (r4 == 0) goto L_0x007b
            r4 = 2048(0x800, float:2.87E-42)
            goto L_0x007d
        L_0x007b:
            r4 = 1024(0x400, float:1.435E-42)
        L_0x007d:
            r0 = r0 | r4
        L_0x007e:
            r0 = r0 & 5851(0x16db, float:8.199E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r0 != r4) goto L_0x0090
            boolean r0 = r11.OoooO0()
            if (r0 != 0) goto L_0x008b
            goto L_0x0090
        L_0x008b:
            r11.o0OoOo0()
            goto L_0x0216
        L_0x0090:
            r11.o00O0O()
            r0 = r10 & 1
            r13 = 0
            if (r0 == 0) goto L_0x00a7
            boolean r0 = r11.Oooo0oO()
            if (r0 == 0) goto L_0x009f
            goto L_0x00a7
        L_0x009f:
            r11.o0OoOo0()
        L_0x00a2:
            r20 = r2
            r21 = r3
            goto L_0x00b9
        L_0x00a7:
            if (r1 == 0) goto L_0x00aa
            r2 = 0
        L_0x00aa:
            r0 = r29 & 4
            if (r0 == 0) goto L_0x00a2
            oOOO0O0O.o000O00.OooO0OO r0 = new oOOO0O0O.o000O00.OooO0OO
            r1 = 63
            r0.<init>(r1, r13, r13)
            r21 = r0
            r20 = r2
        L_0x00b9:
            r11.OooOoO0()
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.cWbN6pumKk()
            java.lang.Object r0 = r11.OooOOOO(r0)
            r6 = r0
            android.view.View r6 = (android.view.View) r6
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r0 = r11.OooOOOO(r0)
            r7 = r0
            oOOO0O0O.o000Ooo.Wja3o2vx62 r7 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r7
            oOOO0O0O.o00oO0o.OoooOo0 r0 = LocalPopupTestTag
            java.lang.Object r0 = r11.OooOOOO(r0)
            r22 = r0
            java.lang.String r22 = (java.lang.String) r22
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r0 = r11.OooOOOO(r0)
            r15 = r0
            androidx.compose.ui.unit.LayoutDirection r15 = (androidx.compose.ui.unit.LayoutDirection) r15
            oOOO0O0O.o00oO0o.OyIbF7L6XB r14 = r11.OooO0OO()
            oOOO0O0O.o00oO0o.Oooo0oO r5 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r9, r11)
            java.lang.Object[] r0 = new java.lang.Object[r13]
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1 r2 = androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1.INSTANCE
            r16 = 6
            r1 = 0
            r4 = 3080(0xc08, float:4.316E-42)
            r3 = r11
            r12 = r5
            r5 = r16
            java.lang.Object r0 = androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(r0, r1, r2, r3, r4, r5)
            r5 = r0
            java.util.UUID r5 = (java.util.UUID) r5
            r0 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r11.o0ooOO0(r0)
            java.lang.Object r0 = r11.OooooOo()
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            r4 = 1
            if (r0 != r1) goto L_0x0145
            androidx.compose.ui.window.SJowARcXwM r3 = new androidx.compose.ui.window.SJowARcXwM
            java.lang.String r0 = "popupId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r0)
            r0 = r3
            r1 = r20
            r2 = r21
            r13 = r3
            r3 = r22
            r9 = r4
            r4 = r6
            r16 = r5
            r5 = r7
            r6 = r23
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1 r0 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
            r0.<init>(r13, r12)
            androidx.compose.runtime.internal.HISPj7KHQ7 r1 = new androidx.compose.runtime.internal.HISPj7KHQ7
            r2 = 1302892335(0x4da88f2f, float:3.53494496E8)
            r1.<init>(r2, r0, r9)
            r13.OooO0Oo(r14, r1)
            r11.o000000(r13)
            r0 = r13
            r1 = 0
            goto L_0x0147
        L_0x0145:
            r9 = r4
            r1 = r13
        L_0x0147:
            r11.OooOo(r1)
            androidx.compose.ui.window.SJowARcXwM r0 = (androidx.compose.ui.window.SJowARcXwM) r0
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2 r1 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
            r14 = r1
            r2 = r15
            r15 = r0
            r16 = r20
            r17 = r21
            r18 = r22
            r19 = r2
            r14.<init>(r15, r16, r17, r18, r19)
            oOOO0O0O.o00oO0o.C3017OooOo.Wja3o2vx62(r0, r1, r11)
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3 r1 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
            r14 = r1
            r14.<init>(r15, r16, r17, r18, r19)
            r11.OooooO0(r1)
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4 r1 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
            r1.<init>(r0, r8)
            oOOO0O0O.o00oO0o.C3017OooOo.Wja3o2vx62(r8, r1, r11)
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5 r1 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5
            r3 = 0
            r1.<init>(r0, r3)
            oOOO0O0O.o00oO0o.C3017OooOo.BsUTWEAMAI(r0, r1, r11)
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7 r3 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
            r3.<init>(r0)
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo(r1, r3)
            androidx.compose.ui.window.eyd3OXAZgV r3 = new androidx.compose.ui.window.eyd3OXAZgV
            r3.<init>(r0, r2)
            r0 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r11.o0ooOO0(r0)
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI()
            java.lang.Object r0 = r11.OooOOOO(r0)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r0 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r0
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r2 = r11.OooOOOO(r2)
            androidx.compose.ui.unit.LayoutDirection r2 = (androidx.compose.ui.unit.LayoutDirection) r2
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r4 = r11.OooOOOO(r4)
            oOOO0O0O.o0000Oo0.o00O0O r4 = (oOOO0O0O.o0000Oo0.o00O0O) r4
            androidx.compose.ui.node.HISPj7KHQ7 r5 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r5.getClass()
            kotlin.jvm.functions.Function0 r5 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r1 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r1)
            oOOO0O0O.o00oO0o.DxDJysLV5r r6 = r11.Oooo00O()
            boolean r6 = r6 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r6 == 0) goto L_0x022f
            r11.o0OOO0o()
            boolean r6 = r11.Oooo()
            if (r6 == 0) goto L_0x01cf
            r11.OooOOOo(r5)
            goto L_0x01d2
        L_0x01cf:
            r11.o00000()
        L_0x01d2:
            r11.OooOOoo()
            kotlin.jvm.functions.Function2 r5 = androidx.compose.ui.node.HISPj7KHQ7.DxDJysLV5r()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r3, r5, r11)
            kotlin.jvm.functions.Function2 r3 = androidx.compose.ui.node.HISPj7KHQ7.Wja3o2vx62()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r0, r3, r11)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.eyd3OXAZgV()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r2, r0, r11)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r4, r0, r11)
            r11.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r11)
            r2 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r3 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r3, r1, r0, r11, r2)
            r0 = 2085825549(0x7c532c0d, float:4.3858724E36)
            r11.o0ooOO0(r0)
            r11.OooOo(r3)
            r11.OooOo(r3)
            r11.OooOo(r9)
            r11.OooOo(r3)
            r2 = r20
            r3 = r21
        L_0x0216:
            androidx.compose.runtime.OooO0Oo r7 = r11.OooOoo0()
            if (r7 != 0) goto L_0x021d
            goto L_0x022e
        L_0x021d:
            androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9 r9 = new androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
            r0 = r9
            r1 = r23
            r4 = r26
            r5 = r28
            r6 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.OooOoO0(r9)
        L_0x022e:
            return
        L_0x022f:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.DxDJysLV5r.HISPj7KHQ7(oOOO0O0O.o000O00.OooO0O0, kotlin.jvm.functions.Function0, oOOO0O0O.o000O00.OooO0OO, kotlin.jvm.functions.Function2, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static final void Wja3o2vx62(String str, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(function2, "content");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-498879600);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function2) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !dxDJysLV5r.OoooO0()) {
            BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{LocalPopupTestTag.eyd3OXAZgV(str)}, function2, dxDJysLV5r, (i2 & 112) | 8);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new AndroidPopup_androidKt$PopupTestTag$1(str, function2, i));
        }
    }

    public static final boolean eyd3OXAZgV(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
