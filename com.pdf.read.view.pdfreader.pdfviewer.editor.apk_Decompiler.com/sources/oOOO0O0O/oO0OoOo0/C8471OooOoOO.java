package oOOO0O0O.oO0oOoo0;

import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oOoo0.OooOoOO  reason: case insensitive filesystem */
public final class C8471OooOoOO implements C8510cWbN6pumKk {
    public final /* synthetic */ C8365OooOo0 o0000OO;
    public final /* synthetic */ Ref$ObjectRef o0000OO0;
    public final /* synthetic */ C8345OooO o0000OOO;

    public C8471OooOoOO(Ref$ObjectRef ref$ObjectRef, C8365OooOo0 oooOo0, C8345OooO oooO) {
        this.o0000OO0 = ref$ObjectRef;
        this.o0000OO = oooOo0;
        this.o0000OOO = oooO;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        Unit unit;
        Ref$ObjectRef ref$ObjectRef = this.o0000OO0;
        C8491OoooOO0 ooooOO0 = (C8491OoooOO0) ref$ObjectRef.element;
        if (ooooOO0 != null) {
            ((C7031OooOo0o) ooooOO0).OooO0Oo(obj);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            T HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(obj);
            ((C8354OooOO0) this.o0000OOO).OoooOOO(new C8492OoooOOO(HISPj7KHQ7, SJowARcXwM.OooOOOO(this.o0000OO.getCoroutineContext())));
            ref$ObjectRef.element = HISPj7KHQ7;
        }
        return Unit.INSTANCE;
    }
}
