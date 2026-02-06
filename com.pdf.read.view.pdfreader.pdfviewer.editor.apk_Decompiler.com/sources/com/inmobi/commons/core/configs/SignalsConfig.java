package com.inmobi.commons.core.configs;

import android.webkit.URLUtil;
import androidx.annotation.Keep;
import com.inmobi.media.H4;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Keep
public final class SignalsConfig extends Config {
    @NotNull
    public static final f Companion = new f();
    @H4
    private final String TAG = "SignalsConfig";
    @Nullable
    private JSONObject ext;
    @NotNull
    private IceConfig ice = new IceConfig();
    @NotNull
    private String kA = "wWFMAWbSEtvl5VxZbQGMK7";
    @NotNull
    private NovatiqConfig novatiqConfig = new NovatiqConfig();
    @NotNull
    private PublisherConfig publisher = new PublisherConfig();
    @NotNull
    private Purchases purchases = new Purchases();
    @NotNull
    private SessionConfig session = new SessionConfig();
    @NotNull
    private UnifiedIdServiceConfig unifiedIdServiceConfig = new UnifiedIdServiceConfig();
    private int vAK = 1;

    @Keep
    public static final class CellIceConfig {
        private boolean cce;
        private int cof;
        private boolean vce;

        public final boolean getCce() {
            return this.cce;
        }

        public final int getCof() {
            return this.cof;
        }

        public final boolean getVce() {
            return this.vce;
        }

        public final void setCce(boolean z) {
            this.cce = z;
        }

        public final void setCof(int i) {
            this.cof = i;
        }

        public final void setVce(boolean z) {
            this.vce = z;
        }
    }

    @Keep
    public static final class IceConfig {
        @NotNull
        private CellIceConfig c = new CellIceConfig();
        private boolean locationEnabled;
        private boolean sessionEnabled;

        public final int getCellOperatorFlag() {
            return this.c.getCof();
        }

        public final boolean isConnectedCellTowerEnabled() {
            return this.c.getCce();
        }

        public final boolean isLocationEnabled() {
            return this.locationEnabled;
        }

        public final boolean isSessionEnabled() {
            return this.sessionEnabled;
        }

        public final boolean isValid() {
            return getCellOperatorFlag() >= 0;
        }

        public final boolean isVisibleCellTowerEnabled() {
            return this.c.getVce();
        }
    }

    @Keep
    public static final class NovatiqConfig {
        @NotNull
        private String beaconUrl = "https://spadsync.com/sync";
        @NotNull
        private List<String> carrierNames = EmptyList.INSTANCE;
        private boolean isNovatiqEnabled = true;

        @NotNull
        public final String getBeaconUrl() {
            return this.beaconUrl;
        }

        @NotNull
        public final List<String> getCarrierNames() {
            return this.carrierNames;
        }

        public final boolean isNovatiqEnabled() {
            return this.isNovatiqEnabled;
        }
    }

    @Keep
    public static final class PublisherConfig {
        @NotNull
        private final Map<String, String> adSpecificKeys = new LinkedHashMap();
        private final boolean enableAB;
        private final boolean enableMCO;
        @NotNull
        private final Map<String, String> generalKeys = new LinkedHashMap();
        private final int payloadSize = 1500;

        @NotNull
        public final Map<String, String> getAdSpecificKeys() {
            return this.adSpecificKeys;
        }

        public final boolean getEnableAB() {
            return this.enableAB;
        }

        public final boolean getEnableMCO() {
            return this.enableMCO;
        }

        @NotNull
        public final Map<String, String> getGeneralKeys() {
            return this.generalKeys;
        }

        public final int getPayloadSize() {
            return this.payloadSize;
        }
    }

    @Keep
    public static final class Purchases {
        private boolean inapp;
        @NotNull
        private List<String> versionList = OooOO0O.o00Ooo("7.0.0", "7.1.0", "7.1.1");

        public final boolean getInapp() {
            return this.inapp;
        }

        @NotNull
        public final List<String> getVersionList() {
            return this.versionList;
        }

        public final void setInapp(boolean z) {
            this.inapp = z;
        }

        public final void setVersionList(@NotNull List<String> list) {
            C8255OooO0o0.OooOOO0(list, "<set-?>");
            this.versionList = list;
        }
    }

    @Keep
    public static final class SessionConfig {
        @NotNull
        private List<Integer> control = OooOO0O.o00Ooo(0, 1, 2, 3, 4, 5, 6);

        @NotNull
        public final List<Integer> getSigControlList() {
            return this.control;
        }
    }

    @Keep
    public static final class UnifiedIdServiceConfig {
        private boolean enabled;
        private int maxRetries;
        private int retryInterval;
        private int timeout = 10;
        @NotNull
        private String url = "https://unif-id.ssp.inmobi.com/fetch";

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getRetryInterval() {
            return this.retryInterval;
        }

        public final int getTimeout() {
            return this.timeout;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final boolean isEnabled() {
            return this.enabled;
        }

        public final boolean isValid() {
            return URLUtil.isValidUrl(this.url) && this.maxRetries >= 0 && this.timeout >= 0 && this.retryInterval >= 0;
        }

        public final void setMaxRetries(int i) {
            this.maxRetries = i;
        }

        public final void setRetryInterval(int i) {
            this.retryInterval = i;
        }

        public final void setTimeout(int i) {
            this.timeout = i;
        }

        public final void setUrl(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.url = str;
        }
    }

    public SignalsConfig(@Nullable String str) {
        super(str);
    }

    @NotNull
    public final String getAK() {
        return this.kA;
    }

    public final int getAKV() {
        return this.vAK;
    }

    @Nullable
    public final JSONObject getExt() {
        return this.ext;
    }

    @NotNull
    public final IceConfig getIceConfig() {
        return this.ice;
    }

    @NotNull
    public final NovatiqConfig getNovatiqConfig() {
        return this.novatiqConfig;
    }

    @NotNull
    public final PublisherConfig getPublisherConfig() {
        return this.publisher;
    }

    @NotNull
    public final Purchases getPurchases() {
        return this.purchases;
    }

    @NotNull
    public final SessionConfig getSessionConfig() {
        return this.session;
    }

    @NotNull
    public String getType() {
        return "signals";
    }

    @NotNull
    public final UnifiedIdServiceConfig getUnifiedIdServiceConfig() {
        return this.unifiedIdServiceConfig;
    }

    public boolean isValid() {
        return this.ice.isValid() && this.unifiedIdServiceConfig.isValid();
    }

    public final void setPurchases(@NotNull Purchases purchases2) {
        C8255OooO0o0.OooOOO0(purchases2, "<set-?>");
        this.purchases = purchases2;
    }

    @NotNull
    public JSONObject toJson() {
        Companion.getClass();
        JSONObject a = f.a().a((Object) this);
        if (a != null) {
            return a;
        }
        C8255OooO0o0.OooOO0o(this.TAG, "TAG");
        return new JSONObject();
    }
}
