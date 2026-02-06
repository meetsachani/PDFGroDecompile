package oOOO0O0O.o0o00O0o;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;

/* renamed from: oOOO0O0O.o0o00O0o.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C4772Wja3o2vx62 implements ComponentFactory {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Qualified Wja3o2vx62;

    public /* synthetic */ C4772Wja3o2vx62(Qualified qualified, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = qualified;
    }

    public final Object create(ComponentContainer componentContainer) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return DefaultHeartBeatController.lambda$component$3(this.Wja3o2vx62, componentContainer);
            case 1:
                return FirebaseMessagingRegistrar.lambda$getComponents$0(this.Wja3o2vx62, componentContainer);
            default:
                return RemoteConfigRegistrar.lambda$getComponents$0(this.Wja3o2vx62, componentContainer);
        }
    }
}
