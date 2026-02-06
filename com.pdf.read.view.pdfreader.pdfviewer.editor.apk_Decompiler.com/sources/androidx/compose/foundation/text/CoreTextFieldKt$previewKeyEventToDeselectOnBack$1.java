package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.SJowARcXwM;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000O0.Wja3o2vx62;
import oOOO0O0O.o0000O0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CoreTextFieldKt$previewKeyEventToDeselectOnBack$1 extends Lambda implements Function1<Wja3o2vx62, Boolean> {
    final /* synthetic */ SJowARcXwM $manager;
    final /* synthetic */ OooO0o $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$previewKeyEventToDeselectOnBack$1(OooO0o oooO0o, SJowARcXwM sJowARcXwM) {
        super(1);
        this.$state = oooO0o;
        this.$manager = sJowARcXwM;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m112invokeZmokQxo(((Wja3o2vx62) obj).HISPj7KHQ7());
    }

    /* renamed from: invoke-ZmokQxo  reason: not valid java name */
    public final Boolean m112invokeZmokQxo(KeyEvent keyEvent) {
        boolean z;
        C8255OooO0o0.OooOOO0(keyEvent, "keyEvent");
        if (this.$state.eyd3OXAZgV() == HandleState.Selection && keyEvent.getKeyCode() == 4 && DxDJysLV5r.OooOO0o(keyEvent) == eyd3OXAZgV.KeyUp) {
            this.$manager.OooO0Oo((oOOO0O0O.o00000OO.eyd3OXAZgV) null);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
