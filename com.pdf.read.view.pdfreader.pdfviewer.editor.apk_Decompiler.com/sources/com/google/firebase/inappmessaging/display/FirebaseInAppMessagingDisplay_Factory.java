package com.google.firebase.inappmessaging.display;

import android.app.Application;
import com.google.firebase.inappmessaging.FirebaseInAppMessaging;
import com.google.firebase.inappmessaging.display.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.display.dagger.internal.Factory;
import com.google.firebase.inappmessaging.display.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.display.dagger.internal.ScopeMetadata;
import com.google.firebase.inappmessaging.display.internal.BindingWrapperFactory;
import com.google.firebase.inappmessaging.display.internal.FiamAnimator;
import com.google.firebase.inappmessaging.display.internal.FiamImageLoader;
import com.google.firebase.inappmessaging.display.internal.FiamWindowManager;
import com.google.firebase.inappmessaging.display.internal.RenewableTimer;
import java.util.Map;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@ScopeMetadata("com.google.firebase.inappmessaging.display.internal.injection.scopes.FirebaseAppScope")
@DaggerGenerated
@QualifierMetadata
public final class FirebaseInAppMessagingDisplay_Factory implements Factory<FirebaseInAppMessagingDisplay> {
    private final C8196HISPj7KHQ7 animatorProvider;
    private final C8196HISPj7KHQ7 applicationProvider;
    private final C8196HISPj7KHQ7 autoDismissTimerProvider;
    private final C8196HISPj7KHQ7 bindingWrapperFactoryProvider;
    private final C8196HISPj7KHQ7 headlessInAppMessagingProvider;
    private final C8196HISPj7KHQ7 imageLoaderProvider;
    private final C8196HISPj7KHQ7 impressionTimerProvider;
    private final C8196HISPj7KHQ7 layoutConfigsProvider;
    private final C8196HISPj7KHQ7 windowManagerProvider;

    public FirebaseInAppMessagingDisplay_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C8196HISPj7KHQ7 hISPj7KHQ76, C8196HISPj7KHQ7 hISPj7KHQ77, C8196HISPj7KHQ7 hISPj7KHQ78, C8196HISPj7KHQ7 hISPj7KHQ79) {
        this.headlessInAppMessagingProvider = hISPj7KHQ7;
        this.layoutConfigsProvider = hISPj7KHQ72;
        this.imageLoaderProvider = hISPj7KHQ73;
        this.impressionTimerProvider = hISPj7KHQ74;
        this.autoDismissTimerProvider = hISPj7KHQ75;
        this.windowManagerProvider = hISPj7KHQ76;
        this.applicationProvider = hISPj7KHQ77;
        this.bindingWrapperFactoryProvider = hISPj7KHQ78;
        this.animatorProvider = hISPj7KHQ79;
    }

    public static FirebaseInAppMessagingDisplay_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C8196HISPj7KHQ7 hISPj7KHQ76, C8196HISPj7KHQ7 hISPj7KHQ77, C8196HISPj7KHQ7 hISPj7KHQ78, C8196HISPj7KHQ7 hISPj7KHQ79) {
        return new FirebaseInAppMessagingDisplay_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73, hISPj7KHQ74, hISPj7KHQ75, hISPj7KHQ76, hISPj7KHQ77, hISPj7KHQ78, hISPj7KHQ79);
    }

    public static FirebaseInAppMessagingDisplay newInstance(FirebaseInAppMessaging firebaseInAppMessaging, Map<String, C8196HISPj7KHQ7> map, FiamImageLoader fiamImageLoader, RenewableTimer renewableTimer, RenewableTimer renewableTimer2, FiamWindowManager fiamWindowManager, Application application, BindingWrapperFactory bindingWrapperFactory, FiamAnimator fiamAnimator) {
        return new FirebaseInAppMessagingDisplay(firebaseInAppMessaging, map, fiamImageLoader, renewableTimer, renewableTimer2, fiamWindowManager, application, bindingWrapperFactory, fiamAnimator);
    }

    public FirebaseInAppMessagingDisplay get() {
        return newInstance((FirebaseInAppMessaging) this.headlessInAppMessagingProvider.get(), (Map) this.layoutConfigsProvider.get(), (FiamImageLoader) this.imageLoaderProvider.get(), (RenewableTimer) this.impressionTimerProvider.get(), (RenewableTimer) this.autoDismissTimerProvider.get(), (FiamWindowManager) this.windowManagerProvider.get(), (Application) this.applicationProvider.get(), (BindingWrapperFactory) this.bindingWrapperFactoryProvider.get(), (FiamAnimator) this.animatorProvider.get());
    }
}
