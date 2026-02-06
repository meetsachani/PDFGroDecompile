package androidx.navigation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavController$executePopOperations$6 extends Lambda implements Function1<cWbN6pumKk, Boolean> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavController$executePopOperations$6(BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.this$0 = bsUTWEAMAI;
    }

    public final Boolean invoke(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "destination");
        return Boolean.valueOf(!this.this$0.backStackMap.containsKey(Integer.valueOf(cwbn6pumkk.OooO0O0())));
    }
}
