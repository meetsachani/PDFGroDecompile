package kotlinx.coroutines.channels;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8531Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", f = "Channel.kt", l = {599}, m = "next")
final class ChannelIterator$next0$1<E> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public ChannelIterator$next0$1(C9872eyd3OXAZgV<? super ChannelIterator$next0$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ChannelIterator$next0$1 channelIterator$next0$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            channelIterator$next0$1 = this;
        } else {
            channelIterator$next0$1 = new ChannelIterator$next0$1(this);
        }
        Object obj2 = channelIterator$next0$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = channelIterator$next0$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            channelIterator$next0$1.L$0 = null;
            channelIterator$next0$1.label = 1;
            throw null;
        } else if (i2 == 1) {
            C8531Wja3o2vx62 wja3o2vx62 = (C8531Wja3o2vx62) channelIterator$next0$1.L$0;
            Wja3o2vx62.Wja3o2vx62(obj2);
            if (((Boolean) obj2).booleanValue()) {
                return wja3o2vx62.eyd3OXAZgV();
            }
            throw new ClosedReceiveChannelException("Channel was closed");
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
