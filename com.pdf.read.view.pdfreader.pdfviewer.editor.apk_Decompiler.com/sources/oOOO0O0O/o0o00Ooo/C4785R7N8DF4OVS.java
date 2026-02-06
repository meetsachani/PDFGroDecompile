package oOOO0O0O.o0o00OOO;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.inappmessaging.internal.DisplayCallbacksImpl;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

/* renamed from: oOOO0O0O.o0o00OOO.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C4785R7N8DF4OVS implements C7869cWbN6pumKk, C7867SJowARcXwM {
    public final /* synthetic */ TaskCompletionSource o0000OO0;

    public /* synthetic */ C4785R7N8DF4OVS(TaskCompletionSource taskCompletionSource) {
        this.o0000OO0 = taskCompletionSource;
    }

    public void accept(Object obj) {
        this.o0000OO0.setResult(obj);
    }

    public Object apply(Object obj) {
        return DisplayCallbacksImpl.lambda$maybeToTask$10(this.o0000OO0, (Throwable) obj);
    }
}
