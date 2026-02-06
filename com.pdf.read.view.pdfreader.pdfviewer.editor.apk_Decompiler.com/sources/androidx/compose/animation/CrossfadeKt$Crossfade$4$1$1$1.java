package androidx.compose.animation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1111Oooo0O0;
import oOOO0O0O.o00000Oo.OooOOOO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class CrossfadeKt$Crossfade$4$1$1$1 extends Lambda implements Function1<OooOOOO, Unit> {
    final /* synthetic */ o00000O $alpha$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$4$1$1$1(o00000O o00000o) {
        super(1);
        this.$alpha$delegate = o00000o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooOOOO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(oooOOOO, "$this$graphicsLayer");
        ((C1111Oooo0O0) oooOOOO).Oooo0OO(CrossfadeKt$Crossfade$4$1.m7invoke$lambda1(this.$alpha$delegate));
    }
}
