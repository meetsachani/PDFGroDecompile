package io.ktor.utils.io;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ExceptionUtilsJvmKt$safeCtor$1 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Function1<Throwable, Throwable> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExceptionUtilsJvmKt$safeCtor$1(Function1<? super Throwable, ? extends Throwable> function1) {
        super(1);
        this.$block = function1;
    }

    @Nullable
    public final Throwable invoke(@NotNull Throwable th) {
        Object obj;
        C8255OooO0o0.OooOOO0(th, "e");
        try {
            obj = Result.m4391constructorimpl(this.$block.invoke(th));
        } catch (Throwable th2) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th2));
        }
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        return (Throwable) obj;
    }
}
