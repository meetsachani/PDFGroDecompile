package com.google.firebase.sessions;

import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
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
public final class SessionFirelogPublisherImpl_Factory implements Factory<SessionFirelogPublisherImpl> {
    private final C8196HISPj7KHQ7 backgroundDispatcherProvider;
    private final C8196HISPj7KHQ7 eventGDTLoggerProvider;
    private final C8196HISPj7KHQ7 firebaseAppProvider;
    private final C8196HISPj7KHQ7 firebaseInstallationsProvider;
    private final C8196HISPj7KHQ7 sessionSettingsProvider;

    public SessionFirelogPublisherImpl_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75) {
        this.firebaseAppProvider = hISPj7KHQ7;
        this.firebaseInstallationsProvider = hISPj7KHQ72;
        this.sessionSettingsProvider = hISPj7KHQ73;
        this.eventGDTLoggerProvider = hISPj7KHQ74;
        this.backgroundDispatcherProvider = hISPj7KHQ75;
    }

    public static SessionFirelogPublisherImpl_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75) {
        return new SessionFirelogPublisherImpl_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73, hISPj7KHQ74, hISPj7KHQ75);
    }

    public static SessionFirelogPublisherImpl newInstance(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, SessionsSettings sessionsSettings, EventGDTLoggerInterface eventGDTLoggerInterface, C9869SJowARcXwM sJowARcXwM) {
        return new SessionFirelogPublisherImpl(firebaseApp, firebaseInstallationsApi, sessionsSettings, eventGDTLoggerInterface, sJowARcXwM);
    }

    public SessionFirelogPublisherImpl get() {
        return newInstance((FirebaseApp) this.firebaseAppProvider.get(), (FirebaseInstallationsApi) this.firebaseInstallationsProvider.get(), (SessionsSettings) this.sessionSettingsProvider.get(), (EventGDTLoggerInterface) this.eventGDTLoggerProvider.get(), (C9869SJowARcXwM) this.backgroundDispatcherProvider.get());
    }
}
