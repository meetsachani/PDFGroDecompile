package io.ktor.util;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import org.jetbrains.annotations.Nullable;

final class ByteChannelsKt$split$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C7736Wja3o2vx62 $first;
    final /* synthetic */ C7736Wja3o2vx62 $second;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelsKt$split$2(C7736Wja3o2vx62 wja3o2vx62, C7736Wja3o2vx62 wja3o2vx622) {
        super(1);
        this.$first = wja3o2vx62;
        this.$second = wja3o2vx622;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        if (th != null) {
            this.$first.DxDJysLV5r(th);
            this.$second.DxDJysLV5r(th);
        }
    }
}
