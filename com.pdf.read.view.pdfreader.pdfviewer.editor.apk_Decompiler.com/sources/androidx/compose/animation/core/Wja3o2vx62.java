package androidx.compose.animation.core;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.Ooooo00.C0857OooOoO;
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.Ooooo00.C0879OoooOOo;
import oOOO0O0O.Ooooo00.Oooo0;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class Wja3o2vx62 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C0857OooOoO defaultAnimation = OooO0O0.OooOoo(0.0f, (Object) null, 7);
    private static final C0857OooOoO dpDefaultSpring = OooO0O0.OooOoo(0.0f, new C1482DxDJysLV5r(0.1f), 3);
    private static final C0857OooOoO intDefaultSpring = OooO0O0.OooOoo(0.0f, 1, 3);
    private static final C0857OooOoO intOffsetDefaultSpring = OooO0O0.OooOoo(0.0f, new C1492cWbN6pumKk(oOOO0O0O.oOOO0OO0.Wja3o2vx62.HISPj7KHQ7(1, 1)), 3);
    private static final C0857OooOoO intSizeDefaultSpring = OooO0O0.OooOoo(0.0f, new C1488OyIbF7L6XB(C9591OooOO0o.eyd3OXAZgV(1, 1)), 3);
    private static final C0857OooOoO offsetDefaultSpring = OooO0O0.OooOoo(0.0f, new eyd3OXAZgV(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(0.5f, 0.5f)), 3);
    private static final C0857OooOoO rectDefaultSpring = OooO0O0.OooOoo(0.0f, C0879OoooOOo.HISPj7KHQ7(), 3);
    private static final C0857OooOoO sizeDefaultSpring = OooO0O0.OooOoo(0.0f, new R7N8DF4OVS(HISPj7KHQ7.SJowARcXwM(0.5f, 0.5f)), 3);

    static {
        int i = C0879OoooOOo.HISPj7KHQ7;
        int i2 = R7N8DF4OVS.HISPj7KHQ7;
        int i3 = eyd3OXAZgV.HISPj7KHQ7;
        int i4 = C1492cWbN6pumKk.HISPj7KHQ7;
    }

    public static final C0831BsUTWEAMAI HISPj7KHQ7(float f, C0866Oooo00o oooo00o, C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(704104481);
        C0831BsUTWEAMAI eyd3OXAZgV = eyd3OXAZgV(new C1482DxDJysLV5r(f), SJowARcXwM.BsUTWEAMAI(), oooo00o, (Float) null, (Function1) null, dxDJysLV5r, (i << 3) & 896, 8);
        dxDJysLV5r.OooOo(false);
        return eyd3OXAZgV;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: oOOO0O0O.Ooooo00.DxDJysLV5r} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final oOOO0O0O.Ooooo00.C0831BsUTWEAMAI Wja3o2vx62(float r9, oOOO0O0O.Ooooo00.C0832DxDJysLV5r r10, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r11, int r12) {
        /*
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            r12 = 1091643291(0x4111279b, float:9.072169)
            r11.o0ooOO0(r12)
            r12 = 841393485(0x3226a54d, float:9.700057E-9)
            r11.o0ooOO0(r12)
            oOOO0O0O.Ooooo00.OooOoO r12 = defaultAnimation
            r0 = 1008981770(0x3c23d70a, float:0.01)
            r8 = 0
            if (r10 != r12) goto L_0x0043
            java.lang.Float r10 = java.lang.Float.valueOf(r0)
            r12 = 1157296644(0x44faf204, float:2007.563)
            r11.o0ooOO0(r12)
            boolean r10 = r11.OooO0oO(r10)
            java.lang.Object r12 = r11.OooooOo()
            if (r10 != 0) goto L_0x0030
            java.lang.Object r10 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r12 != r10) goto L_0x003d
        L_0x0030:
            java.lang.Float r10 = java.lang.Float.valueOf(r0)
            r12 = 0
            r1 = 3
            oOOO0O0O.Ooooo00.OooOoO r12 = oOOO0O0O.o00oo000.OooO0O0.OooOoo(r12, r10, r1)
            r11.o000000(r12)
        L_0x003d:
            r11.OooOo(r8)
            r10 = r12
            oOOO0O0O.Ooooo00.DxDJysLV5r r10 = (oOOO0O0O.Ooooo00.C0832DxDJysLV5r) r10
        L_0x0043:
            r2 = r10
            r11.OooOo(r8)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            oOOO0O0O.Ooooo00.Oooo0 r1 = androidx.compose.animation.core.SJowARcXwM.Wja3o2vx62()
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
            r6 = 0
            r7 = 0
            r4 = 0
            r0 = r9
            r5 = r11
            oOOO0O0O.Ooooo00.BsUTWEAMAI r9 = eyd3OXAZgV(r0, r1, r2, r3, r4, r5, r6, r7)
            r11.OooOo(r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.Wja3o2vx62.Wja3o2vx62(float, oOOO0O0O.Ooooo00.DxDJysLV5r, oOOO0O0O.o00oO0o.cWbN6pumKk, int):oOOO0O0O.Ooooo00.BsUTWEAMAI");
    }

    public static final C0831BsUTWEAMAI eyd3OXAZgV(Object obj, Oooo0 oooo0, C0832DxDJysLV5r dxDJysLV5r, Float f, Function1 function1, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r2, -846382129, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = new HISPj7KHQ7(obj, oooo0, (Object) null);
            dxDJysLV5r2.o000000(cWbN6pumKk);
        }
        dxDJysLV5r2.OooOo(false);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) cWbN6pumKk;
        C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(function1, dxDJysLV5r2);
        C3036Oooo0oO OyIbF7L6XB2 = BsUTWEAMAI.OyIbF7L6XB(dxDJysLV5r, dxDJysLV5r2);
        dxDJysLV5r2.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r2.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = C4651Wja3o2vx62.HISPj7KHQ7(-1, 6, (BufferOverflow) null);
            dxDJysLV5r2.o000000(OooooOo);
        }
        dxDJysLV5r2.OooOo(false);
        C8515BsUTWEAMAI bsUTWEAMAI = (C8515BsUTWEAMAI) OooooOo;
        dxDJysLV5r2.OooooO0(new AnimateAsStateKt$animateValueAsState$2(bsUTWEAMAI, obj));
        C3017OooOo.BsUTWEAMAI(bsUTWEAMAI, new AnimateAsStateKt$animateValueAsState$3(bsUTWEAMAI, hISPj7KHQ7, OyIbF7L6XB2, OyIbF7L6XB, (C9872eyd3OXAZgV<? super AnimateAsStateKt$animateValueAsState$3>) null), dxDJysLV5r2);
        C0831BsUTWEAMAI R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS();
        dxDJysLV5r2.OooOo(false);
        return R7N8DF4OVS;
    }
}
