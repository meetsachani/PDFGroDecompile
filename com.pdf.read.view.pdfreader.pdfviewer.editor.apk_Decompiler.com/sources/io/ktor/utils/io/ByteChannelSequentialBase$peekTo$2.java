package io.ktor.utils.io;

import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O0oo0.OooO;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.utils.io.ByteChannelSequentialBase$peekTo$2", f = "ByteChannelSequential.kt", l = {823}, m = "invokeSuspend")
final class ByteChannelSequentialBase$peekTo$2 extends SuspendLambda implements Function2<OooO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Ref$LongRef $bytesCopied;
    final /* synthetic */ ByteBuffer $destination;
    final /* synthetic */ long $destinationOffset;
    final /* synthetic */ long $max;
    final /* synthetic */ long $min;
    final /* synthetic */ long $offset;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteChannelSequentialBase$peekTo$2(long j, long j2, Ref$LongRef ref$LongRef, long j3, ByteBuffer byteBuffer, long j4, C9872eyd3OXAZgV<? super ByteChannelSequentialBase$peekTo$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$min = j;
        this.$offset = j2;
        this.$bytesCopied = ref$LongRef;
        this.$max = j3;
        this.$destination = byteBuffer;
        this.$destinationOffset = j4;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ByteChannelSequentialBase$peekTo$2 byteChannelSequentialBase$peekTo$2 = new ByteChannelSequentialBase$peekTo$2(this.$min, this.$offset, this.$bytesCopied, this.$max, this.$destination, this.$destinationOffset, eyd3oxazgv);
        byteChannelSequentialBase$peekTo$2.L$0 = obj;
        return byteChannelSequentialBase$peekTo$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        OooO oooO;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooO oooO2 = (OooO) this.L$0;
            this.L$0 = oooO2;
            this.label = 1;
            if (oooO2.OooOOoo((int) C6676OooO0o.Oooo0oO(this.$min + this.$offset, 4088), this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooO = oooO2;
        } else if (i == 1) {
            oooO = (OooO) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C7750eyd3OXAZgV eyd3OXAZgV = oooO.eyd3OXAZgV(1);
        if (eyd3OXAZgV == null) {
            int i2 = C7750eyd3OXAZgV.HISPj7KHQ7;
            eyd3OXAZgV = C7750eyd3OXAZgV.Empty;
        }
        if (((long) (eyd3OXAZgV.OooO0O0() - eyd3OXAZgV.OyIbF7L6XB())) > this.$offset) {
            this.$bytesCopied.element = Math.min(((long) (eyd3OXAZgV.OooO0O0() - eyd3OXAZgV.OyIbF7L6XB())) - this.$offset, Math.min(this.$max, ((long) this.$destination.limit()) - this.$destinationOffset));
            C9763eyd3OXAZgV.Wja3o2vx62(eyd3OXAZgV.SJowARcXwM(), this.$offset, this.$bytesCopied.element, this.$destinationOffset, this.$destination);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull OooO oooO, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ByteChannelSequentialBase$peekTo$2) create(oooO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
