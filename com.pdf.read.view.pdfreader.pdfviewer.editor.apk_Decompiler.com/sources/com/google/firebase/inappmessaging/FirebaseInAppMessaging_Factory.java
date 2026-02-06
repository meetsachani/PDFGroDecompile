package com.google.firebase.inappmessaging;

import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import com.google.firebase.inappmessaging.internal.DataCollectionHelper;
import com.google.firebase.inappmessaging.internal.DeveloperListenerManager;
import com.google.firebase.inappmessaging.internal.DisplayCallbacksFactory;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import com.google.firebase.inappmessaging.internal.ProgramaticContextualTriggers;
import com.google.firebase.installations.FirebaseInstallationsApi;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata({"com.google.firebase.inappmessaging.internal.injection.qualifiers.ProgrammaticTrigger", "com.google.firebase.annotations.concurrent.Lightweight"})
@ScopeMetadata("com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope")
public final class FirebaseInAppMessaging_Factory implements Factory<FirebaseInAppMessaging> {
    private final C8196HISPj7KHQ7 dataCollectionHelperProvider;
    private final C8196HISPj7KHQ7 developerListenerManagerProvider;
    private final C8196HISPj7KHQ7 displayCallbacksFactoryProvider;
    private final C8196HISPj7KHQ7 firebaseInstallationsProvider;
    private final C8196HISPj7KHQ7 inAppMessageStreamManagerProvider;
    private final C8196HISPj7KHQ7 lightWeightExecutorProvider;
    private final C8196HISPj7KHQ7 programaticContextualTriggersProvider;

    public FirebaseInAppMessaging_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C8196HISPj7KHQ7 hISPj7KHQ76, C8196HISPj7KHQ7 hISPj7KHQ77) {
        this.inAppMessageStreamManagerProvider = hISPj7KHQ7;
        this.programaticContextualTriggersProvider = hISPj7KHQ72;
        this.dataCollectionHelperProvider = hISPj7KHQ73;
        this.firebaseInstallationsProvider = hISPj7KHQ74;
        this.displayCallbacksFactoryProvider = hISPj7KHQ75;
        this.developerListenerManagerProvider = hISPj7KHQ76;
        this.lightWeightExecutorProvider = hISPj7KHQ77;
    }

    public static FirebaseInAppMessaging_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C8196HISPj7KHQ7 hISPj7KHQ76, C8196HISPj7KHQ7 hISPj7KHQ77) {
        return new FirebaseInAppMessaging_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73, hISPj7KHQ74, hISPj7KHQ75, hISPj7KHQ76, hISPj7KHQ77);
    }

    public static FirebaseInAppMessaging newInstance(InAppMessageStreamManager inAppMessageStreamManager, ProgramaticContextualTriggers programaticContextualTriggers, DataCollectionHelper dataCollectionHelper, FirebaseInstallationsApi firebaseInstallationsApi, DisplayCallbacksFactory displayCallbacksFactory, DeveloperListenerManager developerListenerManager, Executor executor) {
        return new FirebaseInAppMessaging(inAppMessageStreamManager, programaticContextualTriggers, dataCollectionHelper, firebaseInstallationsApi, displayCallbacksFactory, developerListenerManager, executor);
    }

    public FirebaseInAppMessaging get() {
        return newInstance((InAppMessageStreamManager) this.inAppMessageStreamManagerProvider.get(), (ProgramaticContextualTriggers) this.programaticContextualTriggersProvider.get(), (DataCollectionHelper) this.dataCollectionHelperProvider.get(), (FirebaseInstallationsApi) this.firebaseInstallationsProvider.get(), (DisplayCallbacksFactory) this.displayCallbacksFactoryProvider.get(), (DeveloperListenerManager) this.developerListenerManagerProvider.get(), (Executor) this.lightWeightExecutorProvider.get());
    }
}
