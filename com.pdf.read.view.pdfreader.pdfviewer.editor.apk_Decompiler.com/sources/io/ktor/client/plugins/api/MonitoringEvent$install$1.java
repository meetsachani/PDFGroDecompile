package io.ktor.client.plugins.api;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class MonitoringEvent$install$1 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ Function1<Object, Unit> $handler;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MonitoringEvent$install$1(Function1<Object, Unit> function1) {
        super(1);
        this.$handler = function1;
    }

    public final void invoke(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "it");
        this.$handler.invoke(obj);
    }
}
