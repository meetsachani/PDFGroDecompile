package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DrawerKt$BottomDrawerScrim$1$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ o00000O $alpha$delegate;
    final /* synthetic */ long $color;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$BottomDrawerScrim$1$1(long j, o00000O o00000o) {
        super(1);
        this.$color = j;
        this.$alpha$delegate = o00000o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        long j = this.$color;
        o00000O o00000o = this.$alpha$delegate;
        int i = C0308OooOOOo.HISPj7KHQ7;
        C1286SJowARcXwM.OoooO00(sJowARcXwM, j, 0, 0, ((Number) o00000o.getValue()).floatValue(), (C1093OooOO0o) null, 0, 118);
    }
}
