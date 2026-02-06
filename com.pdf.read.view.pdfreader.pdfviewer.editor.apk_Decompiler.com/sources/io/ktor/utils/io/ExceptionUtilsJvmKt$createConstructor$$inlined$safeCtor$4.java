package io.ktor.utils.io;

import java.lang.reflect.Constructor;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$4 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Constructor $constructor$inlined;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$4(Constructor constructor) {
        super(1);
        this.$constructor$inlined = constructor;
    }

    @Nullable
    public final Throwable invoke(@NotNull Throwable th) {
        Object obj;
        C8255OooO0o0.OooOOO0(th, "e");
        Throwable th2 = null;
        try {
            Object newInstance = this.$constructor$inlined.newInstance((Object[]) null);
            C8255OooO0o0.OooOO0O(newInstance, "null cannot be cast to non-null type kotlin.Throwable");
            Throwable th3 = (Throwable) newInstance;
            th3.initCause(th);
            obj = Result.m4391constructorimpl(th3);
        } catch (Throwable th4) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th4));
        }
        if (!Result.m4397isFailureimpl(obj)) {
            th2 = obj;
        }
        return th2;
    }
}
