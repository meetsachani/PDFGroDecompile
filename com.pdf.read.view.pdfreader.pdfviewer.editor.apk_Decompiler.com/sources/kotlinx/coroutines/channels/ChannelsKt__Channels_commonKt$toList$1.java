package kotlinx.coroutines.channels;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oO0oOooo.C8531Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", f = "Channels.common.kt", l = {112}, m = "toList")
final class ChannelsKt__Channels_commonKt$toList$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__Channels_commonKt$toList$1(C9872eyd3OXAZgV<? super ChannelsKt__Channels_commonKt$toList$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        C8525OooO0oO oooO0oO = null;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8368OooOo0o.OooOo0o();
            try {
                throw null;
            } catch (Throwable th) {
                th = th;
            }
        } else if (i == 1) {
            C8531Wja3o2vx62 wja3o2vx62 = (C8531Wja3o2vx62) this.L$3;
            C8525OooO0oO oooO0oO2 = (C8525OooO0oO) this.L$2;
            List list = (List) this.L$1;
            List list2 = (List) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
                while (((Boolean) obj).booleanValue()) {
                    list.add(wja3o2vx62.eyd3OXAZgV());
                    this.L$0 = list2;
                    this.L$1 = list;
                    this.L$2 = oooO0oO2;
                    this.L$3 = wja3o2vx62;
                    this.label = 1;
                    obj = wja3o2vx62.Wja3o2vx62(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                Unit unit = Unit.INSTANCE;
                oooO0oO2.Wja3o2vx62((CancellationException) null);
                C8255OooO0o0.OooOOO0(list2, "builder");
                return ((ListBuilder) list2).build();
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
