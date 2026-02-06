package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk {
    private final Function2<Object, Object, Object> mergePolicy;
    private final String name;

    public cWbN6pumKk(String str, Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "mergePolicy");
        this.name = str;
        this.mergePolicy = function2;
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }

    public final Object Wja3o2vx62(Object obj, Object obj2) {
        return this.mergePolicy.invoke(obj, obj2);
    }

    public final void eyd3OXAZgV(C1295OooO0Oo oooO0Oo, KProperty kProperty, Object obj) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "thisRef");
        C8255OooO0o0.OooOOO0(kProperty, "property");
        ((oOOO0O0O.o0000o0.cWbN6pumKk) oooO0Oo).OooO0Oo(this, obj);
    }

    public final String toString() {
        return "SemanticsPropertyKey: " + this.name;
    }

    public /* synthetic */ cWbN6pumKk(String str) {
        this(str, SemanticsPropertyKey$1.INSTANCE);
    }
}
