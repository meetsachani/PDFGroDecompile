package com.google.firebase.sessions.settings;

import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Blocking", "com.google.firebase.annotations.concurrent.Background"})
public final class SessionsSettings_Factory implements Factory<SessionsSettings> {
    private final C8196HISPj7KHQ7 backgroundDispatcherProvider;
    private final C8196HISPj7KHQ7 blockingDispatcherProvider;
    private final C8196HISPj7KHQ7 firebaseAppProvider;
    private final C8196HISPj7KHQ7 firebaseInstallationsApiProvider;

    public SessionsSettings_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74) {
        this.firebaseAppProvider = hISPj7KHQ7;
        this.blockingDispatcherProvider = hISPj7KHQ72;
        this.backgroundDispatcherProvider = hISPj7KHQ73;
        this.firebaseInstallationsApiProvider = hISPj7KHQ74;
    }

    public static SessionsSettings_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74) {
        return new SessionsSettings_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73, hISPj7KHQ74);
    }

    public static SessionsSettings newInstance(FirebaseApp firebaseApp, C9869SJowARcXwM sJowARcXwM, C9869SJowARcXwM sJowARcXwM2, FirebaseInstallationsApi firebaseInstallationsApi) {
        return new SessionsSettings(firebaseApp, sJowARcXwM, sJowARcXwM2, firebaseInstallationsApi);
    }

    public SessionsSettings get() {
        return newInstance((FirebaseApp) this.firebaseAppProvider.get(), (C9869SJowARcXwM) this.blockingDispatcherProvider.get(), (C9869SJowARcXwM) this.backgroundDispatcherProvider.get(), (FirebaseInstallationsApi) this.firebaseInstallationsApiProvider.get());
    }
}
