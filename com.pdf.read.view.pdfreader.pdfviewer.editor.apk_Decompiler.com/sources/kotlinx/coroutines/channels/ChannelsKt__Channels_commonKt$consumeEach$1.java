package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oO0oOooo.C8531Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", l = {82}, m = "consumeEach")
final class ChannelsKt__Channels_commonKt$consumeEach$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__Channels_commonKt$consumeEach$1(C9872eyd3OXAZgV<? super ChannelsKt__Channels_commonKt$consumeEach$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ChannelsKt__Channels_commonKt$consumeEach$1 channelsKt__Channels_commonKt$consumeEach$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            channelsKt__Channels_commonKt$consumeEach$1 = this;
        } else {
            channelsKt__Channels_commonKt$consumeEach$1 = new ChannelsKt__Channels_commonKt$consumeEach$1(this);
        }
        Object obj2 = channelsKt__Channels_commonKt$consumeEach$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = channelsKt__Channels_commonKt$consumeEach$1.label;
        C8525OooO0oO oooO0oO = null;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else if (i2 == 1) {
            C8531Wja3o2vx62 wja3o2vx62 = (C8531Wja3o2vx62) channelsKt__Channels_commonKt$consumeEach$1.L$2;
            C8525OooO0oO oooO0oO2 = (C8525OooO0oO) channelsKt__Channels_commonKt$consumeEach$1.L$1;
            Function1 function1 = (Function1) channelsKt__Channels_commonKt$consumeEach$1.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj2);
                while (((Boolean) obj2).booleanValue()) {
                    function1.invoke(wja3o2vx62.eyd3OXAZgV());
                    channelsKt__Channels_commonKt$consumeEach$1.L$0 = function1;
                    channelsKt__Channels_commonKt$consumeEach$1.L$1 = oooO0oO2;
                    channelsKt__Channels_commonKt$consumeEach$1.L$2 = wja3o2vx62;
                    channelsKt__Channels_commonKt$consumeEach$1.label = 1;
                    obj2 = wja3o2vx62.Wja3o2vx62(channelsKt__Channels_commonKt$consumeEach$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                Unit unit = Unit.INSTANCE;
                oooO0oO2.Wja3o2vx62((CancellationException) null);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                oooO0oO = oooO0oO2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    Wja3o2vx62.DxDJysLV5r(oooO0oO, th);
                    throw th3;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
