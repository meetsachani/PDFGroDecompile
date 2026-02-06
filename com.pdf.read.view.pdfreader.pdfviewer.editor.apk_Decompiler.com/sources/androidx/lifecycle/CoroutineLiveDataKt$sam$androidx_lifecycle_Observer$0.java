package androidx.lifecycle;

import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8250OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 implements Observer, C8250OooO00o {
    private final /* synthetic */ Function1 function;

    public CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "function");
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
