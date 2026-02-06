package io.ktor.client;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class HttpClientConfig$install$2 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ Function1<Object, Unit> $configure;
    final /* synthetic */ Function1<Object, Unit> $previousConfigBlock;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientConfig$install$2(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
        super(1);
        this.$previousConfigBlock = function1;
        this.$configure = function12;
    }

    public final void invoke(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "$this$null");
        Function1<Object, Unit> function1 = this.$previousConfigBlock;
        if (function1 != null) {
            function1.invoke(obj);
        }
        this.$configure.invoke(obj);
    }
}
