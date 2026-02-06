package org.koin.core.module.dsl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

public final class ScopedFactoryOfKt$factoryOf$1 extends Lambda implements Function2<HISPj7KHQ7, C9245HISPj7KHQ7, Object> {
    final /* synthetic */ Function0<Object> $constructor;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ScopedFactoryOfKt$factoryOf$1(Function0<Object> function0) {
        super(2);
        this.$constructor = function0;
    }

    public final Object invoke(@NotNull HISPj7KHQ7 hISPj7KHQ7, @NotNull C9245HISPj7KHQ7 hISPj7KHQ72) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$factory");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "it");
        return this.$constructor.invoke();
    }
}
