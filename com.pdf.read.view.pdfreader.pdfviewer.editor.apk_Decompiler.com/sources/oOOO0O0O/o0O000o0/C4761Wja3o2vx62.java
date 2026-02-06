package oOOO0O0O.o0o000O0;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingRegistrar;
import com.google.firebase.inappmessaging.display.FirebaseInAppMessagingDisplayRegistrar;

/* renamed from: oOOO0O0O.o0o000O0.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C4761Wja3o2vx62 implements ComponentFactory {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ ComponentRegistrar Wja3o2vx62;

    public /* synthetic */ C4761Wja3o2vx62(ComponentRegistrar componentRegistrar, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = componentRegistrar;
    }

    public final Object create(ComponentContainer componentContainer) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ((CrashlyticsRegistrar) this.Wja3o2vx62).buildCrashlytics(componentContainer);
            case 1:
                return ((FirebaseInAppMessagingRegistrar) this.Wja3o2vx62).providesFirebaseInAppMessaging(componentContainer);
            default:
                return ((FirebaseInAppMessagingDisplayRegistrar) this.Wja3o2vx62).buildFirebaseInAppMessagingUI(componentContainer);
        }
    }
}
