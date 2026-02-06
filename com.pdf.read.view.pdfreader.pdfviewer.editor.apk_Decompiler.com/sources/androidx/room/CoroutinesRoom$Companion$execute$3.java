package androidx.room;

import android.os.CancellationSignal;
import java.util.concurrent.Callable;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.C2493Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.CoroutinesRoom$Companion", f = "CoroutinesRoom.android.kt", l = {64, 94}, m = "execute")
final class CoroutinesRoom$Companion$execute$3<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutinesRoom$Companion$execute$3(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super CoroutinesRoom$Companion$execute$3> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutinesRoom$Companion$execute$3 coroutinesRoom$Companion$execute$3;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        hISPj7KHQ7.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            coroutinesRoom$Companion$execute$3 = this;
        } else {
            coroutinesRoom$Companion$execute$3 = new CoroutinesRoom$Companion$execute$3(hISPj7KHQ7, this);
        }
        Object obj2 = coroutinesRoom$Companion$execute$3.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = coroutinesRoom$Companion$execute$3.label;
        if (i2 != 0) {
            if (i2 == 1) {
                Callable callable = (Callable) coroutinesRoom$Companion$execute$3.L$2;
                CancellationSignal cancellationSignal = (CancellationSignal) coroutinesRoom$Companion$execute$3.L$1;
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) coroutinesRoom$Companion$execute$3.L$0;
                Wja3o2vx62.Wja3o2vx62(obj2);
                C9869SJowARcXwM sJowARcXwM = (C9869SJowARcXwM) obj2;
                coroutinesRoom$Companion$execute$3.L$0 = bsUTWEAMAI;
                coroutinesRoom$Companion$execute$3.L$1 = cancellationSignal;
                coroutinesRoom$Companion$execute$3.L$2 = callable;
                coroutinesRoom$Companion$execute$3.L$3 = sJowARcXwM;
                coroutinesRoom$Companion$execute$3.label = 2;
                C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(coroutinesRoom$Companion$execute$3));
                oooO0O0.OooOO0();
                oooO0O0.cWbN6pumKk(new C2493Wja3o2vx62(cancellationSignal, HISPj7KHQ7.SJowARcXwM(bsUTWEAMAI.OooO0Oo(), sJowARcXwM, (CoroutineStart) null, new CoroutinesRoom$Companion$execute$4$job$1(callable, oooO0O0, (C9872eyd3OXAZgV<? super CoroutinesRoom$Companion$execute$4$job$1>) null), 2)));
                obj2 = oooO0O0.OooO();
                if (obj2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i2 == 2) {
                C9869SJowARcXwM sJowARcXwM2 = (C9869SJowARcXwM) coroutinesRoom$Companion$execute$3.L$3;
                Callable callable2 = (Callable) coroutinesRoom$Companion$execute$3.L$2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) coroutinesRoom$Companion$execute$3.L$1;
                BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) coroutinesRoom$Companion$execute$3.L$0;
                Wja3o2vx62.Wja3o2vx62(obj2);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj2;
        }
        Wja3o2vx62.Wja3o2vx62(obj2);
        throw null;
    }
}
