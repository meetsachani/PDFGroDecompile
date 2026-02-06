package androidx.activity;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooo000.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class OnBackPressedDispatcher$1 extends Lambda implements Function1<Wja3o2vx62, Unit> {
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OnBackPressedDispatcher$1(DxDJysLV5r dxDJysLV5r) {
        super(1);
        this.this$0 = dxDJysLV5r;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "backEvent");
        DxDJysLV5r.DxDJysLV5r(this.this$0, wja3o2vx62);
    }
}
