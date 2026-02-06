package org.koin.java;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOOOO00.C9240HISPj7KHQ7;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

final class KoinJavaComponent$injectOrNull$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ Class<?> $clazz;
    final /* synthetic */ Function0<C9245HISPj7KHQ7> $parameters;
    final /* synthetic */ C9249HISPj7KHQ7 $qualifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public KoinJavaComponent$injectOrNull$1(Class<?> cls, C9249HISPj7KHQ7 hISPj7KHQ7, Function0<? extends C9245HISPj7KHQ7> function0) {
        super(0);
        this.$clazz = cls;
        this.$qualifier = hISPj7KHQ7;
        this.$parameters = function0;
    }

    @Nullable
    public final Object invoke() {
        Class<?> cls = this.$clazz;
        C9249HISPj7KHQ7 hISPj7KHQ7 = this.$qualifier;
        Function0<C9245HISPj7KHQ7> function0 = this.$parameters;
        C8255OooO0o0.OooOOO0(cls, "clazz");
        return C9240HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7().R7N8DF4OVS(C8256OooO0oO.Wja3o2vx62(cls), hISPj7KHQ7, function0);
    }
}
