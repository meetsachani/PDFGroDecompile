package io.ktor.client.engine;

import java.util.Set;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0o0O.OooO0O0;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public abstract class eyd3OXAZgV {
    /* access modifiers changed from: private */
    @NotNull
    public static final Set<String> DATE_HEADERS = C8179OooO0oO.o00000O0(new String[]{OooOO0.OooO0O0(), OooOO0.OooO0Oo(), OooOO0.OooO(), OooOO0.OooO0o0(), OooOO0.OooO0oo()});
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final String KTOR_DEFAULT_USER_AGENT = "Ktor client";

    public static final String Wja3o2vx62() {
        return KTOR_DEFAULT_USER_AGENT;
    }

    public static final void eyd3OXAZgV(C7701OooO0oO oooO0oO, C9935R7N8DF4OVS r7n8df4ovs, Function2 function2) {
        String str;
        String str2;
        C8255OooO0o0.OooOOO0(oooO0oO, "requestHeaders");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "content");
        UtilsKt$mergeHeaders$1 utilsKt$mergeHeaders$1 = new UtilsKt$mergeHeaders$1(oooO0oO, r7n8df4ovs);
        C7702OooO0oo oooO0oo = new C7702OooO0oo();
        utilsKt$mergeHeaders$1.invoke(oooO0oo);
        oooO0oo.OooO0o0().DxDJysLV5r(new UtilsKt$mergeHeaders$2(function2));
        if (oooO0oO.eyd3OXAZgV(OooOO0.OooOo00()) == null && r7n8df4ovs.eyd3OXAZgV().eyd3OXAZgV(OooOO0.OooOo00()) == null && (!OooO0O0.HISPj7KHQ7())) {
            function2.invoke(OooOO0.OooOo00(), KTOR_DEFAULT_USER_AGENT);
        }
        DxDJysLV5r Wja3o2vx62 = r7n8df4ovs.Wja3o2vx62();
        if ((Wja3o2vx62 == null || (str = Wja3o2vx62.toString()) == null) && (str = r7n8df4ovs.eyd3OXAZgV().eyd3OXAZgV(OooOO0.OyIbF7L6XB())) == null) {
            str = oooO0oO.eyd3OXAZgV(OooOO0.OyIbF7L6XB());
        }
        Long HISPj7KHQ72 = r7n8df4ovs.HISPj7KHQ7();
        if ((HISPj7KHQ72 == null || (str2 = HISPj7KHQ72.toString()) == null) && (str2 = r7n8df4ovs.eyd3OXAZgV().eyd3OXAZgV(OooOO0.cWbN6pumKk())) == null) {
            str2 = oooO0oO.eyd3OXAZgV(OooOO0.cWbN6pumKk());
        }
        if (str != null) {
            function2.invoke(OooOO0.OyIbF7L6XB(), str);
        }
        if (str2 != null) {
            function2.invoke(OooOO0.cWbN6pumKk(), str2);
        }
    }
}
