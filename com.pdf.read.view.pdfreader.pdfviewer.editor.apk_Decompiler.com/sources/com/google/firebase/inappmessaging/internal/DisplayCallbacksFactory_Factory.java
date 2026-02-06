package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import com.google.firebase.inappmessaging.internal.time.Clock;
import com.google.firebase.inappmessaging.model.RateLimit;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata({"com.google.firebase.inappmessaging.internal.injection.qualifiers.AppForeground"})
@ScopeMetadata
public final class DisplayCallbacksFactory_Factory implements Factory<DisplayCallbacksFactory> {
    private final C8196HISPj7KHQ7 appForegroundRateLimitProvider;
    private final C8196HISPj7KHQ7 campaignCacheClientProvider;
    private final C8196HISPj7KHQ7 clockProvider;
    private final C8196HISPj7KHQ7 dataCollectionHelperProvider;
    private final C8196HISPj7KHQ7 impressionStorageClientProvider;
    private final C8196HISPj7KHQ7 metricsLoggerClientProvider;
    private final C8196HISPj7KHQ7 rateLimiterClientProvider;
    private final C8196HISPj7KHQ7 schedulersProvider;

    public DisplayCallbacksFactory_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C8196HISPj7KHQ7 hISPj7KHQ76, C8196HISPj7KHQ7 hISPj7KHQ77, C8196HISPj7KHQ7 hISPj7KHQ78) {
        this.impressionStorageClientProvider = hISPj7KHQ7;
        this.clockProvider = hISPj7KHQ72;
        this.schedulersProvider = hISPj7KHQ73;
        this.rateLimiterClientProvider = hISPj7KHQ74;
        this.campaignCacheClientProvider = hISPj7KHQ75;
        this.appForegroundRateLimitProvider = hISPj7KHQ76;
        this.metricsLoggerClientProvider = hISPj7KHQ77;
        this.dataCollectionHelperProvider = hISPj7KHQ78;
    }

    public static DisplayCallbacksFactory_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C8196HISPj7KHQ7 hISPj7KHQ76, C8196HISPj7KHQ7 hISPj7KHQ77, C8196HISPj7KHQ7 hISPj7KHQ78) {
        return new DisplayCallbacksFactory_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73, hISPj7KHQ74, hISPj7KHQ75, hISPj7KHQ76, hISPj7KHQ77, hISPj7KHQ78);
    }

    public static DisplayCallbacksFactory newInstance(ImpressionStorageClient impressionStorageClient, Clock clock, Schedulers schedulers, RateLimiterClient rateLimiterClient, CampaignCacheClient campaignCacheClient, RateLimit rateLimit, MetricsLoggerClient metricsLoggerClient, DataCollectionHelper dataCollectionHelper) {
        return new DisplayCallbacksFactory(impressionStorageClient, clock, schedulers, rateLimiterClient, campaignCacheClient, rateLimit, metricsLoggerClient, dataCollectionHelper);
    }

    public DisplayCallbacksFactory get() {
        return newInstance((ImpressionStorageClient) this.impressionStorageClientProvider.get(), (Clock) this.clockProvider.get(), (Schedulers) this.schedulersProvider.get(), (RateLimiterClient) this.rateLimiterClientProvider.get(), (CampaignCacheClient) this.campaignCacheClientProvider.get(), (RateLimit) this.appForegroundRateLimitProvider.get(), (MetricsLoggerClient) this.metricsLoggerClientProvider.get(), (DataCollectionHelper) this.dataCollectionHelperProvider.get());
    }
}
