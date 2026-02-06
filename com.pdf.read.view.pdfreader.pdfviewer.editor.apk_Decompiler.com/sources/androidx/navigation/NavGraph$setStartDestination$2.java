package androidx.navigation;

import androidx.navigation.serialization.eyd3OXAZgV;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOooo0o.C3515R7N8DF4OVS;

final class NavGraph$setStartDestination$2 extends Lambda implements Function1<cWbN6pumKk, String> {
    final /* synthetic */ Object $startDestRoute;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavGraph$setStartDestination$2(Object obj) {
        super(1);
        this.$startDestRoute = obj;
    }

    public final String invoke(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "startDestination");
        Map SJowARcXwM = cwbn6pumkk.SJowARcXwM();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(SJowARcXwM.size()));
        for (Map.Entry entry : SJowARcXwM.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((C3515R7N8DF4OVS) entry.getValue()).HISPj7KHQ7());
        }
        return eyd3OXAZgV.Wja3o2vx62(this.$startDestRoute, linkedHashMap);
    }
}
