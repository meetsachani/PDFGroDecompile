package io.ktor.utils.io;

import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0O0oo0.C7734OooO0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.DelimitedKt$skipDelimiterSuspend$2", f = "Delimited.kt", l = {66}, m = "invokeSuspend")
final class DelimitedKt$skipDelimiterSuspend$2 extends SuspendLambda implements Function2<C7734OooO0oO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ ByteBuffer $delimiter;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DelimitedKt$skipDelimiterSuspend$2(ByteBuffer byteBuffer, C9872eyd3OXAZgV<? super DelimitedKt$skipDelimiterSuspend$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$delimiter = byteBuffer;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DelimitedKt$skipDelimiterSuspend$2 delimitedKt$skipDelimiterSuspend$2 = new DelimitedKt$skipDelimiterSuspend$2(this.$delimiter, eyd3oxazgv);
        delimitedKt$skipDelimiterSuspend$2.L$0 = obj;
        return delimitedKt$skipDelimiterSuspend$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C7734OooO0oO oooO0oO;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7734OooO0oO oooO0oO2 = (C7734OooO0oO) this.L$0;
            int remaining = this.$delimiter.remaining();
            this.L$0 = oooO0oO2;
            this.label = 1;
            if (oooO0oO2.OooO(remaining, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooO0oO = oooO0oO2;
        } else if (i == 1) {
            oooO0oO = (C7734OooO0oO) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (OooO0O0.SJowARcXwM(oooO0oO, this.$delimiter) == this.$delimiter.remaining()) {
            return Unit.INSTANCE;
        }
        throw new IOException("Broken delimiter occurred");
    }

    @Nullable
    public final Object invoke(@NotNull C7734OooO0oO oooO0oO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DelimitedKt$skipDelimiterSuspend$2) create(oooO0oO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
