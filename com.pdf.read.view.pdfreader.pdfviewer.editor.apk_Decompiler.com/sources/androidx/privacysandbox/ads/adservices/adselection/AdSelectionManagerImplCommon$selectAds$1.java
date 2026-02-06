package androidx.privacysandbox.ads.adservices.adselection;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00OOooo.C2345HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon", f = "AdSelectionManagerImplCommon.kt", l = {44}, m = "selectAds$suspendImpl")
public final class AdSelectionManagerImplCommon$selectAds$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdSelectionManagerImplCommon this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdSelectionManagerImplCommon$selectAds$1(AdSelectionManagerImplCommon adSelectionManagerImplCommon, C9872eyd3OXAZgV<? super AdSelectionManagerImplCommon$selectAds$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = adSelectionManagerImplCommon;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AdSelectionManagerImplCommon.OooO0O0(this.this$0, (C2345HISPj7KHQ7) null, this);
    }
}
