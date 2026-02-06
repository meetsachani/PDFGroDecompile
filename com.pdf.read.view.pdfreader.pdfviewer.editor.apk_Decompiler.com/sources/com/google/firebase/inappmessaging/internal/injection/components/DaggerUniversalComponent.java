package com.google.firebase.inappmessaging.internal.injection.components;

import android.app.Application;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.events.Subscriber;
import com.google.firebase.inappmessaging.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.dagger.internal.DoubleCheck;
import com.google.firebase.inappmessaging.dagger.internal.Preconditions;
import com.google.firebase.inappmessaging.internal.AnalyticsEventsManager;
import com.google.firebase.inappmessaging.internal.CampaignCacheClient;
import com.google.firebase.inappmessaging.internal.CampaignCacheClient_Factory;
import com.google.firebase.inappmessaging.internal.DeveloperListenerManager;
import com.google.firebase.inappmessaging.internal.ImpressionStorageClient;
import com.google.firebase.inappmessaging.internal.ImpressionStorageClient_Factory;
import com.google.firebase.inappmessaging.internal.ProgramaticContextualTriggers;
import com.google.firebase.inappmessaging.internal.ProviderInstaller;
import com.google.firebase.inappmessaging.internal.ProviderInstaller_Factory;
import com.google.firebase.inappmessaging.internal.RateLimiterClient;
import com.google.firebase.inappmessaging.internal.RateLimiterClient_Factory;
import com.google.firebase.inappmessaging.internal.Schedulers;
import com.google.firebase.inappmessaging.internal.Schedulers_Factory;
import com.google.firebase.inappmessaging.internal.injection.modules.AnalyticsEventsModule;
import com.google.firebase.inappmessaging.internal.injection.modules.AnalyticsEventsModule_ProvidesAnalyticsConnectorEventsFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.AnalyticsEventsModule_ProvidesAnalyticsEventsManagerFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.AppMeasurementModule;
import com.google.firebase.inappmessaging.internal.injection.modules.AppMeasurementModule_ProvidesAnalyticsConnectorFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.AppMeasurementModule_ProvidesSubsriberFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ApplicationModule;
import com.google.firebase.inappmessaging.internal.injection.modules.ApplicationModule_DeveloperListenerManagerFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ApplicationModule_ProvidesApplicationFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ExecutorsModule;
import com.google.firebase.inappmessaging.internal.injection.modules.ExecutorsModule_ProvidesBackgroundExecutorFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ExecutorsModule_ProvidesBlockingExecutorFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ExecutorsModule_ProvidesLightWeightExecutorFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ForegroundFlowableModule;
import com.google.firebase.inappmessaging.internal.injection.modules.ForegroundFlowableModule_ProvidesAppForegroundEventStreamFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.GrpcChannelModule;
import com.google.firebase.inappmessaging.internal.injection.modules.GrpcChannelModule_ProvidesGrpcChannelFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.GrpcChannelModule_ProvidesServiceHostFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ProgrammaticContextualTriggerFlowableModule;
import com.google.firebase.inappmessaging.internal.injection.modules.ProgrammaticContextualTriggerFlowableModule_ProvidesProgramaticContextualTriggerStreamFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ProgrammaticContextualTriggerFlowableModule_ProvidesProgramaticContextualTriggersFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ProtoStorageClientModule;
import com.google.firebase.inappmessaging.internal.injection.modules.ProtoStorageClientModule_ProvidesProtoStorageClientForCampaignFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ProtoStorageClientModule_ProvidesProtoStorageClientForImpressionStoreFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.ProtoStorageClientModule_ProvidesProtoStorageClientForLimiterStoreFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.RateLimitModule;
import com.google.firebase.inappmessaging.internal.injection.modules.RateLimitModule_ProvidesAppForegroundRateLimitFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.SchedulerModule;
import com.google.firebase.inappmessaging.internal.injection.modules.SchedulerModule_ProvidesComputeSchedulerFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.SchedulerModule_ProvidesIOSchedulerFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.SchedulerModule_ProvidesMainThreadSchedulerFactory;
import com.google.firebase.inappmessaging.internal.injection.modules.SystemClockModule;
import com.google.firebase.inappmessaging.internal.injection.modules.SystemClockModule_ProvidesSystemClockModuleFactory;
import com.google.firebase.inappmessaging.internal.time.Clock;
import com.google.firebase.inappmessaging.model.ProtoMarshallerClient;
import com.google.firebase.inappmessaging.model.ProtoMarshallerClient_Factory;
import com.google.firebase.inappmessaging.model.RateLimit;
import java.util.concurrent.Executor;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO0OOOo.C7812HISPj7KHQ7;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
public final class DaggerUniversalComponent {

    public static final class Builder {
        private AnalyticsEventsModule analyticsEventsModule;
        private AppMeasurementModule appMeasurementModule;
        private ApplicationModule applicationModule;
        private ExecutorsModule executorsModule;
        private ForegroundFlowableModule foregroundFlowableModule;
        private GrpcChannelModule grpcChannelModule;
        private ProgrammaticContextualTriggerFlowableModule programmaticContextualTriggerFlowableModule;
        private ProtoStorageClientModule protoStorageClientModule;
        private RateLimitModule rateLimitModule;
        private SchedulerModule schedulerModule;
        private SystemClockModule systemClockModule;

        public Builder analyticsEventsModule(AnalyticsEventsModule analyticsEventsModule2) {
            this.analyticsEventsModule = (AnalyticsEventsModule) Preconditions.checkNotNull(analyticsEventsModule2);
            return this;
        }

        public Builder appMeasurementModule(AppMeasurementModule appMeasurementModule2) {
            this.appMeasurementModule = (AppMeasurementModule) Preconditions.checkNotNull(appMeasurementModule2);
            return this;
        }

        public Builder applicationModule(ApplicationModule applicationModule2) {
            this.applicationModule = (ApplicationModule) Preconditions.checkNotNull(applicationModule2);
            return this;
        }

        public UniversalComponent build() {
            if (this.grpcChannelModule == null) {
                this.grpcChannelModule = new GrpcChannelModule();
            }
            if (this.schedulerModule == null) {
                this.schedulerModule = new SchedulerModule();
            }
            Preconditions.checkBuilderRequirement(this.applicationModule, ApplicationModule.class);
            if (this.foregroundFlowableModule == null) {
                this.foregroundFlowableModule = new ForegroundFlowableModule();
            }
            Preconditions.checkBuilderRequirement(this.programmaticContextualTriggerFlowableModule, ProgrammaticContextualTriggerFlowableModule.class);
            if (this.analyticsEventsModule == null) {
                this.analyticsEventsModule = new AnalyticsEventsModule();
            }
            if (this.protoStorageClientModule == null) {
                this.protoStorageClientModule = new ProtoStorageClientModule();
            }
            if (this.systemClockModule == null) {
                this.systemClockModule = new SystemClockModule();
            }
            if (this.rateLimitModule == null) {
                this.rateLimitModule = new RateLimitModule();
            }
            Preconditions.checkBuilderRequirement(this.appMeasurementModule, AppMeasurementModule.class);
            Preconditions.checkBuilderRequirement(this.executorsModule, ExecutorsModule.class);
            return new UniversalComponentImpl(this.grpcChannelModule, this.schedulerModule, this.applicationModule, this.foregroundFlowableModule, this.programmaticContextualTriggerFlowableModule, this.analyticsEventsModule, this.protoStorageClientModule, this.systemClockModule, this.rateLimitModule, this.appMeasurementModule, this.executorsModule);
        }

        public Builder executorsModule(ExecutorsModule executorsModule2) {
            this.executorsModule = (ExecutorsModule) Preconditions.checkNotNull(executorsModule2);
            return this;
        }

        public Builder foregroundFlowableModule(ForegroundFlowableModule foregroundFlowableModule2) {
            this.foregroundFlowableModule = (ForegroundFlowableModule) Preconditions.checkNotNull(foregroundFlowableModule2);
            return this;
        }

        public Builder grpcChannelModule(GrpcChannelModule grpcChannelModule2) {
            this.grpcChannelModule = (GrpcChannelModule) Preconditions.checkNotNull(grpcChannelModule2);
            return this;
        }

        public Builder programmaticContextualTriggerFlowableModule(ProgrammaticContextualTriggerFlowableModule programmaticContextualTriggerFlowableModule2) {
            this.programmaticContextualTriggerFlowableModule = (ProgrammaticContextualTriggerFlowableModule) Preconditions.checkNotNull(programmaticContextualTriggerFlowableModule2);
            return this;
        }

        public Builder protoStorageClientModule(ProtoStorageClientModule protoStorageClientModule2) {
            this.protoStorageClientModule = (ProtoStorageClientModule) Preconditions.checkNotNull(protoStorageClientModule2);
            return this;
        }

        public Builder rateLimitModule(RateLimitModule rateLimitModule2) {
            this.rateLimitModule = (RateLimitModule) Preconditions.checkNotNull(rateLimitModule2);
            return this;
        }

        public Builder schedulerModule(SchedulerModule schedulerModule2) {
            this.schedulerModule = (SchedulerModule) Preconditions.checkNotNull(schedulerModule2);
            return this;
        }

        public Builder systemClockModule(SystemClockModule systemClockModule2) {
            this.systemClockModule = (SystemClockModule) Preconditions.checkNotNull(systemClockModule2);
            return this;
        }

        private Builder() {
        }
    }

    public static final class UniversalComponentImpl implements UniversalComponent {
        private C8196HISPj7KHQ7 campaignCacheClientProvider;
        private C8196HISPj7KHQ7 developerListenerManagerProvider;
        private C8196HISPj7KHQ7 impressionStorageClientProvider;
        private C8196HISPj7KHQ7 protoMarshallerClientProvider;
        private C8196HISPj7KHQ7 providerInstallerProvider;
        private C8196HISPj7KHQ7 providesAnalyticsConnectorEventsProvider;
        private C8196HISPj7KHQ7 providesAnalyticsConnectorProvider;
        private C8196HISPj7KHQ7 providesAnalyticsEventsManagerProvider;
        private C8196HISPj7KHQ7 providesAppForegroundEventStreamProvider;
        private C8196HISPj7KHQ7 providesApplicationProvider;
        private C8196HISPj7KHQ7 providesBackgroundExecutorProvider;
        private C8196HISPj7KHQ7 providesBlockingExecutorProvider;
        private C8196HISPj7KHQ7 providesComputeSchedulerProvider;
        private C8196HISPj7KHQ7 providesGrpcChannelProvider;
        private C8196HISPj7KHQ7 providesIOSchedulerProvider;
        private C8196HISPj7KHQ7 providesLightWeightExecutorProvider;
        private C8196HISPj7KHQ7 providesMainThreadSchedulerProvider;
        private C8196HISPj7KHQ7 providesProgramaticContextualTriggerStreamProvider;
        private C8196HISPj7KHQ7 providesProgramaticContextualTriggersProvider;
        private C8196HISPj7KHQ7 providesProtoStorageClientForCampaignProvider;
        private C8196HISPj7KHQ7 providesProtoStorageClientForImpressionStoreProvider;
        private C8196HISPj7KHQ7 providesProtoStorageClientForLimiterStoreProvider;
        private C8196HISPj7KHQ7 providesServiceHostProvider;
        private C8196HISPj7KHQ7 providesSubsriberProvider;
        private C8196HISPj7KHQ7 providesSystemClockModuleProvider;
        private final RateLimitModule rateLimitModule;
        private C8196HISPj7KHQ7 rateLimiterClientProvider;
        private C8196HISPj7KHQ7 schedulersProvider;
        private final SystemClockModule systemClockModule;
        private final UniversalComponentImpl universalComponentImpl;

        private void initialize(GrpcChannelModule grpcChannelModule, SchedulerModule schedulerModule, ApplicationModule applicationModule, ForegroundFlowableModule foregroundFlowableModule, ProgrammaticContextualTriggerFlowableModule programmaticContextualTriggerFlowableModule, AnalyticsEventsModule analyticsEventsModule, ProtoStorageClientModule protoStorageClientModule, SystemClockModule systemClockModule2, RateLimitModule rateLimitModule2, AppMeasurementModule appMeasurementModule, ExecutorsModule executorsModule) {
            C8196HISPj7KHQ7 provider = DoubleCheck.provider(ApplicationModule_ProvidesApplicationFactory.create(applicationModule));
            this.providesApplicationProvider = provider;
            this.providerInstallerProvider = DoubleCheck.provider(ProviderInstaller_Factory.create(provider));
            C8196HISPj7KHQ7 provider2 = DoubleCheck.provider(GrpcChannelModule_ProvidesServiceHostFactory.create(grpcChannelModule));
            this.providesServiceHostProvider = provider2;
            this.providesGrpcChannelProvider = DoubleCheck.provider(GrpcChannelModule_ProvidesGrpcChannelFactory.create(grpcChannelModule, provider2));
            this.providesIOSchedulerProvider = DoubleCheck.provider(SchedulerModule_ProvidesIOSchedulerFactory.create(schedulerModule));
            this.providesComputeSchedulerProvider = DoubleCheck.provider(SchedulerModule_ProvidesComputeSchedulerFactory.create(schedulerModule));
            C8196HISPj7KHQ7 provider3 = DoubleCheck.provider(SchedulerModule_ProvidesMainThreadSchedulerFactory.create(schedulerModule));
            this.providesMainThreadSchedulerProvider = provider3;
            this.schedulersProvider = DoubleCheck.provider(Schedulers_Factory.create(this.providesIOSchedulerProvider, this.providesComputeSchedulerProvider, provider3));
            this.providesAppForegroundEventStreamProvider = DoubleCheck.provider(ForegroundFlowableModule_ProvidesAppForegroundEventStreamFactory.create(foregroundFlowableModule, this.providesApplicationProvider));
            this.providesProgramaticContextualTriggerStreamProvider = DoubleCheck.provider(ProgrammaticContextualTriggerFlowableModule_ProvidesProgramaticContextualTriggerStreamFactory.create(programmaticContextualTriggerFlowableModule));
            this.providesProgramaticContextualTriggersProvider = DoubleCheck.provider(ProgrammaticContextualTriggerFlowableModule_ProvidesProgramaticContextualTriggersFactory.create(programmaticContextualTriggerFlowableModule));
            C8196HISPj7KHQ7 provider4 = DoubleCheck.provider(AppMeasurementModule_ProvidesAnalyticsConnectorFactory.create(appMeasurementModule));
            this.providesAnalyticsConnectorProvider = provider4;
            C8196HISPj7KHQ7 provider5 = DoubleCheck.provider(AnalyticsEventsModule_ProvidesAnalyticsEventsManagerFactory.create(analyticsEventsModule, provider4));
            this.providesAnalyticsEventsManagerProvider = provider5;
            this.providesAnalyticsConnectorEventsProvider = DoubleCheck.provider(AnalyticsEventsModule_ProvidesAnalyticsConnectorEventsFactory.create(analyticsEventsModule, provider5));
            this.providesSubsriberProvider = DoubleCheck.provider(AppMeasurementModule_ProvidesSubsriberFactory.create(appMeasurementModule));
            this.providesProtoStorageClientForCampaignProvider = DoubleCheck.provider(ProtoStorageClientModule_ProvidesProtoStorageClientForCampaignFactory.create(protoStorageClientModule, this.providesApplicationProvider));
            SystemClockModule_ProvidesSystemClockModuleFactory create = SystemClockModule_ProvidesSystemClockModuleFactory.create(systemClockModule2);
            this.providesSystemClockModuleProvider = create;
            this.campaignCacheClientProvider = DoubleCheck.provider(CampaignCacheClient_Factory.create(this.providesProtoStorageClientForCampaignProvider, this.providesApplicationProvider, create));
            C8196HISPj7KHQ7 provider6 = DoubleCheck.provider(ProtoStorageClientModule_ProvidesProtoStorageClientForImpressionStoreFactory.create(protoStorageClientModule, this.providesApplicationProvider));
            this.providesProtoStorageClientForImpressionStoreProvider = provider6;
            this.impressionStorageClientProvider = DoubleCheck.provider(ImpressionStorageClient_Factory.create(provider6));
            this.protoMarshallerClientProvider = DoubleCheck.provider(ProtoMarshallerClient_Factory.create());
            C8196HISPj7KHQ7 provider7 = DoubleCheck.provider(ProtoStorageClientModule_ProvidesProtoStorageClientForLimiterStoreFactory.create(protoStorageClientModule, this.providesApplicationProvider));
            this.providesProtoStorageClientForLimiterStoreProvider = provider7;
            this.rateLimiterClientProvider = DoubleCheck.provider(RateLimiterClient_Factory.create(provider7, this.providesSystemClockModuleProvider));
            C8196HISPj7KHQ7 provider8 = DoubleCheck.provider(ExecutorsModule_ProvidesBackgroundExecutorFactory.create(executorsModule));
            this.providesBackgroundExecutorProvider = provider8;
            this.developerListenerManagerProvider = DoubleCheck.provider(ApplicationModule_DeveloperListenerManagerFactory.create(applicationModule, provider8));
            this.providesLightWeightExecutorProvider = DoubleCheck.provider(ExecutorsModule_ProvidesLightWeightExecutorFactory.create(executorsModule));
            this.providesBlockingExecutorProvider = DoubleCheck.provider(ExecutorsModule_ProvidesBlockingExecutorFactory.create(executorsModule));
        }

        public AnalyticsConnector analyticsConnector() {
            return (AnalyticsConnector) this.providesAnalyticsConnectorProvider.get();
        }

        public C7812HISPj7KHQ7 analyticsEventsFlowable() {
            return (C7812HISPj7KHQ7) this.providesAnalyticsConnectorEventsProvider.get();
        }

        public AnalyticsEventsManager analyticsEventsManager() {
            return (AnalyticsEventsManager) this.providesAnalyticsEventsManagerProvider.get();
        }

        public C7812HISPj7KHQ7 appForegroundEventFlowable() {
            return (C7812HISPj7KHQ7) this.providesAppForegroundEventStreamProvider.get();
        }

        public RateLimit appForegroundRateLimit() {
            return RateLimitModule_ProvidesAppForegroundRateLimitFactory.providesAppForegroundRateLimit(this.rateLimitModule);
        }

        public Application application() {
            return (Application) this.providesApplicationProvider.get();
        }

        public Executor blockingExecutor() {
            return (Executor) this.providesBlockingExecutorProvider.get();
        }

        public CampaignCacheClient campaignCacheClient() {
            return (CampaignCacheClient) this.campaignCacheClientProvider.get();
        }

        public Clock clock() {
            return SystemClockModule_ProvidesSystemClockModuleFactory.providesSystemClockModule(this.systemClockModule);
        }

        public DeveloperListenerManager developerListenerManager() {
            return (DeveloperListenerManager) this.developerListenerManagerProvider.get();
        }

        public Subscriber firebaseEventsSubscriber() {
            return (Subscriber) this.providesSubsriberProvider.get();
        }

        public C7553OooO00o gRPCChannel() {
            return (C7553OooO00o) this.providesGrpcChannelProvider.get();
        }

        public ImpressionStorageClient impressionStorageClient() {
            return (ImpressionStorageClient) this.impressionStorageClientProvider.get();
        }

        public Executor lightWeightExecutor() {
            return (Executor) this.providesLightWeightExecutorProvider.get();
        }

        public C7812HISPj7KHQ7 programmaticContextualTriggerFlowable() {
            return (C7812HISPj7KHQ7) this.providesProgramaticContextualTriggerStreamProvider.get();
        }

        public ProgramaticContextualTriggers programmaticContextualTriggers() {
            return (ProgramaticContextualTriggers) this.providesProgramaticContextualTriggersProvider.get();
        }

        public ProtoMarshallerClient protoMarshallerClient() {
            return (ProtoMarshallerClient) this.protoMarshallerClientProvider.get();
        }

        public ProviderInstaller providerInstaller() {
            return (ProviderInstaller) this.providerInstallerProvider.get();
        }

        public RateLimiterClient rateLimiterClient() {
            return (RateLimiterClient) this.rateLimiterClientProvider.get();
        }

        public Schedulers schedulers() {
            return (Schedulers) this.schedulersProvider.get();
        }

        private UniversalComponentImpl(GrpcChannelModule grpcChannelModule, SchedulerModule schedulerModule, ApplicationModule applicationModule, ForegroundFlowableModule foregroundFlowableModule, ProgrammaticContextualTriggerFlowableModule programmaticContextualTriggerFlowableModule, AnalyticsEventsModule analyticsEventsModule, ProtoStorageClientModule protoStorageClientModule, SystemClockModule systemClockModule2, RateLimitModule rateLimitModule2, AppMeasurementModule appMeasurementModule, ExecutorsModule executorsModule) {
            this.universalComponentImpl = this;
            this.systemClockModule = systemClockModule2;
            this.rateLimitModule = rateLimitModule2;
            initialize(grpcChannelModule, schedulerModule, applicationModule, foregroundFlowableModule, programmaticContextualTriggerFlowableModule, analyticsEventsModule, protoStorageClientModule, systemClockModule2, rateLimitModule2, appMeasurementModule, executorsModule);
        }
    }

    private DaggerUniversalComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}
