package oOOO0O0O.o0o00Ooo;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: oOOO0O0O.o0o00Ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4796HISPj7KHQ7 implements Continuation, SuccessContinuation {
    public final /* synthetic */ FirebaseRemoteConfig o0000OO0;

    public /* synthetic */ C4796HISPj7KHQ7(FirebaseRemoteConfig firebaseRemoteConfig) {
        this.o0000OO0 = firebaseRemoteConfig;
    }

    public Task then(Object obj) {
        return this.o0000OO0.lambda$fetchAndActivate$1((Void) obj);
    }

    public Object then(Task task) {
        return Boolean.valueOf(this.o0000OO0.processActivatePutTask(task));
    }
}
