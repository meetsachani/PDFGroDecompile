package com.google.firebase.inappmessaging.internal.injection.components;

import android.app.Application;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.events.Subscriber;
import com.google.firebase.inappmessaging.FirebaseInAppMessaging;
import com.google.firebase.inappmessaging.FirebaseInAppMessaging_Factory;
import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.DoubleCheck;
import com.google.firebase.inappmessaging.dagger.internal.InstanceFactory;
import com.google.firebase.inappmessaging.dagger.internal.Preconditions;
import com.google.firebase.inappmessaging.internal.AbtIntegrationHelper;
import com.google.firebase.inappmessaging.internal.AnalyticsEventsManager;
import com.google.firebase.inappmessaging.internal.CampaignCacheClient;
import com.google.firebase.inappmessaging.internal.DataCollectionHelper;
import com.google.firebase.inappmessaging.internal.DeveloperListenerManager;
import com.google.firebase.inappmessaging.internal.DisplayCallbacksFactory;
import com.google.firebase.inappmessaging.internal.DisplayCallbacksFactory_Factory;
import com.google.firebase.inappmessaging.internal.GrpcClient_Factory;
import com.google.firebase.inappmessaging.internal.ImpressionStorageClient;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager_Factory;
import com.google.firebase.inappmessaging.internal.MetricsLoggerClient;
import com.google.firebase.inappmessaging.internal.ProgramaticContextualTriggers;
import com.google.firebase.inappmessaging.internal.ProviderInstaller;
import com.google.firebase.inappmessaging.internal.RateLimiterClient;
import com.google.firebase.inappmessaging.internal.Schedulers;
import com.google.firebase.inappmessaging.internal.injection.components.AppComponent;
import com.google.firebase.inappmessaging.internal.injection.modules.ApiClientModule;
import com.google.firebase.inappmessaging.internal.injection.modules.ApiClientModule_ProvidesApiClientFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ApiClientModule_ProvidesDataCollectionHelperFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ApiClientModule_ProvidesFirebaseAppFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ApiClientModule_ProvidesFirebaseInstallationsFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ApiClientModule_ProvidesSharedPreferencesUtilsFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ApiClientModule_ProvidesTestDeviceHelperFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.GrpcClientModule;
import com.google.firebase.inappmessaging.internal.injection.modules.GrpcClientModule_ProvidesApiKeyHeadersFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.GrpcClientModule_ProvidesInAppMessagingSdkServingStubFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.TransportClientModule_ProvidesMetricsLoggerClientFactory;
import com.google.firebase.inappmessaging.internal.time.Clock;
import com.google.firebase.inappmessaging.model.RateLimit;
import java.util.concurrent.Executor;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO0OOOo.C7812HISPj7KHQ7;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
public final class DaggerAppComponent {

    public static final class AppComponentImpl implements AppComponent {
        private C8196HISPj7KHQ7 abtIntegrationHelperProvider;
        private C8196HISPj7KHQ7 analyticsConnectorProvider;
        private C8196HISPj7KHQ7 analyticsEventsManagerProvider;
        private final ApiClientModule apiClientModule;
        private final AppComponentImpl appComponentImpl;
        private C8196HISPj7KHQ7 appForegroundEventFlowableProvider;
        private C8196HISPj7KHQ7 appForegroundRateLimitProvider;
        private C8196HISPj7KHQ7 applicationProvider;
        private C8196HISPj7KHQ7 blockingExecutorProvider;
        private C8196HISPj7KHQ7 campaignCacheClientProvider;
        private C8196HISPj7KHQ7 clockProvider;
        private C8196HISPj7KHQ7 developerListenerManagerProvider;
        private C8196HISPj7KHQ7 displayCallbacksFactoryProvider;
        private C8196HISPj7KHQ7 firebaseEventsSubscriberProvider;
        private C8196HISPj7KHQ7 firebaseInAppMessagingProvider;
        private C8196HISPj7KHQ7 gRPCChannelProvider;
        private C8196HISPj7KHQ7 grpcClientProvider;
        private C8196HISPj7KHQ7 impressionStorageClientProvider;
        private C8196HISPj7KHQ7 inAppMessageStreamManagerProvider;
        private C8196HISPj7KHQ7 lightWeightExecutorProvider;
        private C8196HISPj7KHQ7 programmaticContextualTriggerFlowableProvider;
        private C8196HISPj7KHQ7 programmaticContextualTriggersProvider;
        private C8196HISPj7KHQ7 providerInstallerProvider;
        private C8196HISPj7KHQ7 providesApiClientProvider;
        private C8196HISPj7KHQ7 providesApiKeyHeadersProvider;
        private C8196HISPj7KHQ7 providesDataCollectionHelperProvider;
        private C8196HISPj7KHQ7 providesFirebaseAppProvider;
        private C8196HISPj7KHQ7 providesFirebaseInstallationsProvider;
        private C8196HISPj7KHQ7 providesInAppMessagingSdkServingStubProvider;
        private C8196HISPj7KHQ7 providesMetricsLoggerClientProvider;
        private C8196HISPj7KHQ7 providesSharedPreferencesUtilsProvider;
        private C8196HISPj7KHQ7 providesTestDeviceHelperProvider;
        private C8196HISPj7KHQ7 rateLimiterClientProvider;
        private C8196HISPj7KHQ7 schedulersProvider;
        private C8196HISPj7KHQ7 transportFactoryProvider;
        private final UniversalComponent universalComponent;

        public static final class AnalyticsConnectorProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public AnalyticsConnectorProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public AnalyticsConnector get() {
                return (AnalyticsConnector) Preconditions.checkNotNullFromComponent(this.universalComponent.analyticsConnector());
            }
        }

        public static final class AnalyticsEventsManagerProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public AnalyticsEventsManagerProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public AnalyticsEventsManager get() {
                return (AnalyticsEventsManager) Preconditions.checkNotNullFromComponent(this.universalComponent.analyticsEventsManager());
            }
        }

        public static final class AppForegroundEventFlowableProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public AppForegroundEventFlowableProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public C7812HISPj7KHQ7 get() {
                return (C7812HISPj7KHQ7) Preconditions.checkNotNullFromComponent(this.universalComponent.appForegroundEventFlowable());
            }
        }

        public static final class AppForegroundRateLimitProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public AppForegroundRateLimitProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public RateLimit get() {
                return (RateLimit) Preconditions.checkNotNullFromComponent(this.universalComponent.appForegroundRateLimit());
            }
        }

        public static final class ApplicationProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public ApplicationProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public Application get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.universalComponent.application());
            }
        }

        public static final class BlockingExecutorProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public BlockingExecutorProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public Executor get() {
                return (Executor) Preconditions.checkNotNullFromComponent(this.universalComponent.blockingExecutor());
            }
        }

        public static final class CampaignCacheClientProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public CampaignCacheClientProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public CampaignCacheClient get() {
                return (CampaignCacheClient) Preconditions.checkNotNullFromComponent(this.universalComponent.campaignCacheClient());
            }
        }

        public static final class ClockProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public ClockProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public Clock get() {
                return (Clock) Preconditions.checkNotNullFromComponent(this.universalComponent.clock());
            }
        }

        public static final class DeveloperListenerManagerProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public DeveloperListenerManagerProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public DeveloperListenerManager get() {
                return (DeveloperListenerManager) Preconditions.checkNotNullFromComponent(this.universalComponent.developerListenerManager());
            }
        }

        public static final class FirebaseEventsSubscriberProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public FirebaseEventsSubscriberProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public Subscriber get() {
                return (Subscriber) Preconditions.checkNotNullFromComponent(this.universalComponent.firebaseEventsSubscriber());
            }
        }

        public static final class GRPCChannelProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public GRPCChannelProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public C7553OooO00o get() {
                return (C7553OooO00o) Preconditions.checkNotNullFromComponent(this.universalComponent.gRPCChannel());
            }
        }

        public static final class ImpressionStorageClientProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public ImpressionStorageClientProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public ImpressionStorageClient get() {
                return (ImpressionStorageClient) Preconditions.checkNotNullFromComponent(this.universalComponent.impressionStorageClient());
            }
        }

        public static final class LightWeightExecutorProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public LightWeightExecutorProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public Executor get() {
                return (Executor) Preconditions.checkNotNullFromComponent(this.universalComponent.lightWeightExecutor());
            }
        }

        public static final class ProgrammaticContextualTriggerFlowableProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public ProgrammaticContextualTriggerFlowableProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public C7812HISPj7KHQ7 get() {
                return (C7812HISPj7KHQ7) Preconditions.checkNotNullFromComponent(this.universalComponent.programmaticContextualTriggerFlowable());
            }
        }

        public static final class ProgrammaticContextualTriggersProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public ProgrammaticContextualTriggersProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public ProgramaticContextualTriggers get() {
                return (ProgramaticContextualTriggers) Preconditions.checkNotNullFromComponent(this.universalComponent.programmaticContextualTriggers());
            }
        }

        public static final class ProviderInstallerProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public ProviderInstallerProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public ProviderInstaller get() {
                return (ProviderInstaller) Preconditions.checkNotNullFromComponent(this.universalComponent.providerInstaller());
            }
        }

        public static final class RateLimiterClientProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public RateLimiterClientProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public RateLimiterClient get() {
                return (RateLimiterClient) Preconditions.checkNotNullFromComponent(this.universalComponent.rateLimiterClient());
            }
        }

        public static final class SchedulersProvider implements C8196HISPj7KHQ7 {
            private final UniversalComponent universalComponent;

            public SchedulersProvider(UniversalComponent universalComponent2) {
                this.universalComponent = universalComponent2;
            }

            public Schedulers get() {
                return (Schedulers) Preconditions.checkNotNullFromComponent(this.universalComponent.schedulers());
            }
        }

        private DataCollectionHelper dataCollectionHelper() {
            ApiClientModule apiClientModule2 = this.apiClientModule;
            return ApiClientModule_ProvidesDataCollectionHelperFactory.providesDataCollectionHelper(apiClientModule2, ApiClientModule_ProvidesSharedPreferencesUtilsFactory.providesSharedPreferencesUtils(apiClientModule2), (Subscriber) Preconditions.checkNotNullFromComponent(this.universalComponent.firebaseEventsSubscriber()));
        }

        private void initialize(ApiClientModule apiClientModule2, GrpcClientModule grpcClientModule, UniversalComponent universalComponent2, AbtIntegrationHelper abtIntegrationHelper, C4044OyIbF7L6XB oyIbF7L6XB) {
            ApiClientModule apiClientModule3 = apiClientModule2;
            UniversalComponent universalComponent3 = universalComponent2;
            this.appForegroundEventFlowableProvider = new AppForegroundEventFlowableProvider(universalComponent3);
            this.programmaticContextualTriggerFlowableProvider = new ProgrammaticContextualTriggerFlowableProvider(universalComponent3);
            this.campaignCacheClientProvider = new CampaignCacheClientProvider(universalComponent3);
            this.clockProvider = new ClockProvider(universalComponent3);
            this.gRPCChannelProvider = new GRPCChannelProvider(universalComponent3);
            GrpcClientModule_ProvidesApiKeyHeadersFactory create = GrpcClientModule_ProvidesApiKeyHeadersFactory.create(grpcClientModule);
            this.providesApiKeyHeadersProvider = create;
            C8196HISPj7KHQ7 provider = DoubleCheck.provider(GrpcClientModule_ProvidesInAppMessagingSdkServingStubFactory.create(grpcClientModule, this.gRPCChannelProvider, create));
            this.providesInAppMessagingSdkServingStubProvider = provider;
            this.grpcClientProvider = DoubleCheck.provider(GrpcClient_Factory.create(provider));
            this.applicationProvider = new ApplicationProvider(universalComponent3);
            ProviderInstallerProvider providerInstallerProvider2 = new ProviderInstallerProvider(universalComponent3);
            this.providerInstallerProvider = providerInstallerProvider2;
            this.providesApiClientProvider = DoubleCheck.provider(ApiClientModule_ProvidesApiClientFactory.create(apiClientModule3, this.grpcClientProvider, this.applicationProvider, providerInstallerProvider2));
            this.analyticsEventsManagerProvider = new AnalyticsEventsManagerProvider(universalComponent3);
            this.schedulersProvider = new SchedulersProvider(universalComponent3);
            this.impressionStorageClientProvider = new ImpressionStorageClientProvider(universalComponent3);
            this.rateLimiterClientProvider = new RateLimiterClientProvider(universalComponent3);
            this.appForegroundRateLimitProvider = new AppForegroundRateLimitProvider(universalComponent3);
            ApiClientModule_ProvidesSharedPreferencesUtilsFactory create2 = ApiClientModule_ProvidesSharedPreferencesUtilsFactory.create(apiClientModule2);
            this.providesSharedPreferencesUtilsProvider = create2;
            this.providesTestDeviceHelperProvider = ApiClientModule_ProvidesTestDeviceHelperFactory.create(apiClientModule3, create2);
            this.providesFirebaseInstallationsProvider = ApiClientModule_ProvidesFirebaseInstallationsFactory.create(apiClientModule2);
            FirebaseEventsSubscriberProvider firebaseEventsSubscriberProvider2 = new FirebaseEventsSubscriberProvider(universalComponent3);
            this.firebaseEventsSubscriberProvider = firebaseEventsSubscriberProvider2;
            this.providesDataCollectionHelperProvider = ApiClientModule_ProvidesDataCollectionHelperFactory.create(apiClientModule3, this.providesSharedPreferencesUtilsProvider, firebaseEventsSubscriberProvider2);
            this.abtIntegrationHelperProvider = InstanceFactory.create(abtIntegrationHelper);
            BlockingExecutorProvider blockingExecutorProvider2 = new BlockingExecutorProvider(universalComponent3);
            this.blockingExecutorProvider = blockingExecutorProvider2;
            this.inAppMessageStreamManagerProvider = DoubleCheck.provider(InAppMessageStreamManager_Factory.create(this.appForegroundEventFlowableProvider, this.programmaticContextualTriggerFlowableProvider, this.campaignCacheClientProvider, this.clockProvider, this.providesApiClientProvider, this.analyticsEventsManagerProvider, this.schedulersProvider, this.impressionStorageClientProvider, this.rateLimiterClientProvider, this.appForegroundRateLimitProvider, this.providesTestDeviceHelperProvider, this.providesFirebaseInstallationsProvider, this.providesDataCollectionHelperProvider, this.abtIntegrationHelperProvider, blockingExecutorProvider2));
            UniversalComponent universalComponent4 = universalComponent2;
            this.programmaticContextualTriggersProvider = new ProgrammaticContextualTriggersProvider(universalComponent4);
            this.providesFirebaseAppProvider = ApiClientModule_ProvidesFirebaseAppFactory.create(apiClientModule2);
            this.transportFactoryProvider = InstanceFactory.create(oyIbF7L6XB);
            this.analyticsConnectorProvider = new AnalyticsConnectorProvider(universalComponent4);
            DeveloperListenerManagerProvider developerListenerManagerProvider2 = new DeveloperListenerManagerProvider(universalComponent4);
            this.developerListenerManagerProvider = developerListenerManagerProvider2;
            C8196HISPj7KHQ7 provider2 = DoubleCheck.provider(TransportClientModule_ProvidesMetricsLoggerClientFactory.create(this.providesFirebaseAppProvider, this.transportFactoryProvider, this.analyticsConnectorProvider, this.providesFirebaseInstallationsProvider, this.clockProvider, developerListenerManagerProvider2, this.blockingExecutorProvider));
            this.providesMetricsLoggerClientProvider = provider2;
            this.displayCallbacksFactoryProvider = DisplayCallbacksFactory_Factory.create(this.impressionStorageClientProvider, this.clockProvider, this.schedulersProvider, this.rateLimiterClientProvider, this.campaignCacheClientProvider, this.appForegroundRateLimitProvider, provider2, this.providesDataCollectionHelperProvider);
            LightWeightExecutorProvider lightWeightExecutorProvider2 = new LightWeightExecutorProvider(universalComponent4);
            this.lightWeightExecutorProvider = lightWeightExecutorProvider2;
            this.firebaseInAppMessagingProvider = DoubleCheck.provider(FirebaseInAppMessaging_Factory.create(this.inAppMessageStreamManagerProvider, this.programmaticContextualTriggersProvider, this.providesDataCollectionHelperProvider, this.providesFirebaseInstallationsProvider, this.displayCallbacksFactoryProvider, this.developerListenerManagerProvider, lightWeightExecutorProvider2));
        }

        public DisplayCallbacksFactory displayCallbacksFactory() {
            return new DisplayCallbacksFactory((ImpressionStorageClient) Preconditions.checkNotNullFromComponent(this.universalComponent.impressionStorageClient()), (Clock) Preconditions.checkNotNullFromComponent(this.universalComponent.clock()), (Schedulers) Preconditions.checkNotNullFromComponent(this.universalComponent.schedulers()), (RateLimiterClient) Preconditions.checkNotNullFromComponent(this.universalComponent.rateLimiterClient()), (CampaignCacheClient) Preconditions.checkNotNullFromComponent(this.universalComponent.campaignCacheClient()), (RateLimit) Preconditions.checkNotNullFromComponent(this.universalComponent.appForegroundRateLimit()), (MetricsLoggerClient) this.providesMetricsLoggerClientProvider.get(), dataCollectionHelper());
        }

        public FirebaseInAppMessaging providesFirebaseInAppMessaging() {
            return (FirebaseInAppMessaging) this.firebaseInAppMessagingProvider.get();
        }

        private AppComponentImpl(ApiClientModule apiClientModule2, GrpcClientModule grpcClientModule, UniversalComponent universalComponent2, AbtIntegrationHelper abtIntegrationHelper, C4044OyIbF7L6XB oyIbF7L6XB) {
            this.appComponentImpl = this;
            this.universalComponent = universalComponent2;
            this.apiClientModule = apiClientModule2;
            initialize(apiClientModule2, grpcClientModule, universalComponent2, abtIntegrationHelper, oyIbF7L6XB);
        }
    }

    public static final class Builder implements AppComponent.Builder {
        private AbtIntegrationHelper abtIntegrationHelper;
        private ApiClientModule apiClientModule;
        private GrpcClientModule grpcClientModule;
        private C4044OyIbF7L6XB transportFactory;
        private UniversalComponent universalComponent;

        private Builder() {
        }

        public AppComponent build() {
            Preconditions.checkBuilderRequirement(this.abtIntegrationHelper, AbtIntegrationHelper.class);
            Preconditions.checkBuilderRequirement(this.apiClientModule, ApiClientModule.class);
            Preconditions.checkBuilderRequirement(this.grpcClientModule, GrpcClientModule.class);
            Preconditions.checkBuilderRequirement(this.universalComponent, UniversalComponent.class);
            Preconditions.checkBuilderRequirement(this.transportFactory, C4044OyIbF7L6XB.class);
            return new AppComponentImpl(this.apiClientModule, this.grpcClientModule, this.universalComponent, this.abtIntegrationHelper, this.transportFactory);
        }

        public Builder abtIntegrationHelper(AbtIntegrationHelper abtIntegrationHelper2) {
            this.abtIntegrationHelper = (AbtIntegrationHelper) Preconditions.checkNotNull(abtIntegrationHelper2);
            return this;
        }

        public Builder apiClientModule(ApiClientModule apiClientModule2) {
            this.apiClientModule = (ApiClientModule) Preconditions.checkNotNull(apiClientModule2);
            return this;
        }

        public Builder grpcClientModule(GrpcClientModule grpcClientModule2) {
            this.grpcClientModule = (GrpcClientModule) Preconditions.checkNotNull(grpcClientModule2);
            return this;
        }

        public Builder transportFactory(C4044OyIbF7L6XB oyIbF7L6XB) {
            this.transportFactory = (C4044OyIbF7L6XB) Preconditions.checkNotNull(oyIbF7L6XB);
            return this;
        }

        public Builder universalComponent(UniversalComponent universalComponent2) {
            this.universalComponent = (UniversalComponent) Preconditions.checkNotNull(universalComponent2);
            return this;
        }
    }

    private DaggerAppComponent() {
    }

    public static AppComponent.Builder builder() {
        return new Builder();
    }
}
