package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2574Oooo0;
import oOOO0O0O.o00Ooo.C2577Oooo00o;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.material.Oooo0OO  reason: case insensitive filesystem */
public abstract class C0326Oooo0OO {
    private static final int SnackbarFadeInMillis = 150;
    private static final int SnackbarFadeOutMillis = 75;
    private static final int SnackbarInBetweenDelayMillis = 0;

    public static final void HISPj7KHQ7(C2594Ooooo00 ooooo00, OooO0O0 oooO0O0, Function3 function3, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(2036134589);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0oO(ooooo00) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(oooO0O0) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function3) ? 256 : 128;
        }
        if ((i3 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            if (i4 != 0) {
                oooO0O0 = OyIbF7L6XB.o0000OO0;
            }
            dxDJysLV5r.o0ooOO0(-492369756);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new C2574Oooo0();
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            C2574Oooo0 oooo0 = (C2574Oooo0) OooooOo;
            if (!C8255OooO0o0.OooO0o(ooooo00, oooo0.HISPj7KHQ7())) {
                oooo0.DxDJysLV5r(ooooo00);
                Iterable<C2577Oooo00o> Wja3o2vx62 = oooo0.Wja3o2vx62();
                ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(Wja3o2vx62, 10));
                for (C2577Oooo00o eyd3OXAZgV : Wja3o2vx62) {
                    arrayList.add((C2594Ooooo00) eyd3OXAZgV.eyd3OXAZgV());
                }
                ArrayList o0000ooO = OooOO0.o0000ooO(arrayList);
                if (!o0000ooO.contains(ooooo00)) {
                    o0000ooO.add(ooooo00);
                }
                oooo0.Wja3o2vx62().clear();
                ArrayList o00000o0 = OooOO0.o00000o0(o0000ooO);
                Collection Wja3o2vx622 = oooo0.Wja3o2vx62();
                Iterator it2 = o00000o0.iterator();
                while (it2.hasNext()) {
                    C2594Ooooo00 ooooo002 = (C2594Ooooo00) it2.next();
                    Wja3o2vx622.add(new C2577Oooo00o(ooooo002, HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, -94104314, new SnackbarHostKt$FadeInFadeOutWithScale$1$1(ooooo002, ooooo00, o0000ooO, oooo0))));
                }
            }
            OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, false, dxDJysLV5r, -1323940314);
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oooO0O0);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ7);
                } else {
                    dxDJysLV5r.o00000();
                }
                BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(-2137368960);
                dxDJysLV5r.o0ooOO0(-1788016521);
                C0346OooO0Oo Oooo0o = dxDJysLV5r.Oooo0o();
                if (Oooo0o != null) {
                    Oooo0o.OooOo0o();
                    oooo0.BsUTWEAMAI(Oooo0o);
                    List Wja3o2vx623 = oooo0.Wja3o2vx62();
                    int size = Wja3o2vx623.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        C2577Oooo00o oooo00o = (C2577Oooo00o) Wja3o2vx623.get(i5);
                        C2594Ooooo00 ooooo003 = (C2594Ooooo00) oooo00o.HISPj7KHQ7();
                        Function3 Wja3o2vx624 = oooo00o.Wja3o2vx62();
                        dxDJysLV5r.o00Ooo(-208579897, ooooo003);
                        Wja3o2vx624.invoke(HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, 2041982076, new SnackbarHostKt$FadeInFadeOutWithScale$2$1$1(function3, ooooo003, i3)), dxDJysLV5r, 6);
                        dxDJysLV5r.OooOo(false);
                    }
                    C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, false, true);
                    dxDJysLV5r.OooOo(false);
                    dxDJysLV5r.OooOo(false);
                } else {
                    throw new IllegalStateException("no recompose scope found".toString());
                }
            } else {
                eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        OooO0O0 oooO0O02 = oooO0O0;
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new SnackbarHostKt$FadeInFadeOutWithScale$3(ooooo00, oooO0O02, function3, i, i2));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Wja3o2vx62(androidx.compose.material.C0328Oooo0o0 r12, oOOO0O0O.o000000o.OooO0O0 r13, kotlin.jvm.functions.Function3 r14, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r15, int r16, int r17) {
        /*
            r1 = r12
            r4 = r16
            java.lang.String r0 = "hostState"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            r0 = r15
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r2 = 431012348(0x19b0b9fc, float:1.8273092E-23)
            r0.o0ooOOo(r2)
            r2 = r17 & 1
            if (r2 == 0) goto L_0x0018
            r2 = r4 | 6
            goto L_0x0028
        L_0x0018:
            r2 = r4 & 14
            if (r2 != 0) goto L_0x0027
            boolean r2 = r0.OooO0oO(r12)
            if (r2 == 0) goto L_0x0024
            r2 = 4
            goto L_0x0025
        L_0x0024:
            r2 = 2
        L_0x0025:
            r2 = r2 | r4
            goto L_0x0028
        L_0x0027:
            r2 = r4
        L_0x0028:
            r3 = r17 & 2
            if (r3 == 0) goto L_0x0030
            r2 = r2 | 48
        L_0x002e:
            r5 = r13
            goto L_0x0041
        L_0x0030:
            r5 = r4 & 112(0x70, float:1.57E-43)
            if (r5 != 0) goto L_0x002e
            r5 = r13
            boolean r6 = r0.OooO0oO(r13)
            if (r6 == 0) goto L_0x003e
            r6 = 32
            goto L_0x0040
        L_0x003e:
            r6 = 16
        L_0x0040:
            r2 = r2 | r6
        L_0x0041:
            r6 = r17 & 4
            if (r6 == 0) goto L_0x0049
            r2 = r2 | 384(0x180, float:5.38E-43)
        L_0x0047:
            r7 = r14
            goto L_0x005a
        L_0x0049:
            r7 = r4 & 896(0x380, float:1.256E-42)
            if (r7 != 0) goto L_0x0047
            r7 = r14
            boolean r8 = r0.OooO0oO(r14)
            if (r8 == 0) goto L_0x0057
            r8 = 256(0x100, float:3.59E-43)
            goto L_0x0059
        L_0x0057:
            r8 = 128(0x80, float:1.794E-43)
        L_0x0059:
            r2 = r2 | r8
        L_0x005a:
            r8 = r2 & 731(0x2db, float:1.024E-42)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L_0x006d
            boolean r8 = r0.OoooO0()
            if (r8 != 0) goto L_0x0067
            goto L_0x006d
        L_0x0067:
            r0.o0OoOo0()
            r2 = r5
            r3 = r7
            goto L_0x00a0
        L_0x006d:
            if (r3 == 0) goto L_0x0072
            oOOO0O0O.o000000o.OyIbF7L6XB r3 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x0073
        L_0x0072:
            r3 = r5
        L_0x0073:
            if (r6 == 0) goto L_0x0079
            androidx.compose.runtime.internal.HISPj7KHQ7 r5 = androidx.compose.material.C0306OooO0oo.HISPj7KHQ7
            r11 = r5
            goto L_0x007a
        L_0x0079:
            r11 = r7
        L_0x007a:
            oOOO0O0O.o00Ooo.Ooooo00 r5 = r12.HISPj7KHQ7()
            oOOO0O0O.o00oO0o.OoooOo0 r6 = androidx.compose.ui.platform.OooO0O0.eyd3OXAZgV()
            java.lang.Object r6 = r0.OooOOOO(r6)
            oOOO0O0O.o0000Oo0.cWbN6pumKk r6 = (oOOO0O0O.o0000Oo0.cWbN6pumKk) r6
            androidx.compose.material.SnackbarHostKt$SnackbarHost$1 r7 = new androidx.compose.material.SnackbarHostKt$SnackbarHost$1
            r8 = 0
            r7.<init>(r5, r6, r8)
            oOOO0O0O.o00oO0o.C3017OooOo.BsUTWEAMAI(r5, r7, r0)
            oOOO0O0O.o00Ooo.Ooooo00 r5 = r12.HISPj7KHQ7()
            r9 = r2 & 1008(0x3f0, float:1.413E-42)
            r10 = 0
            r6 = r3
            r7 = r11
            r8 = r0
            HISPj7KHQ7(r5, r6, r7, r8, r9, r10)
            r2 = r3
            r3 = r11
        L_0x00a0:
            androidx.compose.runtime.OooO0Oo r6 = r0.OooOoo0()
            if (r6 != 0) goto L_0x00a7
            goto L_0x00b5
        L_0x00a7:
            androidx.compose.material.SnackbarHostKt$SnackbarHost$2 r7 = new androidx.compose.material.SnackbarHostKt$SnackbarHost$2
            r0 = r7
            r1 = r12
            r4 = r16
            r5 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r6.OooOoO0(r7)
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0326Oooo0OO.Wja3o2vx62(androidx.compose.material.Oooo0o0, oOOO0O0O.o000000o.OooO0O0, kotlin.jvm.functions.Function3, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
