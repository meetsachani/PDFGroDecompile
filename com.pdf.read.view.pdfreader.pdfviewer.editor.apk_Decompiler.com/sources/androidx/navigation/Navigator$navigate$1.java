package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOooo0o.C3499OooOOO0;
import oOOO0O0O.oOooo0o.C3511OooOoOO;
import oOOO0O0O.oOooo0o.C3516SJowARcXwM;
import oOOO0O0O.oOooo0o.OooOo;

final class Navigator$navigate$1 extends Lambda implements Function1<eyd3OXAZgV, eyd3OXAZgV> {
    final /* synthetic */ C3499OooOOO0 $navOptions;
    final /* synthetic */ OooOo $navigatorExtras;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Navigator$navigate$1(OooO00o oooO00o, C3499OooOOO0 oooOOO0, OooOo oooOo) {
        super(1);
        this.this$0 = oooO00o;
        this.$navOptions = oooOOO0;
    }

    public final eyd3OXAZgV invoke(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "backStackEntry");
        cWbN6pumKk DxDJysLV5r = eyd3oxazgv.DxDJysLV5r();
        if (!(DxDJysLV5r instanceof cWbN6pumKk)) {
            DxDJysLV5r = null;
        }
        if (DxDJysLV5r == null) {
            return null;
        }
        cWbN6pumKk DxDJysLV5r2 = this.this$0.DxDJysLV5r(DxDJysLV5r, eyd3oxazgv.eyd3OXAZgV(), this.$navOptions);
        if (DxDJysLV5r2 == null) {
            return null;
        }
        if (DxDJysLV5r2.equals(DxDJysLV5r)) {
            return eyd3oxazgv;
        }
        C3511OooOoOO Wja3o2vx62 = this.this$0.Wja3o2vx62();
        Bundle R7N8DF4OVS = DxDJysLV5r2.R7N8DF4OVS(eyd3oxazgv.eyd3OXAZgV());
        BsUTWEAMAI bsUTWEAMAI = ((DxDJysLV5r) Wja3o2vx62).HISPj7KHQ7;
        return C3516SJowARcXwM.HISPj7KHQ7(bsUTWEAMAI.OooOO0o(), DxDJysLV5r2, R7N8DF4OVS, bsUTWEAMAI.OooOOOO(), bsUTWEAMAI.viewModel);
    }
}
