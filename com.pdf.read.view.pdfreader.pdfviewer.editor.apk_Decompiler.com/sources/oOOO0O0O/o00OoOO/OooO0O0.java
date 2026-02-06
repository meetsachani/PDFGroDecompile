package oOOO0O0O.o00OOOo;

import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8250OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class OooO0O0 implements Observer, C8250OooO00o {
    private final /* synthetic */ Function1 function;

    public OooO0O0(Function1 function1) {
        this.function = function1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Observer) || !(obj instanceof C8250OooO00o)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(getFunctionDelegate(), ((C8250OooO00o) obj).getFunctionDelegate());
    }

    public final C8217R7N8DF4OVS getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    public final /* synthetic */ void onChanged(Object obj) {
        this.function.invoke(obj);
    }
}
