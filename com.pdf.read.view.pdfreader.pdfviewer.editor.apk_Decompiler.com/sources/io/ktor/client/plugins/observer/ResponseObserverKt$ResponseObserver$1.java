package io.ktor.client.plugins.observer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

final class ResponseObserverKt$ResponseObserver$1 extends Lambda implements Function1<DxDJysLV5r, Unit> {
    final /* synthetic */ Function2<C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ResponseObserverKt$ResponseObserver$1(Function2<? super C9972eyd3OXAZgV, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        super(1);
        this.$block = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DxDJysLV5r) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$this$install");
        dxDJysLV5r.HISPj7KHQ7(this.$block);
    }
}
