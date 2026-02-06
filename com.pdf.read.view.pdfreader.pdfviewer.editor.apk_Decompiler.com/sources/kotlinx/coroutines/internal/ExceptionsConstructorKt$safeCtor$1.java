package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ExceptionsConstructorKt$safeCtor$1 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ Function1<Throwable, Throwable> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExceptionsConstructorKt$safeCtor$1(Function1<? super Throwable, ? extends Throwable> function1) {
        super(1);
        this.$block = function1;
    }

    @Nullable
    public final Throwable invoke(@NotNull Throwable th) {
        Object obj;
        Throwable th2 = null;
        try {
            Throwable invoke = this.$block.invoke(th);
            if (!C8255OooO0o0.OooO0o(th.getMessage(), invoke.getMessage()) && !C8255OooO0o0.OooO0o(invoke.getMessage(), th.toString())) {
                invoke = null;
            }
            obj = Result.m4391constructorimpl(invoke);
        } catch (Throwable th3) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th3));
        }
        if (!Result.m4397isFailureimpl(obj)) {
            th2 = obj;
        }
        return th2;
    }
}
