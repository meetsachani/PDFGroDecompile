package oOOO0O0O.oO0oo00O;

import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo00O.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C8552DxDJysLV5r {
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo CLOSED = new C8569OooOOOo("CLOSED");
    private static final int POINTERS_SHIFT = 16;

    public static final C8551BsUTWEAMAI Wja3o2vx62(C8551BsUTWEAMAI bsUTWEAMAI) {
        while (true) {
            Object HISPj7KHQ7 = C8551BsUTWEAMAI.HISPj7KHQ7(bsUTWEAMAI);
            if (HISPj7KHQ7 == CLOSED) {
                return bsUTWEAMAI;
            }
            C8551BsUTWEAMAI bsUTWEAMAI2 = (C8551BsUTWEAMAI) HISPj7KHQ7;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI = bsUTWEAMAI2;
            } else if (bsUTWEAMAI.R7N8DF4OVS()) {
                return bsUTWEAMAI;
            }
        }
    }

    public static final Object eyd3OXAZgV(C8566OooOOO oooOOO, long j, Function2 function2) {
        while (true) {
            if (oooOOO.o0000OO0 >= j && !oooOOO.BsUTWEAMAI()) {
                return oooOOO;
            }
            Object HISPj7KHQ7 = C8551BsUTWEAMAI.HISPj7KHQ7(oooOOO);
            C8569OooOOOo oooOOOo = CLOSED;
            if (HISPj7KHQ7 == oooOOOo) {
                return oooOOOo;
            }
            C8566OooOOO oooOOO2 = (C8566OooOOO) ((C8551BsUTWEAMAI) HISPj7KHQ7);
            if (oooOOO2 == null) {
                oooOOO2 = (C8566OooOOO) function2.invoke(Long.valueOf(oooOOO.o0000OO0 + 1), oooOOO);
                if (oooOOO.SJowARcXwM(oooOOO2)) {
                    if (oooOOO.BsUTWEAMAI()) {
                        oooOOO.cWbN6pumKk();
                    }
                }
            }
            oooOOO = oooOOO2;
        }
    }
}
