package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata
@ScopeMetadata
public final class TestDeviceHelper_Factory implements Factory<TestDeviceHelper> {
    private final C8196HISPj7KHQ7 sharedPreferencesUtilsProvider;

    public TestDeviceHelper_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.sharedPreferencesUtilsProvider = hISPj7KHQ7;
    }

    public static TestDeviceHelper_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new TestDeviceHelper_Factory(hISPj7KHQ7);
    }

    public static TestDeviceHelper newInstance(SharedPreferencesUtils sharedPreferencesUtils) {
        return new TestDeviceHelper(sharedPreferencesUtils);
    }

    public TestDeviceHelper get() {
        return newInstance((SharedPreferencesUtils) this.sharedPreferencesUtilsProvider.get());
    }
}
