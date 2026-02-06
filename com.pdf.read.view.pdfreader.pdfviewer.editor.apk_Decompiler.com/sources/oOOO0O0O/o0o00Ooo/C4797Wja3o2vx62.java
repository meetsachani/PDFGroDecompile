package oOOO0O0O.o0o00Ooo;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.Callable;

/* renamed from: oOOO0O0O.o0o00Ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C4797Wja3o2vx62 implements Callable {
    public final /* synthetic */ FirebaseRemoteConfig o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4797Wja3o2vx62(FirebaseRemoteConfig firebaseRemoteConfig, int i) {
        this.o0000OO0 = i;
        this.o0000OO = firebaseRemoteConfig;
    }

    public final Object call() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.lambda$reset$6();
            default:
                return this.o0000OO.getInfo();
        }
    }
}
