package oOOO0O0O.o00oOoo0;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* renamed from: oOOO0O0O.o00oOoo0.OooO00o  reason: case insensitive filesystem */
public final /* synthetic */ class C3177OooO00o implements Callable {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ WeakReference o0000OO0;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ String o0000OOo;

    public /* synthetic */ C3177OooO00o(WeakReference weakReference, Context context, int i, String str) {
        this.o0000OO0 = weakReference;
        this.o0000OO = context;
        this.o0000OOO = i;
        this.o0000OOo = str;
    }

    public final Object call() {
        Context context = (Context) this.o0000OO0.get();
        if (context == null) {
            context = this.o0000OO;
        }
        return C3178OooO0O0.SJowARcXwM(context, this.o0000OOO, this.o0000OOo);
    }
}
