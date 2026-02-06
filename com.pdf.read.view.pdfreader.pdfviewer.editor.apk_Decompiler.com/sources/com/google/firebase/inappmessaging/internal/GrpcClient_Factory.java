package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import oOOO0O0O.o0o00oOO.C5569OooO0oO;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata
@ScopeMetadata("com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope")
public final class GrpcClient_Factory implements Factory<GrpcClient> {
    private final C8196HISPj7KHQ7 stubProvider;

    public GrpcClient_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.stubProvider = hISPj7KHQ7;
    }

    public static GrpcClient_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new GrpcClient_Factory(hISPj7KHQ7);
    }

    public static GrpcClient newInstance(C5569OooO0oO oooO0oO) {
        return new GrpcClient(oooO0oO);
    }

    public GrpcClient get() {
        return newInstance((C5569OooO0oO) this.stubProvider.get());
    }
}
