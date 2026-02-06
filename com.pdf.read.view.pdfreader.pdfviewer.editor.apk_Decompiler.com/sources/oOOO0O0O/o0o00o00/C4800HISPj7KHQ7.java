package oOOO0O0O.o0o00o00;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigAutoFetch;

/* renamed from: oOOO0O0O.o0o00o00.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4800HISPj7KHQ7 implements Continuation {
    public final /* synthetic */ Task o0000OO;
    public final /* synthetic */ ConfigAutoFetch o0000OO0;
    public final /* synthetic */ Task o0000OOO;
    public final /* synthetic */ long o0000OOo;
    public final /* synthetic */ int o0000Oo0;

    public /* synthetic */ C4800HISPj7KHQ7(ConfigAutoFetch configAutoFetch, Task task, Task task2, long j, int i) {
        this.o0000OO0 = configAutoFetch;
        this.o0000OO = task;
        this.o0000OOO = task2;
        this.o0000OOo = j;
        this.o0000Oo0 = i;
    }

    public final Object then(Task task) {
        return this.o0000OO0.lambda$fetchLatestConfig$0(this.o0000OO, this.o0000OOO, this.o0000OOo, this.o0000Oo0, task);
    }
}
