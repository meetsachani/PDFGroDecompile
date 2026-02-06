package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import com.google.firebase.inappmessaging.internal.time.Clock;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata({"com.google.firebase.inappmessaging.internal.injection.qualifiers.RateLimit"})
@ScopeMetadata("javax.inject.Singleton")
public final class RateLimiterClient_Factory implements Factory<RateLimiterClient> {
    private final C8196HISPj7KHQ7 clockProvider;
    private final C8196HISPj7KHQ7 storageClientProvider;

    public RateLimiterClient_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72) {
        this.storageClientProvider = hISPj7KHQ7;
        this.clockProvider = hISPj7KHQ72;
    }

    public static RateLimiterClient_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72) {
        return new RateLimiterClient_Factory(hISPj7KHQ7, hISPj7KHQ72);
    }

    public static RateLimiterClient newInstance(ProtoStorageClient protoStorageClient, Clock clock) {
        return new RateLimiterClient(protoStorageClient, clock);
    }

    public RateLimiterClient get() {
        return newInstance((ProtoStorageClient) this.storageClientProvider.get(), (Clock) this.clockProvider.get());
    }
}
