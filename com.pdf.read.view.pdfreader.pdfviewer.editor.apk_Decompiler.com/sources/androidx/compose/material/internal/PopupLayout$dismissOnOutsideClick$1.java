package androidx.compose.material.internal;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1490SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class PopupLayout$dismissOnOutsideClick$1 extends Lambda implements Function2<eyd3OXAZgV, C1490SJowARcXwM, Boolean> {
    public static final PopupLayout$dismissOnOutsideClick$1 INSTANCE = new PopupLayout$dismissOnOutsideClick$1();

    public PopupLayout$dismissOnOutsideClick$1() {
        super(2);
    }

    /* renamed from: invoke-KMgbckE  reason: not valid java name */
    public final Boolean invoke(eyd3OXAZgV eyd3oxazgv, C1490SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "bounds");
        boolean z = false;
        if (eyd3oxazgv != null && (eyd3OXAZgV.R7N8DF4OVS(eyd3oxazgv.OooO0OO()) < ((float) sJowARcXwM.eyd3OXAZgV()) || eyd3OXAZgV.R7N8DF4OVS(eyd3oxazgv.OooO0OO()) > ((float) sJowARcXwM.DxDJysLV5r()) || eyd3OXAZgV.cWbN6pumKk(eyd3oxazgv.OooO0OO()) < ((float) sJowARcXwM.BsUTWEAMAI()) || eyd3OXAZgV.cWbN6pumKk(eyd3oxazgv.OooO0OO()) > ((float) sJowARcXwM.HISPj7KHQ7()))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
