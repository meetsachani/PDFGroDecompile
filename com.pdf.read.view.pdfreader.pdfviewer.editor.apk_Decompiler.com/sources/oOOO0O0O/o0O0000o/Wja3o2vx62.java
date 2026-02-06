package oOOO0O0O.o0o0000o;

import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallations;

public final /* synthetic */ class Wja3o2vx62 implements Provider {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ Wja3o2vx62(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final Object get() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ComponentDiscovery.instantiate((String) this.Wja3o2vx62);
            default:
                return FirebaseInstallations.lambda$new$0((FirebaseApp) this.Wja3o2vx62);
        }
    }
}
