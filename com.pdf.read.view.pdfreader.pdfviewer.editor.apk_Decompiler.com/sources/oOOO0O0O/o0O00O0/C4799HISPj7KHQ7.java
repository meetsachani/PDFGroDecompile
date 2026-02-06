package oOOO0O0O.o0o00o0;

import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

/* renamed from: oOOO0O0O.o0o00o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4799HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ RolloutsStateSubscriber o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ RolloutsState o0000OOO;

    public /* synthetic */ C4799HISPj7KHQ7(RolloutsStateSubscriber rolloutsStateSubscriber, RolloutsState rolloutsState, int i) {
        this.o0000OO0 = i;
        this.o0000OO = rolloutsStateSubscriber;
        this.o0000OOO = rolloutsState;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.onRolloutsStateChanged(this.o0000OOO);
                return;
            default:
                this.o0000OO.onRolloutsStateChanged(this.o0000OOO);
                return;
        }
    }
}
