package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6945OooOO0o;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 implements Comparator {
    public final Long o0000OO;
    public final double o0000OO0;
    public final Integer o0000OOO;
    public final Integer o0000OOo;

    public Wja3o2vx62(double d, Long l, Integer num, Integer num2) {
        this.o0000OO0 = d;
        this.o0000OO = l;
        this.o0000OOO = num;
        this.o0000OOo = num2;
    }

    public final int compare(Object obj, Object obj2) {
        C6945OooOO0o oooOO0o = (C6945OooOO0o) obj;
        C6945OooOO0o oooOO0o2 = (C6945OooOO0o) obj2;
        C8255OooO0o0.OooOOO0(oooOO0o, "mf1");
        C8255OooO0o0.OooOOO0(oooOO0o2, "mf2");
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        g$c g_c = new g$c(ref$IntRef, ref$IntRef2);
        Integer num = oooOO0o.DxDJysLV5r;
        Integer num2 = oooOO0o.BsUTWEAMAI;
        Integer num3 = this.o0000OOO;
        Integer num4 = this.o0000OOo;
        Double BsUTWEAMAI = C6938OooO0o0.BsUTWEAMAI(num, num2, num3, num4);
        Integer num5 = oooOO0o2.DxDJysLV5r;
        Integer num6 = oooOO0o2.BsUTWEAMAI;
        g_c.invoke(C6938OooO0o0.R7N8DF4OVS(BsUTWEAMAI, C6938OooO0o0.BsUTWEAMAI(num5, num6, num3, num4)));
        g_c.invoke(C6938OooO0o0.R7N8DF4OVS(C6938OooO0o0.OyIbF7L6XB(num, num2, num3, num4), C6938OooO0o0.OyIbF7L6XB(num5, num6, num3, num4)));
        double d = this.o0000OO0;
        Long l = this.o0000OO;
        g_c.invoke(C6938OooO0o0.R7N8DF4OVS(C6938OooO0o0.DxDJysLV5r(oooOO0o, d, l), C6938OooO0o0.DxDJysLV5r(oooOO0o2, d, l)));
        Pair pair = new Pair(Integer.valueOf(ref$IntRef.element), Integer.valueOf(ref$IntRef2.element));
        return C8255OooO0o0.OooOOo(((Number) pair.component2()).intValue(), ((Number) pair.component1()).intValue());
    }
}
