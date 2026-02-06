package com.google.firebase.inappmessaging.display.internal.injection.components;

import android.app.Application;
import android.util.DisplayMetrics;
import com.google.firebase.inappmessaging.display.dagger.internal.DaggerGenerated;
import com.google.firebase.inappmessaging.display.dagger.internal.DoubleCheck;
import com.google.firebase.inappmessaging.display.dagger.internal.MapBuilder;
import com.google.firebase.inappmessaging.display.dagger.internal.Preconditions;
import com.google.firebase.inappmessaging.display.internal.BindingWrapperFactory;
import com.google.firebase.inappmessaging.display.internal.BindingWrapperFactory_Factory;
import com.google.firebase.inappmessaging.display.internal.FiamWindowManager;
import com.google.firebase.inappmessaging.display.internal.FiamWindowManager_Factory;
import com.google.firebase.inappmessaging.display.internal.injection.keys.LayoutConfigKey;
import com.google.firebase.inappmessaging.display.internal.injection.modules.ApplicationModule;
import com.google.firebase.inappmessaging.display.internal.injection.modules.ApplicationModule_ProvidesApplicationFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesBannerLandscapeLayoutConfigFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesBannerPortraitLayoutConfigFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesCardLandscapeConfigFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesCardPortraitConfigFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesDisplayMetricsFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesLandscapeImageLayoutConfigFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesModalLandscapeConfigFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesModalPortraitConfigFactory;
import com.google.firebase.inappmessaging.display.internal.injection.modules.InflaterConfigModule_ProvidesPortraitImageLayoutConfigFactory;
import java.util.Map;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@DaggerGenerated
public final class DaggerUniversalComponent {

    public static final class Builder {
        private ApplicationModule applicationModule;
        private InflaterConfigModule inflaterConfigModule;

        public Builder applicationModule(ApplicationModule applicationModule2) {
            this.applicationModule = (ApplicationModule) Preconditions.checkNotNull(applicationModule2);
            return this;
        }

        public UniversalComponent build() {
            Preconditions.checkBuilderRequirement(this.applicationModule, ApplicationModule.class);
            if (this.inflaterConfigModule == null) {
                this.inflaterConfigModule = new InflaterConfigModule();
            }
            return new UniversalComponentImpl(this.applicationModule, this.inflaterConfigModule);
        }

        public Builder inflaterConfigModule(InflaterConfigModule inflaterConfigModule2) {
            this.inflaterConfigModule = (InflaterConfigModule) Preconditions.checkNotNull(inflaterConfigModule2);
            return this;
        }

        private Builder() {
        }
    }

    public static final class UniversalComponentImpl implements UniversalComponent {
        private C8196HISPj7KHQ7 bindingWrapperFactoryProvider;
        private C8196HISPj7KHQ7 fiamWindowManagerProvider;
        private final InflaterConfigModule inflaterConfigModule;
        private C8196HISPj7KHQ7 providesApplicationProvider;
        private C8196HISPj7KHQ7 providesBannerLandscapeLayoutConfigProvider;
        private C8196HISPj7KHQ7 providesBannerPortraitLayoutConfigProvider;
        private C8196HISPj7KHQ7 providesCardLandscapeConfigProvider;
        private C8196HISPj7KHQ7 providesCardPortraitConfigProvider;
        private C8196HISPj7KHQ7 providesDisplayMetricsProvider;
        private C8196HISPj7KHQ7 providesLandscapeImageLayoutConfigProvider;
        private C8196HISPj7KHQ7 providesModalLandscapeConfigProvider;
        private C8196HISPj7KHQ7 providesModalPortraitConfigProvider;
        private C8196HISPj7KHQ7 providesPortraitImageLayoutConfigProvider;
        private final UniversalComponentImpl universalComponentImpl;

        private void initialize(ApplicationModule applicationModule, InflaterConfigModule inflaterConfigModule2) {
            this.providesApplicationProvider = DoubleCheck.provider(ApplicationModule_ProvidesApplicationFactory.create(applicationModule));
            this.fiamWindowManagerProvider = DoubleCheck.provider(FiamWindowManager_Factory.create());
            this.bindingWrapperFactoryProvider = DoubleCheck.provider(BindingWrapperFactory_Factory.create(this.providesApplicationProvider));
            InflaterConfigModule_ProvidesDisplayMetricsFactory create = InflaterConfigModule_ProvidesDisplayMetricsFactory.create(inflaterConfigModule2, this.providesApplicationProvider);
            this.providesDisplayMetricsProvider = create;
            this.providesPortraitImageLayoutConfigProvider = InflaterConfigModule_ProvidesPortraitImageLayoutConfigFactory.create(inflaterConfigModule2, create);
            this.providesLandscapeImageLayoutConfigProvider = InflaterConfigModule_ProvidesLandscapeImageLayoutConfigFactory.create(inflaterConfigModule2, this.providesDisplayMetricsProvider);
            this.providesModalLandscapeConfigProvider = InflaterConfigModule_ProvidesModalLandscapeConfigFactory.create(inflaterConfigModule2, this.providesDisplayMetricsProvider);
            this.providesModalPortraitConfigProvider = InflaterConfigModule_ProvidesModalPortraitConfigFactory.create(inflaterConfigModule2, this.providesDisplayMetricsProvider);
            this.providesCardLandscapeConfigProvider = InflaterConfigModule_ProvidesCardLandscapeConfigFactory.create(inflaterConfigModule2, this.providesDisplayMetricsProvider);
            this.providesCardPortraitConfigProvider = InflaterConfigModule_ProvidesCardPortraitConfigFactory.create(inflaterConfigModule2, this.providesDisplayMetricsProvider);
            this.providesBannerPortraitLayoutConfigProvider = InflaterConfigModule_ProvidesBannerPortraitLayoutConfigFactory.create(inflaterConfigModule2, this.providesDisplayMetricsProvider);
            this.providesBannerLandscapeLayoutConfigProvider = InflaterConfigModule_ProvidesBannerLandscapeLayoutConfigFactory.create(inflaterConfigModule2, this.providesDisplayMetricsProvider);
        }

        public DisplayMetrics displayMetrics() {
            return InflaterConfigModule_ProvidesDisplayMetricsFactory.providesDisplayMetrics(this.inflaterConfigModule, (Application) this.providesApplicationProvider.get());
        }

        public FiamWindowManager fiamWindowManager() {
            return (FiamWindowManager) this.fiamWindowManagerProvider.get();
        }

        public BindingWrapperFactory inflaterClient() {
            return (BindingWrapperFactory) this.bindingWrapperFactoryProvider.get();
        }

        public Map<String, C8196HISPj7KHQ7> myKeyStringMap() {
            return MapBuilder.newMapBuilder(8).put(LayoutConfigKey.IMAGE_ONLY_PORTRAIT, this.providesPortraitImageLayoutConfigProvider).put(LayoutConfigKey.IMAGE_ONLY_LANDSCAPE, this.providesLandscapeImageLayoutConfigProvider).put(LayoutConfigKey.MODAL_LANDSCAPE, this.providesModalLandscapeConfigProvider).put(LayoutConfigKey.MODAL_PORTRAIT, this.providesModalPortraitConfigProvider).put(LayoutConfigKey.CARD_LANDSCAPE, this.providesCardLandscapeConfigProvider).put(LayoutConfigKey.CARD_PORTRAIT, this.providesCardPortraitConfigProvider).put(LayoutConfigKey.BANNER_PORTRAIT, this.providesBannerPortraitLayoutConfigProvider).put(LayoutConfigKey.BANNER_LANDSCAPE, this.providesBannerLandscapeLayoutConfigProvider).build();
        }

        public Application providesApplication() {
            return (Application) this.providesApplicationProvider.get();
        }

        private UniversalComponentImpl(ApplicationModule applicationModule, InflaterConfigModule inflaterConfigModule2) {
            this.universalComponentImpl = this;
            this.inflaterConfigModule = inflaterConfigModule2;
            initialize(applicationModule, inflaterConfigModule2);
        }
    }

    private DaggerUniversalComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}
