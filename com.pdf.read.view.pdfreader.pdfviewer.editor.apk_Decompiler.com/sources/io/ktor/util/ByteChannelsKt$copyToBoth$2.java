package io.ktor.util;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

final class ByteChannelsKt$copyToBoth$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ cWbN6pumKk $first;
    final /* synthetic */ cWbN6pumKk $second;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelsKt$copyToBoth$2(cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2) {
        super(1);
        this.$first = cwbn6pumkk;
        this.$second = cwbn6pumkk2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        if (th != null) {
            this.$first.BsUTWEAMAI(th);
            this.$second.BsUTWEAMAI(th);
        }
    }
}
