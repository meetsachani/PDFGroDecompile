package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.DoubleCheck;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.InstanceFactory;
import com.google.firebase.sessions.dagger.internal.Preconditions;
import com.google.firebase.sessions.settings.SessionsSettings;
import com.google.firebase.sessions.settings.SessionsSettings_Factory;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

@DaggerGenerated
public final class DaggerFirebaseSessionsComponent {

    public static final class Builder implements FirebaseSessionsComponent.Builder {
        private Context appContext;
        private C9869SJowARcXwM backgroundDispatcher;
        private C9869SJowARcXwM blockingDispatcher;
        private FirebaseApp firebaseApp;
        private FirebaseInstallationsApi firebaseInstallationsApi;
        private Provider<C4044OyIbF7L6XB> transportFactoryProvider;

        private Builder() {
        }

        public FirebaseSessionsComponent build() {
            Preconditions.checkBuilderRequirement(this.appContext, Context.class);
            Class<C9869SJowARcXwM> cls = C9869SJowARcXwM.class;
            Preconditions.checkBuilderRequirement(this.backgroundDispatcher, cls);
            Preconditions.checkBuilderRequirement(this.blockingDispatcher, cls);
            Preconditions.checkBuilderRequirement(this.firebaseApp, FirebaseApp.class);
            Preconditions.checkBuilderRequirement(this.firebaseInstallationsApi, FirebaseInstallationsApi.class);
            Preconditions.checkBuilderRequirement(this.transportFactoryProvider, Provider.class);
            return new FirebaseSessionsComponentImpl(this.appContext, this.backgroundDispatcher, this.blockingDispatcher, this.firebaseApp, this.firebaseInstallationsApi, this.transportFactoryProvider);
        }

        public Builder appContext(Context context) {
            this.appContext = (Context) Preconditions.checkNotNull(context);
            return this;
        }

        public Builder backgroundDispatcher(C9869SJowARcXwM sJowARcXwM) {
            this.backgroundDispatcher = (C9869SJowARcXwM) Preconditions.checkNotNull(sJowARcXwM);
            return this;
        }

        public Builder blockingDispatcher(C9869SJowARcXwM sJowARcXwM) {
            this.blockingDispatcher = (C9869SJowARcXwM) Preconditions.checkNotNull(sJowARcXwM);
            return this;
        }

        public Builder firebaseApp(FirebaseApp firebaseApp2) {
            this.firebaseApp = (FirebaseApp) Preconditions.checkNotNull(firebaseApp2);
            return this;
        }

        public Builder firebaseInstallationsApi(FirebaseInstallationsApi firebaseInstallationsApi2) {
            this.firebaseInstallationsApi = (FirebaseInstallationsApi) Preconditions.checkNotNull(firebaseInstallationsApi2);
            return this;
        }

        /* JADX WARNING: type inference failed for: r1v0, types: [com.google.firebase.inject.Provider<oOOO0O0O.o0OOOo.OyIbF7L6XB>, java.lang.Object] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.google.firebase.sessions.DaggerFirebaseSessionsComponent.Builder transportFactoryProvider(com.google.firebase.inject.Provider<oOOO0O0O.o0OOOo.C4044OyIbF7L6XB> r1) {
            /*
                r0 = this;
                java.lang.Object r1 = com.google.firebase.sessions.dagger.internal.Preconditions.checkNotNull(r1)
                com.google.firebase.inject.Provider r1 = (com.google.firebase.inject.Provider) r1
                r0.transportFactoryProvider = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.DaggerFirebaseSessionsComponent.Builder.transportFactoryProvider(com.google.firebase.inject.Provider):com.google.firebase.sessions.DaggerFirebaseSessionsComponent$Builder");
        }
    }

    public static final class FirebaseSessionsComponentImpl implements FirebaseSessionsComponent {
        private C8196HISPj7KHQ7 appContextProvider;
        private C8196HISPj7KHQ7 backgroundDispatcherProvider;
        private C8196HISPj7KHQ7 blockingDispatcherProvider;
        private C8196HISPj7KHQ7 eventGDTLoggerProvider;
        private C8196HISPj7KHQ7 firebaseAppProvider;
        private C8196HISPj7KHQ7 firebaseInstallationsApiProvider;
        private final FirebaseSessionsComponentImpl firebaseSessionsComponentImpl;
        private C8196HISPj7KHQ7 firebaseSessionsProvider;
        private C8196HISPj7KHQ7 sessionDatastoreImplProvider;
        private C8196HISPj7KHQ7 sessionFirelogPublisherImplProvider;
        private C8196HISPj7KHQ7 sessionGeneratorProvider;
        private C8196HISPj7KHQ7 sessionLifecycleServiceBinderImplProvider;
        private C8196HISPj7KHQ7 sessionsSettingsProvider;
        private C8196HISPj7KHQ7 transportFactoryProvider;

        private void initialize(Context context, C9869SJowARcXwM sJowARcXwM, C9869SJowARcXwM sJowARcXwM2, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, Provider<C4044OyIbF7L6XB> provider) {
            this.firebaseAppProvider = InstanceFactory.create(firebaseApp);
            this.blockingDispatcherProvider = InstanceFactory.create(sJowARcXwM2);
            this.backgroundDispatcherProvider = InstanceFactory.create(sJowARcXwM);
            Factory create = InstanceFactory.create(firebaseInstallationsApi);
            this.firebaseInstallationsApiProvider = create;
            this.sessionsSettingsProvider = DoubleCheck.provider(SessionsSettings_Factory.create(this.firebaseAppProvider, this.blockingDispatcherProvider, this.backgroundDispatcherProvider, create));
            Factory create2 = InstanceFactory.create(context);
            this.appContextProvider = create2;
            C8196HISPj7KHQ7 provider2 = DoubleCheck.provider(SessionLifecycleServiceBinderImpl_Factory.create(create2));
            this.sessionLifecycleServiceBinderImplProvider = provider2;
            this.firebaseSessionsProvider = DoubleCheck.provider(FirebaseSessions_Factory.create(this.firebaseAppProvider, this.sessionsSettingsProvider, this.backgroundDispatcherProvider, provider2));
            this.sessionDatastoreImplProvider = DoubleCheck.provider(SessionDatastoreImpl_Factory.create(this.appContextProvider, this.backgroundDispatcherProvider));
            Factory<C4044OyIbF7L6XB> create3 = InstanceFactory.create(provider);
            this.transportFactoryProvider = create3;
            C8196HISPj7KHQ7 provider3 = DoubleCheck.provider(EventGDTLogger_Factory.create(create3));
            this.eventGDTLoggerProvider = provider3;
            this.sessionFirelogPublisherImplProvider = DoubleCheck.provider(SessionFirelogPublisherImpl_Factory.create(this.firebaseAppProvider, this.firebaseInstallationsApiProvider, this.sessionsSettingsProvider, provider3, this.backgroundDispatcherProvider));
            this.sessionGeneratorProvider = DoubleCheck.provider(FirebaseSessionsComponent_MainModule_Companion_SessionGeneratorFactory.create());
        }

        public FirebaseSessions getFirebaseSessions() {
            return (FirebaseSessions) this.firebaseSessionsProvider.get();
        }

        public SessionDatastore getSessionDatastore() {
            return (SessionDatastore) this.sessionDatastoreImplProvider.get();
        }

        public SessionFirelogPublisher getSessionFirelogPublisher() {
            return (SessionFirelogPublisher) this.sessionFirelogPublisherImplProvider.get();
        }

        public SessionGenerator getSessionGenerator() {
            return (SessionGenerator) this.sessionGeneratorProvider.get();
        }

        public SessionsSettings getSessionsSettings() {
            return (SessionsSettings) this.sessionsSettingsProvider.get();
        }

        private FirebaseSessionsComponentImpl(Context context, C9869SJowARcXwM sJowARcXwM, C9869SJowARcXwM sJowARcXwM2, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, Provider<C4044OyIbF7L6XB> provider) {
            this.firebaseSessionsComponentImpl = this;
            initialize(context, sJowARcXwM, sJowARcXwM2, firebaseApp, firebaseInstallationsApi, provider);
        }
    }

    private DaggerFirebaseSessionsComponent() {
    }

    public static FirebaseSessionsComponent.Builder builder() {
        return new Builder();
    }
}
