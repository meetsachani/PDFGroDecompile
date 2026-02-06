package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import com.inmobi.media.C5779d4;
import com.inmobi.media.C5877jc;
import com.inmobi.media.C5892kc;
import com.inmobi.media.C5934n9;
import com.inmobi.media.C5949o9;
import com.inmobi.media.C5974q4;
import com.inmobi.media.C6022tb;
import com.inmobi.media.C6036ub;
import com.inmobi.media.C6045v6;
import com.inmobi.media.H4;
import com.inmobi.media.U5;
import com.ironsource.z8;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Keep
public final class TelemetryConfig extends Config {
    @NotNull
    public static final C5892kc Companion = new C5892kc();
    public static final long DEFAULT_DEEPLINK_FALLBACK_INTERVAL = 1000;
    public static final boolean DEFAULT_DISABLE_GENERAL_EVENTS = false;
    public static final long DEFAULT_EVENT_TTL_SEC = 604800;
    public static final long DEFAULT_INGESTION_LATENCY_SEC = 86400;
    public static final boolean DEFAULT_IS_ENABLED = true;
    public static final boolean DEFAULT_LOG_ENABLED = false;
    public static final long DEFAULT_LOG_EXPIRY = 86400;
    /* access modifiers changed from: private */
    @NotNull
    public static final String DEFAULT_LOG_LEVEL = "ERROR";
    public static final int DEFAULT_LOG_MAX_RETRIES = 3;
    public static final long DEFAULT_LOG_RETRY_INTERVAL = 5000;
    public static final double DEFAULT_LOG_SAMPLING_FACTOR = 0.0d;
    @NotNull
    public static final String DEFAULT_LOG_URL = "https://log-activity.templates.inmobi.com/api/v1/ingest";
    public static final int DEFAULT_MAX_BATCH_SIZE = 20;
    public static final int DEFAULT_MAX_ENTRIES = 20;
    public static final int DEFAULT_MAX_EVENTS_TO_PERSIST = 1000;
    public static final int DEFAULT_MAX_RETRIES = 1;
    public static final int DEFAULT_MAX_TEMPLATE_EVENTS = 50;
    public static final int DEFAULT_MIN_BATCH_SIZE = 5;
    public static final long DEFAULT_PROCESSING_INTERVAL_SEC = 30;
    public static final long DEFAULT_REDIRECTION_INTERVAL = 1000;
    public static final long DEFAULT_RETRY_INTERVAL_SEC = 60;
    public static final double DEFAULT_SAMPLING_FACTOR = 0.0d;
    @NotNull
    public static final String DEFAULT_URL = "https://telemetry.sdk.inmobi.com/metrics";
    @H4
    private final String TAG = "TelemetryConfig";
    @NotNull
    private AssetReportingConfig assetReporting;
    @NotNull
    private Base base;
    private boolean disableAllGeneralEvents;
    private long eventTTL = DEFAULT_EVENT_TTL_SEC;
    @NotNull
    private LoggingConfig loggingConfig;
    @NotNull
    private LandingPageConfig lpConfig;
    private int maxEventsToPersist = 1000;
    private int maxRetryCount = 1;
    private int maxTemplateEvents = 50;
    @NotNull
    private C5949o9 networkType;
    @NotNull
    private List<String> priorityEvents;
    private long processingInterval = 30;
    private double samplingFactor;
    private boolean sendCrashEvents;
    @NotNull
    private String telemetryUrl = DEFAULT_URL;
    private long txLatency = 86400;

    @Keep
    public static final class AdTypeLoggingConfig {
        @NotNull
        private PlacementTypeLoggingConfig ab = new PlacementTypeLoggingConfig();
        @NotNull
        private PlacementTypeLoggingConfig nonAb = new PlacementTypeLoggingConfig();

        @NotNull
        public final PlacementTypeLoggingConfig getAb() {
            return this.ab;
        }

        @NotNull
        public final PlacementTypeLoggingConfig getNonAb() {
            return this.nonAb;
        }
    }

    @Keep
    public static final class AssetReportingConfig {
        private boolean gif;
        private boolean image;
        private boolean video;

        public final boolean getGif() {
            return this.gif;
        }

        public final boolean getImage() {
            return this.image;
        }

        public final boolean getVideo() {
            return this.video;
        }

        public final boolean isGifEnabled() {
            return this.gif;
        }

        public final boolean isImageEnabled() {
            return this.image;
        }

        public final boolean isVideoEnabled() {
            return this.video;
        }

        public final void setGif(boolean z) {
            this.gif = z;
        }

        public final void setImage(boolean z) {
            this.image = z;
        }

        public final void setVideo(boolean z) {
            this.video = z;
        }
    }

    @Keep
    public static final class Base {
        private boolean enabled = true;

        public final boolean getEnabled() {
            return this.enabled;
        }
    }

    @Keep
    public static final class LandingPageConfig {
        private int maxFunnelsToTrackPerAd = 10;
        private boolean nativeEnabled;

        public final int getMaxFunnelsToTrackPerAd() {
            return this.maxFunnelsToTrackPerAd;
        }

        public final boolean getNativeEnabled() {
            return this.nativeEnabled;
        }

        public final void setMaxFunnelsToTrackPerAd(int i) {
            this.maxFunnelsToTrackPerAd = i;
        }

        public final void setNativeEnabled(boolean z) {
            this.nativeEnabled = z;
        }
    }

    @Keep
    public static final class LoggingConfig {
        @NotNull
        private AdTypeLoggingConfig audio = new AdTypeLoggingConfig();
        @NotNull
        private AdTypeLoggingConfig banner = new AdTypeLoggingConfig();
        private boolean enabled;
        private long expiry = 86400;
        @NotNull
        private PlacementTypeLoggingConfig getToken = new PlacementTypeLoggingConfig();
        @NotNull
        private AdTypeLoggingConfig int_html = new AdTypeLoggingConfig();
        @NotNull
        private AdTypeLoggingConfig int_native = new AdTypeLoggingConfig();
        @NotNull
        private String loggingUrl = TelemetryConfig.DEFAULT_LOG_URL;
        private int maxNoOfEntries = 20;
        private int maxRetries = 3;
        @NotNull

        /* renamed from: native  reason: not valid java name */
        private AdTypeLoggingConfig f24native = new AdTypeLoggingConfig();
        private long retryInterval = 5000;

        @NotNull
        public final AdTypeLoggingConfig getAudio() {
            return this.audio;
        }

        @NotNull
        public final AdTypeLoggingConfig getBanner() {
            return this.banner;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final PlacementTypeLoggingConfig getGetToken() {
            return this.getToken;
        }

        @NotNull
        public final AdTypeLoggingConfig getInt_html() {
            return this.int_html;
        }

        @NotNull
        public final AdTypeLoggingConfig getInt_native() {
            return this.int_native;
        }

        @NotNull
        public final String getLoggingUrl() {
            return this.loggingUrl;
        }

        public final int getMaxNoOfEntries() {
            return this.maxNoOfEntries;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        @NotNull
        public final AdTypeLoggingConfig getNative() {
            return this.f24native;
        }

        public final long getRetryInterval() {
            return this.retryInterval;
        }
    }

    @Keep
    public static final class PlacementTypeLoggingConfig {
        @NotNull
        private String logLevel = TelemetryConfig.DEFAULT_LOG_LEVEL;
        private double samplePercent;

        public PlacementTypeLoggingConfig() {
            TelemetryConfig.Companion.getClass();
        }

        @NotNull
        public final String getLogLevel() {
            return this.logLevel;
        }

        public final double getSamplePercent() {
            return this.samplePercent;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TelemetryConfig(@Nullable String str) {
        super(str);
        Companion.getClass();
        this.priorityEvents = OooOO0O.o00o0O("ServerFill", "ServerNoFill", "ServerError", "AdLoadFailed", "AdLoadSuccessful", "BlockAutoRedirection", "AssetDownloaded", "CrashEventOccurred", "InvalidConfig", "ConfigFetched", "SdkInitialized", "AdGetSignalsFailed", "AdGetSignalsSucceeded", "AdShowFailed", "AdLoadCalled", "AdLoadDroppedAtSDK", "AdShowCalled", "AdShowSuccessful", "AdGetSignalsCalled", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "MUTTSuccess", "ParseSuccess", "WebViewLoadCalled", "PageStarted", "WebViewLoadFinished", "FireAdReady", "FireAdFailed", "TemplateEventDropped", "NetworkLoadLimitExceeded", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "browserOpenFailed", "landingsPageStarted", "landingsCompleteSuccess", "landingsCompleteFailed");
        this.base = new Base();
        this.networkType = new C5949o9();
        this.loggingConfig = new LoggingConfig();
        this.lpConfig = new LandingPageConfig();
        setDefaultNetworkConfig();
        this.assetReporting = getDefaultAssetReportingConfig();
    }

    private final AssetReportingConfig getDefaultAssetReportingConfig() {
        AssetReportingConfig assetReportingConfig = new AssetReportingConfig();
        assetReportingConfig.setVideo(true);
        assetReportingConfig.setImage(false);
        assetReportingConfig.setGif(false);
        return assetReportingConfig;
    }

    private final void setDefaultNetworkConfig() {
        C5949o9 o9Var = this.networkType;
        C5934n9 n9Var = new C5934n9();
        n9Var.a(60);
        n9Var.c(5);
        n9Var.b(20);
        o9Var.getClass();
        o9Var.wifi = n9Var;
        C5949o9 o9Var2 = this.networkType;
        C5934n9 n9Var2 = new C5934n9();
        n9Var2.a(60);
        n9Var2.c(5);
        n9Var2.b(20);
        o9Var2.getClass();
        o9Var2.others = n9Var2;
    }

    @NotNull
    public final AssetReportingConfig getAssetConfig() {
        return this.assetReporting;
    }

    public final boolean getEnabled() {
        return this.base.getEnabled();
    }

    @NotNull
    public final C5779d4 getEventConfig() {
        return new C5779d4(this.maxRetryCount, this.eventTTL, this.processingInterval, this.txLatency, getWifiConfig().b(), getWifiConfig().a(), getMobileConfig().b(), getMobileConfig().a(), getWifiConfig().c(), getMobileConfig().c());
    }

    @NotNull
    public final LoggingConfig getLoggingConfig() {
        return this.loggingConfig;
    }

    @NotNull
    public final LandingPageConfig getLpConfig() {
        return this.lpConfig;
    }

    public final int getMaxEventsToPersist() {
        return this.maxEventsToPersist;
    }

    public final int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public final int getMaxTemplateEvents() {
        return this.maxTemplateEvents;
    }

    @NotNull
    public final C5934n9 getMobileConfig() {
        C5934n9 n9Var = this.networkType.others;
        if (n9Var != null) {
            return n9Var;
        }
        C8255OooO0o0.Ooooo00("others");
        throw null;
    }

    @NotNull
    public final List<String> getPriorityEventsList() {
        return this.priorityEvents;
    }

    public final double getSamplingFactor() {
        return this.samplingFactor;
    }

    @NotNull
    public final String getTelemetryUrl() {
        return this.telemetryUrl;
    }

    @NotNull
    public String getType() {
        return "telemetry";
    }

    @NotNull
    public final String getUrl() {
        return this.telemetryUrl;
    }

    @NotNull
    public final C5934n9 getWifiConfig() {
        C5934n9 n9Var = this.networkType.wifi;
        if (n9Var != null) {
            return n9Var;
        }
        C8255OooO0o0.Ooooo00(z8.f5374b);
        throw null;
    }

    public final boolean isGeneralEventsDisabled() {
        return this.disableAllGeneralEvents;
    }

    public final boolean isSameAs(@NotNull TelemetryConfig telemetryConfig) {
        C8255OooO0o0.OooOOO0(telemetryConfig, "config");
        boolean z = (getAccountId$media_release() == null && telemetryConfig.getAccountId$media_release() == null) || (getAccountId$media_release() != null && C8337OooOOo0.o00Oo0(getAccountId$media_release(), telemetryConfig.getAccountId$media_release(), false));
        List<String> priorityEventsList = getPriorityEventsList();
        for (String contains : telemetryConfig.getPriorityEventsList()) {
            if (!priorityEventsList.contains(contains)) {
                return false;
            }
        }
        return z && C8255OooO0o0.OooO0o(telemetryConfig.telemetryUrl, this.telemetryUrl) && telemetryConfig.samplingFactor == this.samplingFactor && telemetryConfig.eventTTL == this.eventTTL && telemetryConfig.maxEventsToPersist == this.maxEventsToPersist && telemetryConfig.maxRetryCount == this.maxRetryCount && telemetryConfig.getAssetConfig().isImageEnabled() == getAssetConfig().isImageEnabled() && telemetryConfig.getAssetConfig().isGifEnabled() == getAssetConfig().isGifEnabled() && telemetryConfig.getAssetConfig().isVideoEnabled() == getAssetConfig().isVideoEnabled();
    }

    public boolean isValid() {
        if (C5974q4.a(this.telemetryUrl)) {
            return false;
        }
        long j = this.txLatency;
        if (j < this.processingInterval || j > this.eventTTL) {
            return false;
        }
        C5949o9 o9Var = this.networkType;
        int i = this.maxEventsToPersist;
        C5934n9 n9Var = o9Var.wifi;
        if (n9Var != null) {
            if (n9Var.a(i)) {
                C5934n9 n9Var2 = o9Var.others;
                if (n9Var2 != null) {
                    return n9Var2.a(i) && this.processingInterval > 0 && this.maxRetryCount >= 0 && this.txLatency > 0 && this.eventTTL > 0 && this.maxEventsToPersist > 0 && this.samplingFactor >= 0.0d;
                }
                C8255OooO0o0.Ooooo00("others");
                throw null;
            }
            return false;
        }
        C8255OooO0o0.Ooooo00(z8.f5374b);
        throw null;
    }

    public final void setTelemetryUrl(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.telemetryUrl = str;
    }

    public final boolean shouldSendCrashEvents() {
        return this.sendCrashEvents;
    }

    @NotNull
    public JSONObject toJson() {
        Companion.getClass();
        JSONObject a = new U5().a(new C6036ub("priorityEvents", TelemetryConfig.class), (C6022tb) new C6045v6(new C5877jc(), String.class)).a((Object) this);
        if (a != null) {
            return a;
        }
        C8255OooO0o0.OooOO0o(this.TAG, "TAG");
        return new JSONObject();
    }
}
