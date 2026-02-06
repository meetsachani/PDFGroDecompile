package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ru extends ja {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ru(@NotNull u1 u1Var, @NotNull jx jxVar) {
        super(u1Var, jxVar);
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
    }

    private final int a(jx jxVar) {
        Integer num;
        List<z> b2 = jxVar.b();
        ArrayList arrayList = new ArrayList();
        for (T next : b2) {
            if (((z) next).v()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            num = null;
        } else {
            Integer valueOf = Integer.valueOf(b((z) it2.next()));
            while (it2.hasNext()) {
                Integer valueOf2 = Integer.valueOf(b((z) it2.next()));
                if (valueOf.compareTo(valueOf2) > 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    private final int b(z zVar) {
        return zVar.h().l();
    }

    public boolean a(@NotNull z zVar, @NotNull jx jxVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
        return a(jxVar) < b(zVar);
    }
}
