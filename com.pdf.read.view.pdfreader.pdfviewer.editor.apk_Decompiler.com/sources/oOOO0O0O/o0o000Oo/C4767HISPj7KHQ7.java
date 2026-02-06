package oOOO0O0O.o0o000Oo;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import java.util.concurrent.Callable;

/* renamed from: oOOO0O0O.o0o000Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4767HISPj7KHQ7 implements Continuation {
    public final /* synthetic */ Callable o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4767HISPj7KHQ7(Callable callable, int i) {
        this.o0000OO0 = i;
        this.o0000OO = callable;
    }

    public final Object then(Task task) {
        switch (this.o0000OO0) {
            case 0:
                return Tasks.forResult(this.o0000OO.call());
            case 1:
                return CrashlyticsWorker.lambda$submitTask$2(this.o0000OO, task);
            case 2:
                return CrashlyticsWorker.lambda$submitTask$3(this.o0000OO, task);
            default:
                return CrashlyticsWorker.lambda$submitTaskOnSuccess$4(this.o0000OO, task);
        }
    }
}
