package oOOO0O0O.o00ooOO;

import com.applovin.impl.g4;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* renamed from: oOOO0O0O.o00ooOO.OooO0O0  reason: case insensitive filesystem */
public final /* synthetic */ class C3379OooO0O0 implements g4.b, Continuation {
    public final /* synthetic */ Runnable o0000OO0;

    public /* synthetic */ C3379OooO0O0(Runnable runnable) {
        this.o0000OO0 = runnable;
    }

    public void a(boolean z, Object obj, Object obj2) {
        g4.a(this.o0000OO0, z, obj, obj2);
    }

    public Object then(Task task) {
        return this.o0000OO0.run();
    }
}
