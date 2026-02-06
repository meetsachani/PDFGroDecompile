package oOOO0O0O.Oooo000;

import androidx.activity.DxDJysLV5r;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOo implements eyd3OXAZgV {
    public final /* synthetic */ DxDJysLV5r o0000OO0;
    private final OooOo00 onBackPressedCallback;

    public OooOo(DxDJysLV5r dxDJysLV5r, OooOo00 oooOo00) {
        C8255OooO0o0.OooOOO0(oooOo00, "onBackPressedCallback");
        this.o0000OO0 = dxDJysLV5r;
        this.onBackPressedCallback = oooOo00;
    }

    public final void cancel() {
        DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        dxDJysLV5r.onBackPressedCallbacks.remove(this.onBackPressedCallback);
        if (C8255OooO0o0.OooO0o(dxDJysLV5r.inProgressCallback, this.onBackPressedCallback)) {
            this.onBackPressedCallback.eyd3OXAZgV();
            dxDJysLV5r.inProgressCallback = null;
        }
        this.onBackPressedCallback.OyIbF7L6XB(this);
        Function0 Wja3o2vx62 = this.onBackPressedCallback.Wja3o2vx62();
        if (Wja3o2vx62 != null) {
            Wja3o2vx62.invoke();
        }
        this.onBackPressedCallback.OooO0O0((Function0) null);
    }
}
