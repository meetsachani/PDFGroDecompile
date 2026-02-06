package oOOO0O0O.o0o000;

import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.inject.Provider;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import java.util.Collections;
import java.util.concurrent.Executors;

/* renamed from: oOOO0O0O.o0o000.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4758HISPj7KHQ7 implements Provider {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C4758HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object get() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ExecutorsRegistrar.scheduled(Executors.newFixedThreadPool(4, ExecutorsRegistrar.factory("Firebase Background", 10, ExecutorsRegistrar.bgPolicy())));
            case 1:
                return ExecutorsRegistrar.scheduled(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.factory("Firebase Lite", 0, ExecutorsRegistrar.litePolicy())));
            case 2:
                return ExecutorsRegistrar.scheduled(Executors.newCachedThreadPool(ExecutorsRegistrar.factory("Firebase Blocking", 11)));
            case 3:
                return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.factory("Firebase Scheduler", 0));
            case 4:
                return Collections.emptySet();
            case 5:
                return FirebaseMessaging.lambda$clearTransportFactoryForTest$12();
            case 6:
                return FirebaseMessaging.lambda$static$0();
            default:
                return RemoteConfigComponent.lambda$getFetchHandler$0();
        }
    }
}
