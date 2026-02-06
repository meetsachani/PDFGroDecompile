package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import com.inmobi.media.C5779d4;
import com.inmobi.media.C5808f3;
import com.inmobi.media.C5934n9;
import com.inmobi.media.C5949o9;
import com.inmobi.media.C5974q4;
import com.inmobi.media.H4;
import com.inmobi.media.U5;
import com.ironsource.z8;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Keep
public final class CrashConfig extends Config {
    @NotNull
    public static final C5808f3 Companion = new C5808f3();
    public static final long DEFAULT_ANR_WATCHDOG_INTERVAL = 4500;
    public static final long DEFAULT_APP_EXIT_REASON_WAIT_INTERVAL = 1000;
    public static final double DEFAULT_APP_EXIT_SAMPLING_PERCENT = 0.0d;
    public static final boolean DEFAULT_CATCH_ENABLED = false;
    public static final double DEFAULT_CATCH_SAMPLING_PERCENT = 0.0d;
    public static final boolean DEFAULT_CRASH_ENABLED = true;
    public static final double DEFAULT_CRASH_SAMPLING_PERCENT = 1.0d;
    public static final long DEFAULT_EVENT_TTL_SEC = 259200;
    public static final long DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL = 30000;
    public static final long DEFAULT_INGESTION_LATENCY_SEC = 86400;
    public static final int DEFAULT_MAX_BATCH_SIZE = 2;
    public static final int DEFAULT_MAX_EVENTS_TO_PERSIST = 50;
    public static final int DEFAULT_MAX_NO_OF_LINES = 200;
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int DEFAULT_MIN_BATCH_SIZE = 1;
    public static final long DEFAULT_PROCESSING_INTERVAL_SEC = 60;
    public static final long DEFAULT_RETRY_INTERVAL_SEC = 10;
    @NotNull
    public static final String DEFAULT_URL = "https://crash-metrics.sdk.inmobi.com/trace";
    public static final double DEFAULT_WATCHDOG_SAMPLING_PERCENT = 0.0d;
    @H4
    private final String TAG = "CrashConfig";
    @NotNull
    private ANRConfig anr = new ANRConfig();
    @NotNull
    private CatchConfig catchConfig = new CatchConfig();
    private boolean catchEnabled;
    @NotNull
    private CrashIncidentConfig crashConfig = new CrashIncidentConfig();
    private boolean crashEnabled = true;
    private long eventTTL = DEFAULT_EVENT_TTL_SEC;
    private int maxEventsToPersist = 50;
    private int maxRetryCount = 3;
    @NotNull
    private C5949o9 networkType = new C5949o9();
    private long processingInterval = 60;
    private long txLatency = 86400;
    @NotNull
    private String url = DEFAULT_URL;

    @Keep
    public static final class ANRConfig {
        @NotNull
        private AppExitReasonConfig appExitReason = new AppExitReasonConfig();
        @NotNull
        private WatchDogConfig watchdog = new WatchDogConfig();

        @NotNull
        public final AppExitReasonConfig getAppExitReason() {
            return this.appExitReason;
        }

        @NotNull
        public final WatchDogConfig getWatchdog() {
            return this.watchdog;
        }
    }

    @Keep
    public static final class AppExitReasonConfig {
        private boolean enabled;
        private long incidentWaitInterval = 1000;
        private long incompleteLogThresholdTime = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        private int maxNumberOfLines = 200;
        private boolean reportToLogs;
        private double samplingPercent;
        private boolean useForReporting;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getIncidentWaitInterval() {
            return this.incidentWaitInterval;
        }

        public final long getIncompleteLogThresholdTime() {
            return this.incompleteLogThresholdTime;
        }

        public final int getMaxNumberOfLines() {
            return this.maxNumberOfLines;
        }

        public final boolean getReportToLogs() {
            return this.reportToLogs;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }

        public final boolean getUseForReporting() {
            return this.useForReporting;
        }
    }

    @Keep
    public static final class CatchConfig {
        private boolean enabled;
        private double samplingPercent;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }
    }

    @Keep
    public static final class CrashIncidentConfig {
        private boolean enabled = true;
        private boolean reportOOMInfo;
        private boolean reportSessionInfo;
        private double samplingPercent = 1.0d;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final boolean getReportOOMInfo() {
            return this.reportOOMInfo;
        }

        public final boolean getReportSessionInfo() {
            return this.reportSessionInfo;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }
    }

    @Keep
    public static final class WatchDogConfig {
        private boolean enabled;
        private long interval = CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL;
        private double samplingPercent;
        private boolean useForReporting;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final long getInterval() {
            return this.interval;
        }

        public final double getSamplingPercent() {
            return this.samplingPercent;
        }

        public final boolean getUseForReporting() {
            return this.useForReporting;
        }
    }

    public CrashConfig(@Nullable String str) {
        super(str);
        setDefaultNetworkConfig();
    }

    private final void setDefaultNetworkConfig() {
        C5949o9 o9Var = this.networkType;
        C5934n9 n9Var = new C5934n9();
        n9Var.a(10);
        n9Var.c(1);
        n9Var.b(2);
        o9Var.getClass();
        o9Var.wifi = n9Var;
        C5949o9 o9Var2 = this.networkType;
        C5934n9 n9Var2 = new C5934n9();
        n9Var2.a(10);
        n9Var2.c(1);
        n9Var2.b(2);
        o9Var2.getClass();
        o9Var2.others = n9Var2;
    }

    @NotNull
    public final ANRConfig getANRConfig() {
        return this.anr;
    }

    @NotNull
    public final CatchConfig getCatchConfig() {
        return this.catchConfig;
    }

    @NotNull
    public final CrashIncidentConfig getCrashConfig() {
        return this.crashConfig;
    }

    @NotNull
    public final C5779d4 getEventConfig() {
        return new C5779d4(this.maxRetryCount, this.eventTTL, this.processingInterval, this.txLatency, getWifiConfig().b(), getWifiConfig().a(), getMobileConfig().b(), getMobileConfig().a(), getWifiConfig().c(), getMobileConfig().c());
    }

    public final long getEventTTL() {
        return this.eventTTL;
    }

    public final int getMaxEventsToPersist() {
        return this.maxEventsToPersist;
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
    public String getType() {
        return "crashReporting";
    }

    @NotNull
    public final String getUrl() {
        return this.url;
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

    public boolean isValid() {
        if (C5974q4.a(this.url)) {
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
                    return n9Var2.a(i) && this.processingInterval > 0 && this.maxRetryCount >= 0 && this.txLatency > 0 && this.eventTTL > 0 && this.maxEventsToPersist > 0;
                }
                C8255OooO0o0.Ooooo00("others");
                throw null;
            }
            return false;
        }
        C8255OooO0o0.Ooooo00(z8.f5374b);
        throw null;
    }

    @NotNull
    public JSONObject toJson() {
        Companion.getClass();
        JSONObject a = new U5().a((Object) this);
        if (a != null) {
            return a;
        }
        C8255OooO0o0.OooOO0o(this.TAG, "TAG");
        return new JSONObject();
    }
}
