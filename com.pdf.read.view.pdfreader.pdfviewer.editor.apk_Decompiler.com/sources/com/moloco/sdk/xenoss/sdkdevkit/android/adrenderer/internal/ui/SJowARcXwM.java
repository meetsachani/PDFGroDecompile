package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM implements cWbN6pumKk {
    public final LinkedHashMap o0000OO0 = new LinkedHashMap();

    public final void HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "button");
        this.o0000OO0.put(eyd3oxazgv.HISPj7KHQ7, eyd3oxazgv);
    }

    public final void Wja3o2vx62(a$a$c$a a_a_c_a) {
        C8255OooO0o0.OooOOO0(a_a_c_a, "buttonType");
        this.o0000OO0.remove(a_a_c_a);
    }

    public final ArrayList eyd3OXAZgV() {
        List<Pair> OooO0oO = OooOo.OooO0oO(this.o0000OO0);
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(OooO0oO, 10));
        for (Pair second : OooO0oO) {
            arrayList.add((eyd3OXAZgV) second.getSecond());
        }
        return arrayList;
    }
}
