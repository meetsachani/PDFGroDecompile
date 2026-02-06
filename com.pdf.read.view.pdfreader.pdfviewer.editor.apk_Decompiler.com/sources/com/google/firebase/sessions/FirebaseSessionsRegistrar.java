package com.google.firebase.sessions;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import java.util.List;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.o0o000.C4759Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

@Keep
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    @NotNull
    private static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    @NotNull
    @Deprecated
    public static final String TAG = "FirebaseSessions";
    /* access modifiers changed from: private */
    @NotNull
    public static final Qualified<Context> appContext;
    /* access modifiers changed from: private */
    @NotNull
    public static final Qualified<eyd3OXAZgV> backgroundDispatcher;
    /* access modifiers changed from: private */
    @NotNull
    public static final Qualified<eyd3OXAZgV> blockingDispatcher;
    /* access modifiers changed from: private */
    @NotNull
    public static final Qualified<FirebaseApp> firebaseApp;
    /* access modifiers changed from: private */
    @NotNull
    public static final Qualified<FirebaseInstallationsApi> firebaseInstallationsApi;
    /* access modifiers changed from: private */
    @NotNull
    public static final Qualified<FirebaseSessionsComponent> firebaseSessionsComponent;
    /* access modifiers changed from: private */
    @NotNull
    public static final Qualified<C4044OyIbF7L6XB> transportFactory;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Qualified<Context> getAppContext() {
            return FirebaseSessionsRegistrar.appContext;
        }

        @NotNull
        public final Qualified<eyd3OXAZgV> getBackgroundDispatcher() {
            return FirebaseSessionsRegistrar.backgroundDispatcher;
        }

        @NotNull
        public final Qualified<eyd3OXAZgV> getBlockingDispatcher() {
            return FirebaseSessionsRegistrar.blockingDispatcher;
        }

        @NotNull
        public final Qualified<FirebaseApp> getFirebaseApp() {
            return FirebaseSessionsRegistrar.firebaseApp;
        }

        @NotNull
        public final Qualified<FirebaseInstallationsApi> getFirebaseInstallationsApi() {
            return FirebaseSessionsRegistrar.firebaseInstallationsApi;
        }

        @NotNull
        public final Qualified<FirebaseSessionsComponent> getFirebaseSessionsComponent() {
            return FirebaseSessionsRegistrar.firebaseSessionsComponent;
        }

        @NotNull
        public final Qualified<C4044OyIbF7L6XB> getTransportFactory() {
            return FirebaseSessionsRegistrar.transportFactory;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    static {
        Qualified<Context> unqualified = Qualified.unqualified(Context.class);
        C8255OooO0o0.OooOO0o(unqualified, "unqualified(Context::class.java)");
        appContext = unqualified;
        Qualified<FirebaseApp> unqualified2 = Qualified.unqualified(FirebaseApp.class);
        C8255OooO0o0.OooOO0o(unqualified2, "unqualified(FirebaseApp::class.java)");
        firebaseApp = unqualified2;
        Qualified<FirebaseInstallationsApi> unqualified3 = Qualified.unqualified(FirebaseInstallationsApi.class);
        C8255OooO0o0.OooOO0o(unqualified3, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = unqualified3;
        Class<eyd3OXAZgV> cls = eyd3OXAZgV.class;
        Qualified<eyd3OXAZgV> qualified = Qualified.qualified(Background.class, cls);
        C8255OooO0o0.OooOO0o(qualified, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = qualified;
        Qualified<eyd3OXAZgV> qualified2 = Qualified.qualified(Blocking.class, cls);
        C8255OooO0o0.OooOO0o(qualified2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = qualified2;
        Qualified<C4044OyIbF7L6XB> unqualified4 = Qualified.unqualified(C4044OyIbF7L6XB.class);
        C8255OooO0o0.OooOO0o(unqualified4, "unqualified(TransportFactory::class.java)");
        transportFactory = unqualified4;
        Qualified<FirebaseSessionsComponent> unqualified5 = Qualified.unqualified(FirebaseSessionsComponent.class);
        C8255OooO0o0.OooOO0o(unqualified5, "unqualified(FirebaseSessionsComponent::class.java)");
        firebaseSessionsComponent = unqualified5;
        try {
            Companion.AnonymousClass1.INSTANCE.getClass();
        } catch (NoClassDefFoundError unused) {
            Log.w(TAG, "Your app is experiencing a known issue in the Android Gradle plugin, see https://issuetracker.google.com/328687152\n\nIt affects Java-only apps using AGP version 8.3.2 and under. To avoid the issue, either:\n\n1. Upgrade Android Gradle plugin to 8.4.0+\n   Follow the guide at https://developer.android.com/build/agp-upgrade-assistant\n\n2. Or, add the Kotlin plugin to your app\n   Follow the guide at https://developer.android.com/kotlin/add-kotlin\n\n3. Or, do the technical workaround described in https://issuetracker.google.com/issues/328687152#comment3");
        }
    }

    /* access modifiers changed from: private */
    public static final FirebaseSessions getComponents$lambda$0(ComponentContainer componentContainer) {
        return ((FirebaseSessionsComponent) componentContainer.get(firebaseSessionsComponent)).getFirebaseSessions();
    }

    /* access modifiers changed from: private */
    public static final FirebaseSessionsComponent getComponents$lambda$1(ComponentContainer componentContainer) {
        FirebaseSessionsComponent.Builder builder = DaggerFirebaseSessionsComponent.builder();
        Object obj = componentContainer.get(appContext);
        C8255OooO0o0.OooOO0o(obj, "container[appContext]");
        FirebaseSessionsComponent.Builder appContext2 = builder.appContext((Context) obj);
        Object obj2 = componentContainer.get(backgroundDispatcher);
        C8255OooO0o0.OooOO0o(obj2, "container[backgroundDispatcher]");
        FirebaseSessionsComponent.Builder backgroundDispatcher2 = appContext2.backgroundDispatcher((C9869SJowARcXwM) obj2);
        Object obj3 = componentContainer.get(blockingDispatcher);
        C8255OooO0o0.OooOO0o(obj3, "container[blockingDispatcher]");
        FirebaseSessionsComponent.Builder blockingDispatcher2 = backgroundDispatcher2.blockingDispatcher((C9869SJowARcXwM) obj3);
        Object obj4 = componentContainer.get(firebaseApp);
        C8255OooO0o0.OooOO0o(obj4, "container[firebaseApp]");
        FirebaseSessionsComponent.Builder firebaseApp2 = blockingDispatcher2.firebaseApp((FirebaseApp) obj4);
        Object obj5 = componentContainer.get(firebaseInstallationsApi);
        C8255OooO0o0.OooOO0o(obj5, "container[firebaseInstallationsApi]");
        FirebaseSessionsComponent.Builder firebaseInstallationsApi2 = firebaseApp2.firebaseInstallationsApi((FirebaseInstallationsApi) obj5);
        Provider<C4044OyIbF7L6XB> provider = componentContainer.getProvider(transportFactory);
        C8255OooO0o0.OooOO0o(provider, "container.getProvider(transportFactory)");
        return firebaseInstallationsApi2.transportFactoryProvider(provider).build();
    }

    @NotNull
    public List<Component<? extends Object>> getComponents() {
        return OooOO0O.o00Ooo(Component.builder(FirebaseSessions.class).name(LIBRARY_NAME).add(Dependency.required((Qualified<?>) firebaseSessionsComponent)).factory(new C4759Wja3o2vx62(9)).eagerInDefaultApp().build(), Component.builder(FirebaseSessionsComponent.class).name("fire-sessions-component").add(Dependency.required((Qualified<?>) appContext)).add(Dependency.required((Qualified<?>) backgroundDispatcher)).add(Dependency.required((Qualified<?>) blockingDispatcher)).add(Dependency.required((Qualified<?>) firebaseApp)).add(Dependency.required((Qualified<?>) firebaseInstallationsApi)).add(Dependency.requiredProvider((Qualified<?>) transportFactory)).factory(new C4759Wja3o2vx62(10)).build(), LibraryVersionComponent.create(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
