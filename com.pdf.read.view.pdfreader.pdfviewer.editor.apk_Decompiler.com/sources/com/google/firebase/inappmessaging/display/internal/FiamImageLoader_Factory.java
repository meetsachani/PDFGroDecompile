package com.google.firebase.inappmessaging.display.internal;

import com.google.firebase.inappmessaging.display.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.display.dagger.internal.Factory;
import com.google.firebase.inappmessaging.display.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.display.dagger.internal.ScopeMetadata;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@ScopeMetadata("com.google.firebase.inappmessaging.display.internal.injection.scopes.FirebaseAppScope")
@DaggerGenerated
@QualifierMetadata
public final class FiamImageLoader_Factory implements Factory<FiamImageLoader> {
    private final C8196HISPj7KHQ7 requestManagerProvider;

    public FiamImageLoader_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.requestManagerProvider = hISPj7KHQ7;
    }

    public static FiamImageLoader_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new FiamImageLoader_Factory(hISPj7KHQ7);
    }

    public static FiamImageLoader newInstance(C3601OooO0o0 oooO0o0) {
        return new FiamImageLoader(oooO0o0);
    }

    public FiamImageLoader get() {
        return newInstance((C3601OooO0o0) this.requestManagerProvider.get());
    }
}
