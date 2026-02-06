package org.koin.core.scope;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

final class Scope$resolveInstance$1 extends Lambda implements Function0<String> {
    final /* synthetic */ C9245HISPj7KHQ7 $parameters;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Scope$resolveInstance$1(C9245HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.$parameters = hISPj7KHQ7;
    }

    @NotNull
    public final String invoke() {
        return "| >> parameters " + this.$parameters + ' ';
    }
}
