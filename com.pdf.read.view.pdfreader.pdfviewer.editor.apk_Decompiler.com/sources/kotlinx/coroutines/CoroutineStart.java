package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.enums.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.eyd3OXAZgV;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8367OooOo0O;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public enum CoroutineStart {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    static {
        CoroutineStart[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }

    public final <R, T> void invoke(@NotNull Function2<? super R, ? super C9872eyd3OXAZgV<? super T>, ? extends Object> function2, R r, @NotNull C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        C9869SJowARcXwM context;
        Object eyd3OXAZgV;
        Object obj;
        int i = C8367OooOo0O.HISPj7KHQ7[ordinal()];
        if (i == 1) {
            C8253OooO0Oo.Oooo0O0(function2, r, eyd3oxazgv);
        } else if (i == 2) {
            C8255OooO0o0.OooOOO0(function2, "<this>");
            C8255OooO0o0.OooOOO0(eyd3oxazgv, "completion");
            C8275HISPj7KHQ7.Oooo0o0(C8275HISPj7KHQ7.OooOo00(function2, r, eyd3oxazgv)).resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        } else if (i == 3) {
            C8255OooO0o0.OooOOO0(eyd3oxazgv, "completion");
            try {
                context = eyd3oxazgv.getContext();
                eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV(context, (Object) null);
                if (!(function2 instanceof BaseContinuationImpl)) {
                    obj = C8275HISPj7KHQ7.OoooOOO(function2, r, eyd3oxazgv);
                } else {
                    C8259OooOO0O.OooO0OO(2, function2);
                    obj = function2.invoke(r, eyd3oxazgv);
                }
                eyd3OXAZgV.HISPj7KHQ7(context, eyd3OXAZgV);
                if (obj != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    eyd3oxazgv.resumeWith(Result.m4391constructorimpl(obj));
                }
            } catch (Throwable th) {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
            }
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }
}
