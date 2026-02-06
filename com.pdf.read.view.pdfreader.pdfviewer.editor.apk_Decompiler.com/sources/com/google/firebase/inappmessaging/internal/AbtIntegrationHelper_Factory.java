package com.google.firebase.inappmessaging.internal;

import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Blocking"})
@ScopeMetadata("com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope")
public final class AbtIntegrationHelper_Factory implements Factory<AbtIntegrationHelper> {
    private final C8196HISPj7KHQ7 abTestingProvider;
    private final C8196HISPj7KHQ7 blockingExecutorProvider;

    public AbtIntegrationHelper_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72) {
        this.abTestingProvider = hISPj7KHQ7;
        this.blockingExecutorProvider = hISPj7KHQ72;
    }

    public static AbtIntegrationHelper_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72) {
        return new AbtIntegrationHelper_Factory(hISPj7KHQ7, hISPj7KHQ72);
    }

    public static AbtIntegrationHelper newInstance(FirebaseABTesting firebaseABTesting, Executor executor) {
        return new AbtIntegrationHelper(firebaseABTesting, executor);
    }

    public AbtIntegrationHelper get() {
        return newInstance((FirebaseABTesting) this.abTestingProvider.get(), (Executor) this.blockingExecutorProvider.get());
    }
}
