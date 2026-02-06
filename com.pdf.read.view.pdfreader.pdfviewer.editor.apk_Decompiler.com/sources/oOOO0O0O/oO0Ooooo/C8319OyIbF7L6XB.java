package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOOoo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C8319OyIbF7L6XB implements C8310OooO00o {
    /* access modifiers changed from: private */
    @NotNull
    public final Function0<Object> getInitialValue;
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<Object, Object> getNextValue;

    public C8319OyIbF7L6XB(Function0 function0, Function1 function1) {
        C8255OooO0o0.OooOOO0(function0, "getInitialValue");
        C8255OooO0o0.OooOOO0(function1, "getNextValue");
        this.getInitialValue = function0;
        this.getNextValue = function1;
    }

    public final Iterator iterator() {
        return new C8321SJowARcXwM(this);
    }
}
