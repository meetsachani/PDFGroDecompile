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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {41}, m = "consumeEach")
final class ChannelsKt__DeprecatedKt$consumeEach$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$consumeEach$1(C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$consumeEach$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        int i = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            throw null;
        } else if (i == 1) {
            C8531Wja3o2vx62 wja3o2vx62 = (C8531Wja3o2vx62) this.L$2;
            C8525OooO0oO oooO0oO = (C8525OooO0oO) this.L$1;
            Function1 function1 = (Function1) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
                while (((Boolean) obj).booleanValue()) {
                    function1.invoke(wja3o2vx62.eyd3OXAZgV());
                    this.L$0 = function1;
                    this.L$1 = oooO0oO;
                    this.L$2 = wja3o2vx62;
                    this.label = 1;
                    obj = wja3o2vx62.Wja3o2vx62(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                Unit unit = Unit.INSTANCE;
                oooO0oO.Wja3o2vx62((CancellationException) null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                oooO0oO.Wja3o2vx62((CancellationException) null);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
