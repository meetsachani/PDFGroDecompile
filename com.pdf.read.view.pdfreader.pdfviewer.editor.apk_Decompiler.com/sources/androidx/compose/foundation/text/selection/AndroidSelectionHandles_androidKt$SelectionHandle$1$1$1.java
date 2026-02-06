package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.semantics.cWbN6pumKk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o00Oo0.C2357OooO0o0;
import oOOO0O0O.o00Oo0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class AndroidSelectionHandles_androidKt$SelectionHandle$1$1$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ boolean $isStartHandle;
    final /* synthetic */ long $position;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidSelectionHandles_androidKt$SelectionHandle$1$1$1(boolean z, long j) {
        super(1);
        this.$isStartHandle = z;
        this.$position = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        Handle handle;
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        cWbN6pumKk DxDJysLV5r = OooO0o.DxDJysLV5r();
        if (this.$isStartHandle) {
            handle = Handle.SelectionStart;
        } else {
            handle = Handle.SelectionEnd;
        }
        ((oOOO0O0O.o0000o0.cWbN6pumKk) oooO0Oo).OooO0Oo(DxDJysLV5r, new C2357OooO0o0(handle, this.$position));
    }
}
