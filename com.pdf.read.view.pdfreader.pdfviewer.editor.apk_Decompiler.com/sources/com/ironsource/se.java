package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.metadata.a;
import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class se {
    @NotNull
    private final hk a;

    public se(@NotNull hk hkVar) {
        C8255OooO0o0.OooOOO0(hkVar, "globalDataWriter");
        this.a = hkVar;
    }

    public final void a(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "metaDataJson");
        if (jSONObject.has(a.i)) {
            try {
                Object remove = jSONObject.remove(a.i);
                C8255OooO0o0.OooOO0O(remove, "null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                ArrayList arrayList = (ArrayList) remove;
                if (!arrayList.isEmpty()) {
                    Object obj = arrayList.get(0);
                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
                    this.a.e((String) obj);
                }
            } catch (ClassCastException e) {
                q9.d().a((Throwable) e);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("got the following error " + e.getMessage());
            }
        }
    }
}
