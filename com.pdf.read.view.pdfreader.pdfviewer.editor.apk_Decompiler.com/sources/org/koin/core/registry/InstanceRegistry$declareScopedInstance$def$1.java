package org.koin.core.registry;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

public final class InstanceRegistry$declareScopedInstance$def$1 extends Lambda implements Function2<HISPj7KHQ7, C9245HISPj7KHQ7, Object> {
    final /* synthetic */ Object $instance;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InstanceRegistry$declareScopedInstance$def$1(Object obj) {
        super(2);
        this.$instance = obj;
    }

    public final Object invoke(@NotNull HISPj7KHQ7 hISPj7KHQ7, @NotNull C9245HISPj7KHQ7 hISPj7KHQ72) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$_createDefinition");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "it");
        return this.$instance;
    }
}
