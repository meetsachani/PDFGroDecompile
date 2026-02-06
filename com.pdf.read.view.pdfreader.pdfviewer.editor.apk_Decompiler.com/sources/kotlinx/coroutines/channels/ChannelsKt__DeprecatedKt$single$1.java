package kotlinx.coroutines.channels;

import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oO0oOooo.C8531Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {166, 169}, m = "single")
final class ChannelsKt__DeprecatedKt$single$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$single$1(C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$single$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ChannelsKt__DeprecatedKt$single$1 channelsKt__DeprecatedKt$single$1;
        C8525OooO0oO oooO0oO;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            channelsKt__DeprecatedKt$single$1 = this;
        } else {
            channelsKt__DeprecatedKt$single$1 = new ChannelsKt__DeprecatedKt$single$1(this);
        }
        Object obj2 = channelsKt__DeprecatedKt$single$1.result;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = channelsKt__DeprecatedKt$single$1.label;
        C8525OooO0oO oooO0oO2 = null;
        if (i2 != 0) {
            if (i2 == 1) {
                C8531Wja3o2vx62 wja3o2vx62 = (C8531Wja3o2vx62) channelsKt__DeprecatedKt$single$1.L$1;
                C8525OooO0oO oooO0oO3 = (C8525OooO0oO) channelsKt__DeprecatedKt$single$1.L$0;
                try {
                    Wja3o2vx62.Wja3o2vx62(obj2);
                    if (((Boolean) obj2).booleanValue()) {
                        Object eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
                        channelsKt__DeprecatedKt$single$1.L$0 = oooO0oO3;
                        channelsKt__DeprecatedKt$single$1.L$1 = eyd3OXAZgV;
                        channelsKt__DeprecatedKt$single$1.label = 2;
                        Object Wja3o2vx62 = wja3o2vx62.Wja3o2vx62(channelsKt__DeprecatedKt$single$1);
                        if (Wja3o2vx62 != obj3) {
                            obj3 = eyd3OXAZgV;
                            obj2 = Wja3o2vx62;
                            oooO0oO = oooO0oO3;
                        }
                        return obj3;
                    }
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                } catch (Throwable th) {
                    th = th;
                    oooO0oO2 = oooO0oO3;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Wja3o2vx62.DxDJysLV5r(oooO0oO2, th);
                        throw th2;
                    }
                }
            } else if (i2 == 2) {
                obj3 = channelsKt__DeprecatedKt$single$1.L$1;
                oooO0oO = (C8525OooO0oO) channelsKt__DeprecatedKt$single$1.L$0;
                try {
                    Wja3o2vx62.Wja3o2vx62(obj2);
                } catch (Throwable th3) {
                    th = th3;
                    oooO0oO2 = oooO0oO;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (!((Boolean) obj2).booleanValue()) {
                oooO0oO.Wja3o2vx62((CancellationException) null);
                return obj3;
            }
            throw new IllegalArgumentException("ReceiveChannel has more than one element.");
        }
        Wja3o2vx62.Wja3o2vx62(obj2);
        try {
            throw null;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
