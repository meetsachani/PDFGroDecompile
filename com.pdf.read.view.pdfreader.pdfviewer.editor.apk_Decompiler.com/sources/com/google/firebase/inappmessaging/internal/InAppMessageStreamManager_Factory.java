package com.google.firebase.inappmessaging.internal;

import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.Factory;
import com.google.firebase.inappmessaging.dagger.internal.QualifierMetadata;
import com.google.firebase.inappmessaging.dagger.internal.ScopeMetadata;
import com.google.firebase.inappmessaging.internal.time.Clock;
import com.google.firebase.inappmessaging.model.RateLimit;
import com.google.firebase.installations.FirebaseInstallationsApi;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0OOOo.C7812HISPj7KHQ7;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
@QualifierMetadata({"com.google.firebase.inappmessaging.internal.injection.qualifiers.AppForeground", "com.google.firebase.inappmessaging.internal.injection.qualifiers.ProgrammaticTrigger", "com.google.firebase.annotations.concurrent.Blocking"})
@ScopeMetadata("com.google.firebase.inappmessaging.internal.injection.scopes.FirebaseAppScope")
public final class InAppMessageStreamManager_Factory implements Factory<InAppMessageStreamManager> {
    private final C8196HISPj7KHQ7 abtIntegrationHelperProvider;
    private final C8196HISPj7KHQ7 analyticsEventsManagerProvider;
    private final C8196HISPj7KHQ7 apiClientProvider;
    private final C8196HISPj7KHQ7 appForegroundEventFlowableProvider;
    private final C8196HISPj7KHQ7 appForegroundRateLimitProvider;
    private final C8196HISPj7KHQ7 blockingExecutorProvider;
    private final C8196HISPj7KHQ7 campaignCacheClientProvider;
    private final C8196HISPj7KHQ7 clockProvider;
    private final C8196HISPj7KHQ7 dataCollectionHelperProvider;
    private final C8196HISPj7KHQ7 firebaseInstallationsProvider;
    private final C8196HISPj7KHQ7 impressionStorageClientProvider;
    private final C8196HISPj7KHQ7 programmaticTriggerEventFlowableProvider;
    private final C8196HISPj7KHQ7 rateLimiterClientProvider;
    private final C8196HISPj7KHQ7 schedulersProvider;
    private final C8196HISPj7KHQ7 testDeviceHelperProvider;

    public InAppMessageStreamManager_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C8196HISPj7KHQ7 hISPj7KHQ76, C8196HISPj7KHQ7 hISPj7KHQ77, C8196HISPj7KHQ7 hISPj7KHQ78, C8196HISPj7KHQ7 hISPj7KHQ79, C8196HISPj7KHQ7 hISPj7KHQ710, C8196HISPj7KHQ7 hISPj7KHQ711, C8196HISPj7KHQ7 hISPj7KHQ712, C8196HISPj7KHQ7 hISPj7KHQ713, C8196HISPj7KHQ7 hISPj7KHQ714, C8196HISPj7KHQ7 hISPj7KHQ715) {
        this.appForegroundEventFlowableProvider = hISPj7KHQ7;
        this.programmaticTriggerEventFlowableProvider = hISPj7KHQ72;
        this.campaignCacheClientProvider = hISPj7KHQ73;
        this.clockProvider = hISPj7KHQ74;
        this.apiClientProvider = hISPj7KHQ75;
        this.analyticsEventsManagerProvider = hISPj7KHQ76;
        this.schedulersProvider = hISPj7KHQ77;
        this.impressionStorageClientProvider = hISPj7KHQ78;
        this.rateLimiterClientProvider = hISPj7KHQ79;
        this.appForegroundRateLimitProvider = hISPj7KHQ710;
        this.testDeviceHelperProvider = hISPj7KHQ711;
        this.firebaseInstallationsProvider = hISPj7KHQ712;
        this.dataCollectionHelperProvider = hISPj7KHQ713;
        this.abtIntegrationHelperProvider = hISPj7KHQ714;
        this.blockingExecutorProvider = hISPj7KHQ715;
    }

    public static InAppMessageStreamManager_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C8196HISPj7KHQ7 hISPj7KHQ76, C8196HISPj7KHQ7 hISPj7KHQ77, C8196HISPj7KHQ7 hISPj7KHQ78, C8196HISPj7KHQ7 hISPj7KHQ79, C8196HISPj7KHQ7 hISPj7KHQ710, C8196HISPj7KHQ7 hISPj7KHQ711, C8196HISPj7KHQ7 hISPj7KHQ712, C8196HISPj7KHQ7 hISPj7KHQ713, C8196HISPj7KHQ7 hISPj7KHQ714, C8196HISPj7KHQ7 hISPj7KHQ715) {
        return new InAppMessageStreamManager_Factory(hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73, hISPj7KHQ74, hISPj7KHQ75, hISPj7KHQ76, hISPj7KHQ77, hISPj7KHQ78, hISPj7KHQ79, hISPj7KHQ710, hISPj7KHQ711, hISPj7KHQ712, hISPj7KHQ713, hISPj7KHQ714, hISPj7KHQ715);
    }

    public static InAppMessageStreamManager newInstance(C7812HISPj7KHQ7 hISPj7KHQ7, C7812HISPj7KHQ7 hISPj7KHQ72, CampaignCacheClient campaignCacheClient, Clock clock, ApiClient apiClient, AnalyticsEventsManager analyticsEventsManager, Schedulers schedulers, ImpressionStorageClient impressionStorageClient, RateLimiterClient rateLimiterClient, RateLimit rateLimit, TestDeviceHelper testDeviceHelper, FirebaseInstallationsApi firebaseInstallationsApi, DataCollectionHelper dataCollectionHelper, AbtIntegrationHelper abtIntegrationHelper, Executor executor) {
        return new InAppMessageStreamManager(hISPj7KHQ7, hISPj7KHQ72, campaignCacheClient, clock, apiClient, analyticsEventsManager, schedulers, impressionStorageClient, rateLimiterClient, rateLimit, testDeviceHelper, firebaseInstallationsApi, dataCollectionHelper, abtIntegrationHelper, executor);
    }

    public InAppMessageStreamManager get() {
        return newInstance((C7812HISPj7KHQ7) this.appForegroundEventFlowableProvider.get(), (C7812HISPj7KHQ7) this.programmaticTriggerEventFlowableProvider.get(), (CampaignCacheClient) this.campaignCacheClientProvider.get(), (Clock) this.clockProvider.get(), (ApiClient) this.apiClientProvider.get(), (AnalyticsEventsManager) this.analyticsEventsManagerProvider.get(), (Schedulers) this.schedulersProvider.get(), (ImpressionStorageClient) this.impressionStorageClientProvider.get(), (RateLimiterClient) this.rateLimiterClientProvider.get(), (RateLimit) this.appForegroundRateLimitProvider.get(), (TestDeviceHelper) this.testDeviceHelperProvider.get(), (FirebaseInstallationsApi) this.firebaseInstallationsProvider.get(), (DataCollectionHelper) this.dataCollectionHelperProvider.get(), (AbtIntegrationHelper) this.abtIntegrationHelperProvider.get(), (Executor) this.blockingExecutorProvider.get());
    }
}
