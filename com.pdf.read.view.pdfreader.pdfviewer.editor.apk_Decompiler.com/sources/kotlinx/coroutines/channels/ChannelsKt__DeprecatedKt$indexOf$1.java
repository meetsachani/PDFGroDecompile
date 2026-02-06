package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oO0oOooo.C8531Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {517}, m = "indexOf")
final class ChannelsKt__DeprecatedKt$indexOf$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$indexOf$1(C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$indexOf$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ChannelsKt__DeprecatedKt$indexOf$1 channelsKt__DeprecatedKt$indexOf$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            channelsKt__DeprecatedKt$indexOf$1 = this;
        } else {
            channelsKt__DeprecatedKt$indexOf$1 = new ChannelsKt__DeprecatedKt$indexOf$1(this);
        }
        Object obj2 = channelsKt__DeprecatedKt$indexOf$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = channelsKt__DeprecatedKt$indexOf$1.label;
        C8525OooO0oO oooO0oO = null;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            new Ref$IntRef();
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else if (i2 == 1) {
            C8531Wja3o2vx62 wja3o2vx62 = (C8531Wja3o2vx62) channelsKt__DeprecatedKt$indexOf$1.L$3;
            C8525OooO0oO oooO0oO2 = (C8525OooO0oO) channelsKt__DeprecatedKt$indexOf$1.L$2;
            Ref$IntRef ref$IntRef = (Ref$IntRef) channelsKt__DeprecatedKt$indexOf$1.L$1;
            Object obj3 = channelsKt__DeprecatedKt$indexOf$1.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj2);
                while (((Boolean) obj2).booleanValue()) {
                    if (C8255OooO0o0.OooO0o(obj3, wja3o2vx62.eyd3OXAZgV())) {
                        Integer num = new Integer(ref$IntRef.element);
                        oooO0oO2.Wja3o2vx62((CancellationException) null);
                        return num;
                    }
                    ref$IntRef.element++;
                    channelsKt__DeprecatedKt$indexOf$1.L$0 = obj3;
                    channelsKt__DeprecatedKt$indexOf$1.L$1 = ref$IntRef;
                    channelsKt__DeprecatedKt$indexOf$1.L$2 = oooO0oO2;
                    channelsKt__DeprecatedKt$indexOf$1.L$3 = wja3o2vx62;
                    channelsKt__DeprecatedKt$indexOf$1.label = 1;
                    obj2 = wja3o2vx62.Wja3o2vx62(channelsKt__DeprecatedKt$indexOf$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                Unit unit = Unit.INSTANCE;
                oooO0oO2.Wja3o2vx62((CancellationException) null);
                return new Integer(-1);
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
