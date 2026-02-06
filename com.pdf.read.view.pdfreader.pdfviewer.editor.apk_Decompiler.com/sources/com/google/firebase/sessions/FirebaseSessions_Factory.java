package com.google.firebase.sessions;

import com.google.firebase.FirebaseApp;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import com.google.firebase.sessions.settings.SessionsSettings;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
public final class FirebaseSessions_Factory implements Factory<FirebaseSessions> {
    private final C8196HISPj7KHQ7 backgroundDispatcherProvider;
    private final C8196HISPj7KHQ7 firebaseAppProvider;
    private final C8196HISPj7KHQ7 lifecycleServiceBinderProvider;
    private final C8196HISPj7KHQ7 settingsProvider;

    public FirebaseSessions_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74) {
        this.firebaseAppProvider = hISPj7KHQ7;
        this.settingsProvider = hISPj7KHQ72;
        this.backgroundDispatcherProvider = hISPj7KHQ73;
        this.lifecycleServiceBinderProvider = hISPj7KHQ74;
    }

    public static FirebaseSessions_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74) {
        return new FirebaseSessions_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73, hISPj7KHQ74);
    }

    public static FirebaseSessions newInstance(FirebaseApp firebaseApp, SessionsSettings sessionsSettings, C9869SJowARcXwM sJowARcXwM, SessionLifecycleServiceBinder sessionLifecycleServiceBinder) {
        return new FirebaseSessions(firebaseApp, sessionsSettings, sJowARcXwM, sessionLifecycleServiceBinder);
    }

    public FirebaseSessions get() {
        return newInstance((FirebaseApp) this.firebaseAppProvider.get(), (SessionsSettings) this.settingsProvider.get(), (C9869SJowARcXwM) this.backgroundDispatcherProvider.get(), (SessionLifecycleServiceBinder) this.lifecycleServiceBinderProvider.get());
    }
}
