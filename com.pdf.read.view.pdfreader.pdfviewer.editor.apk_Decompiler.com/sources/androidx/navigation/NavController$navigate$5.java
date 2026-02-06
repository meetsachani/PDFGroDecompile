package androidx.navigation;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavController$navigate$5 extends Lambda implements Function1<eyd3OXAZgV, Unit> {
    final /* synthetic */ Bundle $finalArgs;
    final /* synthetic */ Ref$BooleanRef $navigated;
    final /* synthetic */ cWbN6pumKk $node;
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavController$navigate$5(Ref$BooleanRef ref$BooleanRef, BsUTWEAMAI bsUTWEAMAI, cWbN6pumKk cwbn6pumkk, Bundle bundle) {
        super(1);
        this.$navigated = ref$BooleanRef;
        this.this$0 = bsUTWEAMAI;
        this.$node = cwbn6pumkk;
        this.$finalArgs = bundle;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "it");
        this.$navigated.element = true;
        this.this$0.OooO0o0(this.$node, this.$finalArgs, eyd3oxazgv, EmptyList.INSTANCE);
    }
}
