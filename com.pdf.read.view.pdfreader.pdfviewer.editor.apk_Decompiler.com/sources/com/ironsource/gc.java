package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class gc implements b2 {
    @NotNull
    public final Map<String, Object> a(@NotNull e1 e1Var) {
        C8255OooO0o0.OooOOO0(e1Var, "adProperties");
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        String ad_unit = e1Var.a().toString();
        C8255OooO0o0.OooOO0o(ad_unit, "adProperties.adFormat.toString()");
        hashMap.put(gm.f, ad_unit);
        hashMap.put("adf", Integer.valueOf(av.b(e1Var.a())));
        String uuid = e1Var.b().toString();
        C8255OooO0o0.OooOO0o(uuid, "adProperties.adId.toString()");
        hashMap.put(gm.i, uuid);
        hashMap.put("mediationAdUnitId", e1Var.c());
        hashMap.put("isMultipleAdUnits", 1);
        return hashMap;
    }
}
