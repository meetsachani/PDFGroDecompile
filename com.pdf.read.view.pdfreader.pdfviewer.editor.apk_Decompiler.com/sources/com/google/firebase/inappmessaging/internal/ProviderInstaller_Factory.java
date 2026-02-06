package com.google.firebase.inappmessaging.internal;

import android.app.Application;
import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata
@ScopeMetadata("javax.inject.Singleton")
public final class ProviderInstaller_Factory implements Factory<ProviderInstaller> {
    private final C8196HISPj7KHQ7 applicationProvider;

    public ProviderInstaller_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.applicationProvider = hISPj7KHQ7;
    }

    public static ProviderInstaller_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new ProviderInstaller_Factory(hISPj7KHQ7);
    }

    public static ProviderInstaller newInstance(Application application) {
        return new ProviderInstaller(application);
    }

    public ProviderInstaller get() {
        return newInstance((Application) this.applicationProvider.get());
    }
}
