package io.ktor.utils.io;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0O0oo0.C7734OooO0oO;
import oOOO0O0O.oO0O0oo0.OooO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooo0o.SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteBufferChannel$readSuspendableSession$2", f = "ByteBufferChannel.kt", l = {1630}, m = "invokeSuspend")
final class ByteBufferChannel$readSuspendableSession$2 extends SuspendLambda implements Function2<C7734OooO0oO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<OooO, C9872eyd3OXAZgV<? super Unit>, Object> $consumer;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$readSuspendableSession$2(Function2<? super OooO, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super ByteBufferChannel$readSuspendableSession$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$consumer = function2;
        this.this$0 = hISPj7KHQ7;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ByteBufferChannel$readSuspendableSession$2(this.$consumer, this.this$0, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Function2<OooO, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$consumer;
            SJowARcXwM OooOoO0 = this.this$0.readSession;
            this.label = 1;
            if (function2.invoke(OooOoO0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                this.this$0.readSession.HISPj7KHQ7();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.readSession.HISPj7KHQ7();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7734OooO0oO oooO0oO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ByteBufferChannel$readSuspendableSession$2) create(oooO0oO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
