package com.google.firebase.inappmessaging.internal;

import com.google.firebase.FirebaseApp;
import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata
@ScopeMetadata
public final class SharedPreferencesUtils_Factory implements Factory<SharedPreferencesUtils> {
    private final C8196HISPj7KHQ7 firebaseAppProvider;

    public SharedPreferencesUtils_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.firebaseAppProvider = hISPj7KHQ7;
    }

    public static SharedPreferencesUtils_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new SharedPreferencesUtils_Factory(hISPj7KHQ7);
    }

    public static SharedPreferencesUtils newInstance(FirebaseApp firebaseApp) {
        return new SharedPreferencesUtils(firebaseApp);
    }

    public SharedPreferencesUtils get() {
        return newInstance((FirebaseApp) this.firebaseAppProvider.get());
    }
}
