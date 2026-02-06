package oOOO0O0O.o0o00Oo;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;

/* renamed from: oOOO0O0O.o0o00Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4790HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ FirebaseMessaging o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ TaskCompletionSource o0000OOO;

    public /* synthetic */ C4790HISPj7KHQ7(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource, int i) {
        this.o0000OO0 = i;
        this.o0000OO = firebaseMessaging;
        this.o0000OOO = taskCompletionSource;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$deleteToken$9(this.o0000OOO);
                return;
            case 1:
                this.o0000OO.lambda$getToken$7(this.o0000OOO);
                return;
            default:
                this.o0000OO.lambda$deleteToken$8(this.o0000OOO);
                return;
        }
    }
}
