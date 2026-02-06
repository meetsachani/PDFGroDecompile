package oOOO0O0O.oO0oOoo0;

import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oOoo0.OooOoO  reason: case insensitive filesystem */
public final class C8469OooOoO implements C8510cWbN6pumKk {
    public final /* synthetic */ Ref$ObjectRef o0000OO0;

    public C8469OooOoO(Ref$ObjectRef ref$ObjectRef) {
        this.o0000OO0 = ref$ObjectRef;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        Ref$ObjectRef ref$ObjectRef = this.o0000OO0;
        T t = ref$ObjectRef.element;
        T t2 = C8440Wja3o2vx62.Wja3o2vx62;
        if (t == t2) {
            ref$ObjectRef.element = obj;
            return Unit.INSTANCE;
        }
        ref$ObjectRef.element = t2;
        throw new AbortFlowException(this);
    }
}
