package androidx.room;

import java.util.Arrays;
import java.util.Set;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.OooOO0;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", f = "MultiInstanceInvalidationClient.android.kt", l = {87}, m = "invokeSuspend")
final class MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String[] $tables;
    Object L$0;
    int label;
    final /* synthetic */ OooOO0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1(String[] strArr, OooOO0 oooOO0, C9872eyd3OXAZgV<? super MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$tables = strArr;
        this.this$0 = oooOO0;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1(this.$tables, this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        Set set;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            String[] strArr = this.$tables;
            Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
            C8255OooO0o0.OooOOO0(copyOf, "elements");
            Set o00000O0 = C8179OooO0oO.o00000O0(copyOf);
            C8487OoooO eyd3OXAZgV = this.this$0.invalidatedTables;
            this.L$0 = o00000O0;
            this.label = 1;
            if (eyd3OXAZgV.emit(o00000O0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            set = o00000O0;
        } else if (i == 1) {
            set = (Set) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.SJowARcXwM().OooO0o0(set);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
