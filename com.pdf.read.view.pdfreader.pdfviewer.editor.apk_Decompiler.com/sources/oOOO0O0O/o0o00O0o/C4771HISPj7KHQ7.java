package oOOO0O0O.o0o00O0o;

import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import java.util.concurrent.Callable;

/* renamed from: oOOO0O0O.o0o00O0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4771HISPj7KHQ7 implements Callable {
    public final /* synthetic */ DefaultHeartBeatController o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4771HISPj7KHQ7(DefaultHeartBeatController defaultHeartBeatController, int i) {
        this.o0000OO0 = i;
        this.o0000OO = defaultHeartBeatController;
    }

    public final Object call() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.lambda$getHeartBeatsHeader$1();
            default:
                return this.o0000OO.lambda$registerHeartBeat$0();
        }
    }
}
