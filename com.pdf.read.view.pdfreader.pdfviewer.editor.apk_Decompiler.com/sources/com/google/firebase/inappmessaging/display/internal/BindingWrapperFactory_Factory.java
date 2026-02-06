package com.google.firebase.inappmessaging.display.internal;

import android.app.Application;
import com.google.firebase.inappmessaging.display.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.display.dagger.internal.Factory;
import com.google.firebase.inappmessaging.display.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.display.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class BindingWrapperFactory_Factory implements Factory<BindingWrapperFactory> {
    private final C8196HISPj7KHQ7 applicationProvider;

    public BindingWrapperFactory_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.applicationProvider = hISPj7KHQ7;
    }

    public static BindingWrapperFactory_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new BindingWrapperFactory_Factory(hISPj7KHQ7);
    }

    public static BindingWrapperFactory newInstance(Application application) {
        return new BindingWrapperFactory(application);
    }

    public BindingWrapperFactory get() {
        return newInstance((Application) this.applicationProvider.get());
    }
}
