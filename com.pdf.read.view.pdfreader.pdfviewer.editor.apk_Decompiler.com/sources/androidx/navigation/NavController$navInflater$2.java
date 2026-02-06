package androidx.navigation;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOooo0o.C3496OooOO0O;

final class NavController$navInflater$2 extends Lambda implements Function0<C3496OooOO0O> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavController$navInflater$2(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.this$0 = bsUTWEAMAI;
    }

    public final C3496OooOO0O invoke() {
        C3496OooOO0O cWbN6pumKk = this.this$0.inflater;
        return cWbN6pumKk == null ? new C3496OooOO0O(this.this$0.OooOO0o(), this.this$0._navigatorProvider) : cWbN6pumKk;
    }
}
