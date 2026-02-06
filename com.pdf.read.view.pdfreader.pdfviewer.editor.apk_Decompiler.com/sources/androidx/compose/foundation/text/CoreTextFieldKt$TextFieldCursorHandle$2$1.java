package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.cWbN6pumKk;
import oOOO0O0O.o00Oo0.C2357OooO0o0;
import oOOO0O0O.o00Oo0.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CoreTextFieldKt$TextFieldCursorHandle$2$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ long $position;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$TextFieldCursorHandle$2$1(long j) {
        super(1);
        this.$position = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        ((cWbN6pumKk) oooO0Oo).OooO0Oo(OooO0o.DxDJysLV5r(), new C2357OooO0o0(Handle.Cursor, this.$position));
    }
}
