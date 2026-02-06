package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.dagger.Binds;
import com.google.firebase.sessions.dagger.BindsInstance;
import com.google.firebase.sessions.dagger.Component;
import com.google.firebase.sessions.dagger.Module;
import com.google.firebase.sessions.dagger.Provides;
import com.google.firebase.sessions.settings.SessionsSettings;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

@Component(modules = {MainModule.class})
public interface FirebaseSessionsComponent {

    @Component.Builder
    public interface Builder {
        @NotNull
        @BindsInstance
        Builder appContext(@NotNull Context context);

        @NotNull
        @BindsInstance
        Builder backgroundDispatcher(@NotNull @Background C9869SJowARcXwM sJowARcXwM);

        @NotNull
        @BindsInstance
        Builder blockingDispatcher(@NotNull @Blocking C9869SJowARcXwM sJowARcXwM);

        @NotNull
        FirebaseSessionsComponent build();

        @NotNull
        @BindsInstance
        Builder firebaseApp(@NotNull FirebaseApp firebaseApp);

        @NotNull
        @BindsInstance
        Builder firebaseInstallationsApi(@NotNull FirebaseInstallationsApi firebaseInstallationsApi);

        @NotNull
        @BindsInstance
        Builder transportFactoryProvider(@NotNull Provider<C4044OyIbF7L6XB> provider);
    }

    @Module
    public interface MainModule {
        @NotNull
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            @NotNull
            @Provides
            public final SessionGenerator sessionGenerator() {
                return new SessionGenerator(WallClock.INSTANCE, (Function0) null, 2, (C8263OyIbF7L6XB) null);
            }
        }

        @Binds
        @NotNull
        EventGDTLoggerInterface eventGDTLoggerInterface(@NotNull EventGDTLogger eventGDTLogger);

        @Binds
        @NotNull
        SessionDatastore sessionDatastore(@NotNull SessionDatastoreImpl sessionDatastoreImpl);

        @Binds
        @NotNull
        SessionFirelogPublisher sessionFirelogPublisher(@NotNull SessionFirelogPublisherImpl sessionFirelogPublisherImpl);

        @Binds
        @NotNull
        SessionLifecycleServiceBinder sessionLifecycleServiceBinder(@NotNull SessionLifecycleServiceBinderImpl sessionLifecycleServiceBinderImpl);
    }

    @NotNull
    FirebaseSessions getFirebaseSessions();

    @NotNull
    SessionDatastore getSessionDatastore();

    @NotNull
    SessionFirelogPublisher getSessionFirelogPublisher();

    @NotNull
    SessionGenerator getSessionGenerator();

    @NotNull
    SessionsSettings getSessionsSettings();
}
