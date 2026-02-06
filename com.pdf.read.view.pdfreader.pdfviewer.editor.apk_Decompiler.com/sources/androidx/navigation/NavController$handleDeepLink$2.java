package androidx.navigation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oOooo0o.C3486OooO;
import oOOO0O0O.oOooo0o.C3498OooOOO;

final class NavController$handleDeepLink$2 extends Lambda implements Function1<C3498OooOOO, Unit> {
    final /* synthetic */ cWbN6pumKk $node;
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavController$handleDeepLink$2(cWbN6pumKk cwbn6pumkk, BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.$node = cwbn6pumkk;
        this.this$0 = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C3498OooOOO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C3498OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(oooOOO, "$this$navOptions");
        oooOOO.HISPj7KHQ7(AnonymousClass1.INSTANCE);
        cWbN6pumKk cwbn6pumkk = this.$node;
        if (cwbn6pumkk instanceof C3486OooO) {
            int i = cWbN6pumKk.o0000OO0;
            C8255OooO0o0.OooOOO0(cwbn6pumkk, "<this>");
            C8310OooO00o<cWbN6pumKk> DxDJysLV5r = C8313OooO0Oo.DxDJysLV5r(NavDestination$Companion$hierarchy$1.INSTANCE, cwbn6pumkk);
            BsUTWEAMAI bsUTWEAMAI = this.this$0;
            for (cWbN6pumKk cwbn6pumkk2 : DxDJysLV5r) {
                cWbN6pumKk OooOOO0 = bsUTWEAMAI.OooOOO0();
                if (C8255OooO0o0.OooO0o(cwbn6pumkk2, OooOOO0 != null ? OooOOO0.OooO0Oo() : null)) {
                    return;
                }
            }
            if (BsUTWEAMAI.deepLinkSaveState) {
                int i2 = C3486OooO.o0000OO;
                oooOOO.eyd3OXAZgV(AnonymousClass2.INSTANCE, ((cWbN6pumKk) C8313OooO0Oo.R7N8DF4OVS(C8313OooO0Oo.DxDJysLV5r(NavGraph$Companion$childHierarchy$1.INSTANCE, this.this$0.OooOOO()))).OooO0O0());
            }
        }
    }
}
