package io.ktor.utils.io;

import java.lang.reflect.Constructor;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$3 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Constructor $constructor$inlined;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$3(Constructor constructor) {
        super(1);
        this.$constructor$inlined = constructor;
    }

    @Nullable
    public final Throwable invoke(@NotNull Throwable th) {
        Object obj;
        C8255OooO0o0.OooOOO0(th, "e");
        try {
            Object newInstance = this.$constructor$inlined.newInstance(new Object[]{th.getMessage()});
            C8255OooO0o0.OooOO0O(newInstance, "null cannot be cast to non-null type kotlin.Throwable");
            Throwable th2 = (Throwable) newInstance;
            th2.initCause(th);
            obj = Result.m4391constructorimpl(th2);
        } catch (Throwable th3) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th3));
        }
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        return (Throwable) obj;
    }
}
