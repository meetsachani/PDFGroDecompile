package com.google.firebase.inappmessaging.display.internal.bindingwrappers;

import android.view.LayoutInflater;
import com.google.firebase.inappmessaging.display.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.display.dagger.internal.Factory;
import com.google.firebase.inappmessaging.display.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.display.dagger.internal.ScopeMetadata;
import com.google.firebase.inappmessaging.display.internal.InAppMessageLayoutConfig;
import com.google.firebase.inappmessaging.model.InAppMessage;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@ScopeMetadata("com.google.firebase.inappmessaging.display.internal.injection.scopes.InAppMessageScope")
@DaggerGenerated
@QualifierMetadata
public final class BannerBindingWrapper_Factory implements Factory<BannerBindingWrapper> {
    private final C8196HISPj7KHQ7 configProvider;
    private final C8196HISPj7KHQ7 inflaterProvider;
    private final C8196HISPj7KHQ7 messageProvider;

    public BannerBindingWrapper_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73) {
        this.configProvider = hISPj7KHQ7;
        this.inflaterProvider = hISPj7KHQ72;
        this.messageProvider = hISPj7KHQ73;
    }

    public static BannerBindingWrapper_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73) {
        return new BannerBindingWrapper_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73);
    }

    public static BannerBindingWrapper newInstance(InAppMessageLayoutConfig inAppMessageLayoutConfig, LayoutInflater layoutInflater, InAppMessage inAppMessage) {
        return new BannerBindingWrapper(inAppMessageLayoutConfig, layoutInflater, inAppMessage);
    }

    public BannerBindingWrapper get() {
        return newInstance((InAppMessageLayoutConfig) this.configProvider.get(), (LayoutInflater) this.inflaterProvider.get(), (InAppMessage) this.messageProvider.get());
    }
}
