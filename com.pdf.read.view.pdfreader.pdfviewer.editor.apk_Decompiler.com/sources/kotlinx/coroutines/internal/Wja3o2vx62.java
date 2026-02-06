package kotlinx.coroutines.internal;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public abstract class Wja3o2vx62 {
    public static final Function1 HISPj7KHQ7(Function1 function1, Object obj, C9869SJowARcXwM sJowARcXwM) {
        return new OnUndeliveredElementKt$bindCancellationFun$1(function1, obj, sJowARcXwM);
    }

    public static final void Wja3o2vx62(Function1 function1, Object obj, C9869SJowARcXwM sJowARcXwM) {
        UndeliveredElementException eyd3OXAZgV = eyd3OXAZgV(function1, obj, (UndeliveredElementException) null);
        if (eyd3OXAZgV != null) {
            C9591OooOO0o.OooOo0o(sJowARcXwM, eyd3OXAZgV);
        }
    }

    public static final UndeliveredElementException eyd3OXAZgV(Function1 function1, Object obj, UndeliveredElementException undeliveredElementException) {
        try {
            function1.invoke(obj);
        } catch (Throwable th) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == th) {
                return new UndeliveredElementException(C0810OooO0o.OooO0O0(obj, "Exception in undelivered element handler for "), th);
            }
            C6887OooO0oo.OooO0O0(undeliveredElementException, th);
        }
        return undeliveredElementException;
    }
}
