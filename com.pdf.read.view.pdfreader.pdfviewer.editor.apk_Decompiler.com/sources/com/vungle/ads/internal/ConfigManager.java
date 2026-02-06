package com.vungle.ads.internal;

import android.content.Context;
import android.net.Uri;
import com.vungle.ads.InvalidEndpointError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.net.UnknownHostException;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO00oO0.C7482OooooOo;
import oOOO0O0O.oO00oO0.C7485OoooooO;
import oOOO0O0O.oO00oO0.C7497o00o0O;
import oOOO0O0O.oO00oO0.C7498o00oO0o;
import oOOO0O0O.oO00oO0.o000000;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0.o000OOo;
import oOOO0O0O.oO00oO0.o0OO00O;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOO0O.OooO0OO;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import oOOO0O0O.oO0OoooO.C8042OooO0Oo;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ConfigManager {
    private static final int CONFIG_ALL_DATA = 2;
    private static final int CONFIG_LAST_VALIDATED_TIMESTAMP_ONLY = 1;
    public static final long CONFIG_LAST_VALIDATE_TS_DEFAULT = -1;
    private static final int CONFIG_NOT_AVAILABLE = 0;
    private static final int DEFAULT_SESSION_TIMEOUT_SECONDS = 900;
    private static final int DEFAULT_SIGNALS_SESSION_TIMEOUT_SECONDS = 1800;
    @NotNull
    public static final ConfigManager INSTANCE = new ConfigManager();
    @NotNull
    public static final String TAG = "ConfigManager";
    private static String applicationId;
    @Nullable
    private static o000000 config;
    @Nullable
    private static String configExt;
    @Nullable
    private static C7497o00o0O endpoints;
    @NotNull
    private static final C8639Wja3o2vx62 json = C8626OooO0Oo.HISPj7KHQ7(ConfigManager$json$1.INSTANCE);
    @Nullable
    private static List<o0000O00> placements;

    private ConfigManager() {
    }

    /* renamed from: fetchConfigAsync$lambda-0  reason: not valid java name */
    private static final VungleApiClient m4337fetchConfigAsync$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (VungleApiClient) sJowARcXwM.getValue();
    }

    /* renamed from: initWithConfig$lambda-2  reason: not valid java name */
    private static final C8033Wja3o2vx62 m4338initWithConfig$lambda2(C8218SJowARcXwM sJowARcXwM) {
        return (C8033Wja3o2vx62) sJowARcXwM.getValue();
    }

    /* renamed from: initWithConfig$lambda-4  reason: not valid java name */
    private static final VungleApiClient m4339initWithConfig$lambda4(C8218SJowARcXwM sJowARcXwM) {
        return (VungleApiClient) sJowARcXwM.getValue();
    }

    /* renamed from: initWithConfig$lambda-5  reason: not valid java name */
    private static final C7768HISPj7KHQ7 m4340initWithConfig$lambda5(C8218SJowARcXwM sJowARcXwM) {
        return (C7768HISPj7KHQ7) sJowARcXwM.getValue();
    }

    public static /* synthetic */ void initWithConfig$vungle_ads_release$default(ConfigManager configManager, Context context, o000000 o000000, boolean z, C7843OoooO ooooO, int i, Object obj) {
        if ((i & 8) != 0) {
            ooooO = null;
        }
        configManager.initWithConfig$vungle_ads_release(context, o000000, z, ooooO);
    }

    /* renamed from: updateConfigExtension$lambda-1  reason: not valid java name */
    private static final C8033Wja3o2vx62 m4341updateConfigExtension$lambda1(C8218SJowARcXwM sJowARcXwM) {
        return (C8033Wja3o2vx62) sJowARcXwM.getValue();
    }

    public static /* synthetic */ boolean validateEndpoints$vungle_ads_release$default(ConfigManager configManager, C7497o00o0O o00o0o, int i, Object obj) {
        if ((i & 1) != 0) {
            o00o0o = endpoints;
        }
        return configManager.validateEndpoints$vungle_ads_release(o00o0o);
    }

    public final long afterClickDuration() {
        C7482OooooOo autoRedirect;
        Long afterClickDuration;
        o000000 o000000 = config;
        if (o000000 == null || (autoRedirect = o000000.getAutoRedirect()) == null || (afterClickDuration = autoRedirect.getAfterClickDuration()) == null) {
            return Long.MAX_VALUE;
        }
        return afterClickDuration.longValue();
    }

    public final boolean allowAutoRedirects() {
        C7482OooooOo autoRedirect;
        Boolean allowAutoRedirect;
        o000000 o000000 = config;
        if (o000000 == null || (autoRedirect = o000000.getAutoRedirect()) == null || (allowAutoRedirect = autoRedirect.getAllowAutoRedirect()) == null) {
            return false;
        }
        return allowAutoRedirect.booleanValue();
    }

    public final int checkConfigPayload$vungle_ads_release(@Nullable o000000 o000000) {
        if (o000000 == null || o000000.getConfigLastValidatedTimestamp() == null) {
            return 0;
        }
        Long configLastValidatedTimestamp = o000000.getConfigLastValidatedTimestamp();
        if (configLastValidatedTimestamp != null && configLastValidatedTimestamp.longValue() == -1) {
            return 0;
        }
        return o000000.getEndpoints() == null ? 1 : 2;
    }

    public final void clearConfig$vungle_ads_release() {
        endpoints = null;
        placements = null;
        config = null;
    }

    public final long configLastValidatedTimestamp() {
        Long configLastValidatedTimestamp;
        o000000 o000000 = config;
        if (o000000 == null || (configLastValidatedTimestamp = o000000.getConfigLastValidatedTimestamp()) == null) {
            return -1;
        }
        return configLastValidatedTimestamp.longValue();
    }

    public final void fetchConfigAsync$vungle_ads_release(@NotNull Context context, @NotNull Function1<? super Boolean, Unit> function1) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(function1, "onComplete");
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        try {
            C8038HISPj7KHQ7 config2 = m4337fetchConfigAsync$lambda0(HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new ConfigManager$fetchConfigAsync$$inlined$inject$1(context))).config();
            if (config2 != null) {
                ((C8042OooO0Oo) config2).enqueue(new OooO0OO(function1, context));
            }
        } catch (Throwable th) {
            if (th instanceof UnknownHostException ? true : th instanceof SecurityException) {
                new NetworkUnreachable(OooOOO0.OooO0o0(th, new StringBuilder("Config unknown: "))).logErrorNoReturnValue$vungle_ads_release();
            } else {
                new NetworkUnreachable(OooOOO0.OooO0o0(th, new StringBuilder("Config: "))).logErrorNoReturnValue$vungle_ads_release();
            }
            function1.invoke(Boolean.FALSE);
        }
    }

    public final boolean fpdEnabled() {
        Boolean fpdEnabled;
        o000000 o000000 = config;
        if (o000000 == null || (fpdEnabled = o000000.getFpdEnabled()) == null) {
            return true;
        }
        return fpdEnabled.booleanValue();
    }

    @NotNull
    public final String getAdsEndpoint() {
        C7497o00o0O o00o0o = endpoints;
        String str = null;
        String adsEndpoint = o00o0o != null ? o00o0o.getAdsEndpoint() : null;
        if (!(adsEndpoint == null || adsEndpoint.length() == 0)) {
            str = adsEndpoint;
        }
        return str == null ? C7804OooO0Oo.DEFAULT_ADS_ENDPOINT : str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r8 = r8.getRefreshTime();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO00oO0.o000000 getCachedConfig(@org.jetbrains.annotations.NotNull oOOO0O0O.oO0OooOo.C8033Wja3o2vx62 r7, @org.jetbrains.annotations.NotNull java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "ConfigManager"
            java.lang.String r1 = "filePreferences"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)
            java.lang.String r1 = "appId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)
            r1 = 0
            java.lang.String r2 = "config_app_id"
            java.lang.String r2 = r7.getString(r2)     // Catch:{ Exception -> 0x005a }
            if (r2 == 0) goto L_0x0078
            int r3 = r2.length()     // Catch:{ Exception -> 0x005a }
            if (r3 != 0) goto L_0x001c
            goto L_0x0078
        L_0x001c:
            boolean r8 = r2.equalsIgnoreCase(r8)     // Catch:{ Exception -> 0x005a }
            if (r8 != 0) goto L_0x0023
            goto L_0x0078
        L_0x0023:
            java.lang.String r8 = "config_response"
            java.lang.String r8 = r7.getString(r8)     // Catch:{ Exception -> 0x005a }
            if (r8 == 0) goto L_0x0077
            java.lang.String r2 = "config_update_time"
            r3 = 0
            long r2 = r7.getLong(r2, r3)     // Catch:{ Exception -> 0x005a }
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r7 = json     // Catch:{ Exception -> 0x005a }
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r4 = r7.DxDJysLV5r()     // Catch:{ Exception -> 0x005a }
            java.lang.Class<oOOO0O0O.oO00oO0.o000000> r5 = oOOO0O0O.oO00oO0.o000000.class
            oOOO0O0O.oO0oOO0O.OooOOO r5 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r5)     // Catch:{ Exception -> 0x005a }
            kotlinx.serialization.KSerializer r4 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoo(r4, r5)     // Catch:{ Exception -> 0x005a }
            java.lang.Object r7 = r7.HISPj7KHQ7(r8, r4)     // Catch:{ Exception -> 0x005a }
            oOOO0O0O.oO00oO0.o000000 r7 = (oOOO0O0O.oO00oO0.o000000) r7     // Catch:{ Exception -> 0x005a }
            oOOO0O0O.oO00oO0.o00O0O r8 = r7.getConfigSettings()     // Catch:{ Exception -> 0x005a }
            if (r8 == 0) goto L_0x005c
            java.lang.Long r8 = r8.getRefreshTime()     // Catch:{ Exception -> 0x005a }
            if (r8 == 0) goto L_0x005c
            long r4 = r8.longValue()     // Catch:{ Exception -> 0x005a }
            goto L_0x005e
        L_0x005a:
            r7 = move-exception
            goto L_0x0080
        L_0x005c:
            r4 = -1
        L_0x005e:
            long r4 = r4 + r2
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x005a }
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 >= 0) goto L_0x006f
            oOOO0O0O.oO0OO00O.OooO0oo r7 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ Exception -> 0x005a }
            java.lang.String r8 = "cache config expired. re-config"
            r7.w(r0, r8)     // Catch:{ Exception -> 0x005a }
            return r1
        L_0x006f:
            oOOO0O0O.oO0OO00O.OooO0oo r8 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ Exception -> 0x005a }
            java.lang.String r2 = "use cache config."
            r8.w(r0, r2)     // Catch:{ Exception -> 0x005a }
            return r7
        L_0x0077:
            return r1
        L_0x0078:
            oOOO0O0O.oO0OO00O.OooO0oo r7 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ Exception -> 0x005a }
            java.lang.String r8 = "app id mismatch, re-config"
            r7.w(r0, r8)     // Catch:{ Exception -> 0x005a }
            return r1
        L_0x0080:
            oOOO0O0O.oO0OO00O.OooO0oo r8 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error while parsing cached config: "
            r2.<init>(r3)
            java.lang.String r7 = r7.getMessage()
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r8.e(r0, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.getCachedConfig(oOOO0O0O.oO0OooOo.Wja3o2vx62, java.lang.String):oOOO0O0O.oO00oO0.o000000");
    }

    public final int getCleverCacheDiskPercentage() {
        C7485OoooooO cleverCache;
        Integer diskPercentage;
        o000000 o000000 = config;
        if (o000000 == null || (cleverCache = o000000.getCleverCache()) == null || (diskPercentage = cleverCache.getDiskPercentage()) == null) {
            return 3;
        }
        return diskPercentage.intValue();
    }

    public final long getCleverCacheDiskSize() {
        C7485OoooooO cleverCache;
        Long diskSize;
        o000000 o000000 = config;
        if (o000000 == null || (cleverCache = o000000.getCleverCache()) == null || (diskSize = cleverCache.getDiskSize()) == null) {
            return 1048576000;
        }
        long j = (long) 1024;
        return diskSize.longValue() * j * j;
    }

    @NotNull
    public final String getConfigExtension() {
        String str = configExt;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getErrorLoggingEndpoint() {
        C7497o00o0O o00o0o = endpoints;
        String str = null;
        String errorLogsEndpoint = o00o0o != null ? o00o0o.getErrorLogsEndpoint() : null;
        if (!(errorLogsEndpoint == null || errorLogsEndpoint.length() == 0)) {
            str = errorLogsEndpoint;
        }
        return str == null ? C7804OooO0Oo.DEFAULT_ERROR_LOGS_ENDPOINT : str;
    }

    @Nullable
    public final String getGDPRButtonAccept() {
        o000OOo userPrivacy;
        C7498o00oO0o gdpr;
        o000000 o000000 = config;
        if (o000000 == null || (userPrivacy = o000000.getUserPrivacy()) == null || (gdpr = userPrivacy.getGdpr()) == null) {
            return null;
        }
        return gdpr.getButtonAccept();
    }

    @Nullable
    public final String getGDPRButtonDeny() {
        o000OOo userPrivacy;
        C7498o00oO0o gdpr;
        o000000 o000000 = config;
        if (o000000 == null || (userPrivacy = o000000.getUserPrivacy()) == null || (gdpr = userPrivacy.getGdpr()) == null) {
            return null;
        }
        return gdpr.getButtonDeny();
    }

    @Nullable
    public final String getGDPRConsentMessage() {
        o000OOo userPrivacy;
        C7498o00oO0o gdpr;
        o000000 o000000 = config;
        if (o000000 == null || (userPrivacy = o000000.getUserPrivacy()) == null || (gdpr = userPrivacy.getGdpr()) == null) {
            return null;
        }
        return gdpr.getConsentMessage();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
        r0 = (r0 = (r0 = r0.getUserPrivacy()).getGdpr()).getConsentMessageVersion();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getGDPRConsentMessageVersion() {
        /*
            r1 = this;
            oOOO0O0O.oO00oO0.o000000 r0 = config
            if (r0 == 0) goto L_0x0016
            oOOO0O0O.oO00oO0.o000OOo r0 = r0.getUserPrivacy()
            if (r0 == 0) goto L_0x0016
            oOOO0O0O.oO00oO0.o00oO0o r0 = r0.getGdpr()
            if (r0 == 0) goto L_0x0016
            java.lang.String r0 = r0.getConsentMessageVersion()
            if (r0 != 0) goto L_0x0018
        L_0x0016:
            java.lang.String r0 = ""
        L_0x0018:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.getGDPRConsentMessageVersion():java.lang.String");
    }

    @Nullable
    public final String getGDPRConsentTitle() {
        o000OOo userPrivacy;
        C7498o00oO0o gdpr;
        o000000 o000000 = config;
        if (o000000 == null || (userPrivacy = o000000.getUserPrivacy()) == null || (gdpr = userPrivacy.getGdpr()) == null) {
            return null;
        }
        return gdpr.getConsentTitle();
    }

    public final boolean getGDPRIsCountryDataProtected() {
        o000OOo userPrivacy;
        C7498o00oO0o gdpr;
        Boolean isCountryDataProtected;
        o000000 o000000 = config;
        if (o000000 == null || (userPrivacy = o000000.getUserPrivacy()) == null || (gdpr = userPrivacy.getGdpr()) == null || (isCountryDataProtected = gdpr.isCountryDataProtected()) == null) {
            return false;
        }
        return isCountryDataProtected.booleanValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = (r0 = r0.getLogMetricsSettings()).getErrorLogLevel();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int getLogLevel() {
        /*
            r1 = this;
            oOOO0O0O.oO00oO0.o000000 r0 = config
            if (r0 == 0) goto L_0x0015
            oOOO0O0O.oO00oO0.o0OO00O r0 = r0.getLogMetricsSettings()
            if (r0 == 0) goto L_0x0015
            java.lang.Integer r0 = r0.getErrorLogLevel()
            if (r0 == 0) goto L_0x0015
            int r0 = r0.intValue()
            goto L_0x001b
        L_0x0015:
            com.vungle.ads.AnalyticsClient$LogLevel r0 = com.vungle.ads.AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_ERROR
            int r0 = r0.getLevel()
        L_0x001b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.getLogLevel():int");
    }

    public final boolean getMetricsEnabled() {
        o0OO00O logMetricsSettings;
        Boolean metricsEnabled;
        o000000 o000000 = config;
        if (o000000 == null || (logMetricsSettings = o000000.getLogMetricsSettings()) == null || (metricsEnabled = logMetricsSettings.getMetricsEnabled()) == null) {
            return false;
        }
        return metricsEnabled.booleanValue();
    }

    @NotNull
    public final String getMetricsEndpoint() {
        C7497o00o0O o00o0o = endpoints;
        String str = null;
        String metricsEndpoint = o00o0o != null ? o00o0o.getMetricsEndpoint() : null;
        if (!(metricsEndpoint == null || metricsEndpoint.length() == 0)) {
            str = metricsEndpoint;
        }
        return str == null ? C7804OooO0Oo.DEFAULT_METRICS_ENDPOINT : str;
    }

    @Nullable
    public final String getMraidEndpoint() {
        C7497o00o0O o00o0o = endpoints;
        if (o00o0o != null) {
            return o00o0o.getMraidEndpoint();
        }
        return null;
    }

    @NotNull
    public final String getMraidJsVersion() {
        String mraidEndpoint = getMraidEndpoint();
        if (mraidEndpoint != null) {
            String str = "mraid_" + Uri.parse(mraidEndpoint).getLastPathSegment();
            return str == null ? "mraid_1" : str;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: oOOO0O0O.oO00oO0.o0000O00} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: oOOO0O0O.oO00oO0.o0000O00} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: oOOO0O0O.oO00oO0.o0000O00} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: oOOO0O0O.oO00oO0.o0000O00} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO00oO0.o0000O00 getPlacement(@org.jetbrains.annotations.Nullable java.lang.String r5) {
        /*
            r4 = this;
            java.util.List<oOOO0O0O.oO00oO0.o0000O00> r0 = placements
            r1 = 0
            if (r0 == 0) goto L_0x0025
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x000b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0023
            java.lang.Object r2 = r0.next()
            r3 = r2
            oOOO0O0O.oO00oO0.o0000O00 r3 = (oOOO0O0O.oO00oO0.o0000O00) r3
            java.lang.String r3 = r3.getReferenceId()
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r5)
            if (r3 == 0) goto L_0x000b
            r1 = r2
        L_0x0023:
            oOOO0O0O.oO00oO0.o0000O00 r1 = (oOOO0O0O.oO00oO0.o0000O00) r1
        L_0x0025:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.getPlacement(java.lang.String):oOOO0O0O.oO00oO0.o0000O00");
    }

    @Nullable
    public final String getRiEndpoint() {
        C7497o00o0O o00o0o = endpoints;
        if (o00o0o != null) {
            return o00o0o.getRiEndpoint();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getSessionTimeout();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long getSessionTimeout() {
        /*
            r4 = this;
            oOOO0O0O.oO00oO0.o000000 r0 = config
            if (r0 == 0) goto L_0x000f
            java.lang.Integer r0 = r0.getSessionTimeout()
            if (r0 == 0) goto L_0x000f
            int r0 = r0.intValue()
            goto L_0x0011
        L_0x000f:
            r0 = 900(0x384, float:1.261E-42)
        L_0x0011:
            long r0 = (long) r0
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.getSessionTimeout():long");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getSignalSessionTimeout();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long getSignalsSessionTimeout() {
        /*
            r4 = this;
            oOOO0O0O.oO00oO0.o000000 r0 = config
            if (r0 == 0) goto L_0x000f
            java.lang.Integer r0 = r0.getSignalSessionTimeout()
            if (r0 == 0) goto L_0x000f
            int r0 = r0.intValue()
            goto L_0x0011
        L_0x000f:
            r0 = 1800(0x708, float:2.522E-42)
        L_0x0011:
            long r0 = (long) r0
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.getSignalsSessionTimeout():long");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r1 = (r1 = r1.getUserPrivacy()).getIab();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.vungle.ads.internal.model.ConfigPayload$IABSettings$TcfStatus getTcfStatus() {
        /*
            r2 = this;
            oOOO0O0O.oO00oO0.o0ooOOo r0 = com.vungle.ads.internal.model.ConfigPayload$IABSettings$TcfStatus.Companion
            oOOO0O0O.oO00oO0.o000000 r1 = config
            if (r1 == 0) goto L_0x0017
            oOOO0O0O.oO00oO0.o000OOo r1 = r1.getUserPrivacy()
            if (r1 == 0) goto L_0x0017
            oOOO0O0O.oO00oO0.o0ooOoO r1 = r1.getIab()
            if (r1 == 0) goto L_0x0017
            java.lang.Integer r1 = r1.getTcfStatus()
            goto L_0x0018
        L_0x0017:
            r1 = 0
        L_0x0018:
            com.vungle.ads.internal.model.ConfigPayload$IABSettings$TcfStatus r0 = r0.fromRawValue(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.getTcfStatus():com.vungle.ads.internal.model.ConfigPayload$IABSettings$TcfStatus");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c2, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void initWithConfig$vungle_ads_release(@org.jetbrains.annotations.NotNull android.content.Context r16, @org.jetbrains.annotations.Nullable oOOO0O0O.oO00oO0.o000000 r17, boolean r18, @org.jetbrains.annotations.Nullable oOOO0O0O.oO0OOOo0.C7843OoooO r19) {
        /*
            r15 = this;
            r1 = r15
            r0 = r16
            r2 = r17
            java.lang.String r3 = "Error while validating config: "
            monitor-enter(r15)
            java.lang.String r4 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r4)     // Catch:{ all -> 0x002d }
            com.vungle.ads.ServiceLocator$Companion r4 = oOOO0O0O.oO0OOOo0.C7846OoooO0O.Companion     // Catch:{ Exception -> 0x0030 }
            kotlin.LazyThreadSafetyMode r4 = kotlin.LazyThreadSafetyMode.SYNCHRONIZED     // Catch:{ Exception -> 0x0030 }
            com.vungle.ads.internal.ConfigManager$initWithConfig$$inlined$inject$1 r5 = new com.vungle.ads.internal.ConfigManager$initWithConfig$$inlined$inject$1     // Catch:{ Exception -> 0x0030 }
            r5.<init>(r0)     // Catch:{ Exception -> 0x0030 }
            oOOO0O0O.oO0oO00o.SJowARcXwM r5 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r4, r5)     // Catch:{ Exception -> 0x0030 }
            int r6 = r15.checkConfigPayload$vungle_ads_release(r2)     // Catch:{ Exception -> 0x0030 }
            if (r6 == 0) goto L_0x00c3
            r7 = 1
            if (r6 == r7) goto L_0x0097
            config = r2     // Catch:{ Exception -> 0x0030 }
            r6 = 0
            if (r2 == 0) goto L_0x0033
            oOOO0O0O.oO00oO0.o00o0O r7 = r17.getEndpoints()     // Catch:{ Exception -> 0x0030 }
            goto L_0x0034
        L_0x002d:
            r0 = move-exception
            goto L_0x00e7
        L_0x0030:
            r0 = move-exception
            goto L_0x00ce
        L_0x0033:
            r7 = r6
        L_0x0034:
            endpoints = r7     // Catch:{ Exception -> 0x0030 }
            if (r2 == 0) goto L_0x003c
            java.util.List r6 = r17.getPlacements()     // Catch:{ Exception -> 0x0030 }
        L_0x003c:
            placements = r6     // Catch:{ Exception -> 0x0030 }
            int r6 = r15.getLogLevel()     // Catch:{ Exception -> 0x0030 }
            boolean r7 = r15.getMetricsEnabled()     // Catch:{ Exception -> 0x0030 }
            com.vungle.ads.internal.ConfigManager$initWithConfig$$inlined$inject$2 r8 = new com.vungle.ads.internal.ConfigManager$initWithConfig$$inlined$inject$2     // Catch:{ Exception -> 0x0030 }
            r8.<init>(r0)     // Catch:{ Exception -> 0x0030 }
            oOOO0O0O.oO0oO00o.SJowARcXwM r8 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r4, r8)     // Catch:{ Exception -> 0x0030 }
            com.vungle.ads.internal.ConfigManager$initWithConfig$$inlined$inject$3 r9 = new com.vungle.ads.internal.ConfigManager$initWithConfig$$inlined$inject$3     // Catch:{ Exception -> 0x0030 }
            r9.<init>(r0)     // Catch:{ Exception -> 0x0030 }
            oOOO0O0O.oO0oO00o.SJowARcXwM r4 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r4, r9)     // Catch:{ Exception -> 0x0030 }
            oOOO0O0O.oO0OOOo0.SJowARcXwM r9 = oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE     // Catch:{ Exception -> 0x0030 }
            com.vungle.ads.internal.network.VungleApiClient r8 = m4339initWithConfig$lambda4(r8)     // Catch:{ Exception -> 0x0030 }
            oOOO0O0O.oO0OO0oO.HISPj7KHQ7 r4 = m4340initWithConfig$lambda5(r4)     // Catch:{ Exception -> 0x0030 }
            oOOO0O0O.oO0OO0oO.R7N8DF4OVS r4 = (oOOO0O0O.oO0OO0oO.R7N8DF4OVS) r4     // Catch:{ Exception -> 0x0030 }
            com.vungle.ads.internal.executor.VungleThreadPoolExecutor r4 = r4.getLoggerExecutor()     // Catch:{ Exception -> 0x0030 }
            r9.initOrUpdate$vungle_ads_release(r8, r4, r6, r7)     // Catch:{ Exception -> 0x0030 }
            if (r18 != 0) goto L_0x0081
            if (r2 == 0) goto L_0x0081
            oOOO0O0O.oO0OooOo.Wja3o2vx62 r4 = m4338initWithConfig$lambda2(r5)     // Catch:{ Exception -> 0x0030 }
            r15.updateCachedConfig(r2, r4)     // Catch:{ Exception -> 0x0030 }
            java.lang.String r2 = r17.getConfigExtension()     // Catch:{ Exception -> 0x0030 }
            if (r2 == 0) goto L_0x0081
            com.vungle.ads.internal.ConfigManager r4 = INSTANCE     // Catch:{ Exception -> 0x0030 }
            r4.updateConfigExtension$vungle_ads_release(r0, r2)     // Catch:{ Exception -> 0x0030 }
        L_0x0081:
            if (r19 == 0) goto L_0x008c
            r13 = 6
            r14 = 0
            r11 = 0
            r12 = 0
            r10 = r19
            oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default((oOOO0O0O.oO0OOOo0.SJowARcXwM) r9, (oOOO0O0O.oO0OOOo0.C7843OoooO) r10, (oOOO0O0O.oO0OO00O.C7753OooO0oO) r11, (java.lang.String) r12, (int) r13, (java.lang.Object) r14)     // Catch:{ Exception -> 0x0030 }
        L_0x008c:
            oOOO0O0O.oO00oOO0.Wja3o2vx62 r0 = oOOO0O0O.oO00oOO0.C7519Wja3o2vx62.INSTANCE     // Catch:{ Exception -> 0x0030 }
            boolean r2 = r15.shouldDisableAdId()     // Catch:{ Exception -> 0x0030 }
            r0.updateDisableAdId(r2)     // Catch:{ Exception -> 0x0030 }
            monitor-exit(r15)
            return
        L_0x0097:
            if (r18 != 0) goto L_0x00c1
            if (r2 == 0) goto L_0x00c1
            java.lang.Long r0 = r17.getConfigLastValidatedTimestamp()     // Catch:{ Exception -> 0x0030 }
            if (r0 == 0) goto L_0x00a6
            long r6 = r0.longValue()     // Catch:{ Exception -> 0x0030 }
            goto L_0x00a8
        L_0x00a6:
            r6 = -1
        L_0x00a8:
            oOOO0O0O.oO00oO0.o000000 r0 = config     // Catch:{ Exception -> 0x0030 }
            if (r0 != 0) goto L_0x00ad
            goto L_0x00b4
        L_0x00ad:
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch:{ Exception -> 0x0030 }
            r0.setConfigLastValidatedTimestamp(r2)     // Catch:{ Exception -> 0x0030 }
        L_0x00b4:
            oOOO0O0O.oO00oO0.o000000 r0 = config     // Catch:{ Exception -> 0x0030 }
            if (r0 == 0) goto L_0x00c1
            com.vungle.ads.internal.ConfigManager r2 = INSTANCE     // Catch:{ Exception -> 0x0030 }
            oOOO0O0O.oO0OooOo.Wja3o2vx62 r4 = m4338initWithConfig$lambda2(r5)     // Catch:{ Exception -> 0x0030 }
            r2.updateCachedConfig(r0, r4)     // Catch:{ Exception -> 0x0030 }
        L_0x00c1:
            monitor-exit(r15)
            return
        L_0x00c3:
            oOOO0O0O.oO0OO00O.OooO0oo r0 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ Exception -> 0x0030 }
            java.lang.String r2 = "ConfigManager"
            java.lang.String r4 = "Config is not available."
            r0.e(r2, r4)     // Catch:{ Exception -> 0x0030 }
            monitor-exit(r15)
            return
        L_0x00ce:
            oOOO0O0O.oO0OO00O.OooO0oo r2 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x002d }
            java.lang.String r4 = "ConfigManager"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x002d }
            r5.<init>(r3)     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x002d }
            r5.append(r0)     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x002d }
            r2.e(r4, r0)     // Catch:{ all -> 0x002d }
            monitor-exit(r15)
            return
        L_0x00e7:
            monitor-exit(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.initWithConfig$vungle_ads_release(android.content.Context, oOOO0O0O.oO00oO0.o000000, boolean, oOOO0O0O.oO0OOOo0.OoooO):void");
    }

    public final boolean isCleverCacheEnabled() {
        C7485OoooooO cleverCache;
        Boolean enabled;
        o000000 o000000 = config;
        if (o000000 == null || (cleverCache = o000000.getCleverCache()) == null || (enabled = cleverCache.getEnabled()) == null) {
            return false;
        }
        return enabled.booleanValue();
    }

    public final boolean isReportIncentivizedEnabled() {
        Boolean isReportIncentivizedEnabled;
        o000000 o000000 = config;
        if (o000000 == null || (isReportIncentivizedEnabled = o000000.isReportIncentivizedEnabled()) == null) {
            return false;
        }
        return isReportIncentivizedEnabled.booleanValue();
    }

    public final boolean otEnabled() {
        Boolean enableOT;
        o000000 o000000 = config;
        if (o000000 == null || (enableOT = o000000.getEnableOT()) == null) {
            return true;
        }
        return enableOT.booleanValue();
    }

    @Nullable
    public final List<o0000O00> placements() {
        return placements;
    }

    public final boolean retryPriorityTPATs() {
        Boolean retryPriorityTPATs;
        o000000 o000000 = config;
        if (o000000 == null || (retryPriorityTPATs = o000000.getRetryPriorityTPATs()) == null) {
            return false;
        }
        return retryPriorityTPATs.booleanValue();
    }

    public final boolean rtaDebuggingEnabled() {
        Boolean rtaDebugging;
        o000000 o000000 = config;
        if (o000000 == null || (rtaDebugging = o000000.getRtaDebugging()) == null) {
            return false;
        }
        return rtaDebugging.booleanValue();
    }

    public final void setAppId$vungle_ads_release(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "applicationId");
        applicationId = str;
    }

    public final boolean shouldDisableAdId() {
        Boolean disableAdId;
        o000000 o000000 = config;
        if (o000000 == null || (disableAdId = o000000.getDisableAdId()) == null) {
            return true;
        }
        return disableAdId.booleanValue();
    }

    public final boolean signalsDisabled() {
        Boolean signalsDisabled;
        o000000 o000000 = config;
        if (o000000 == null || (signalsDisabled = o000000.getSignalsDisabled()) == null) {
            return false;
        }
        return signalsDisabled.booleanValue();
    }

    public final void updateCachedConfig(@NotNull o000000 o000000, @NotNull C8033Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(o000000, "config");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "filePreferences");
        try {
            String str = applicationId;
            if (str != null) {
                wja3o2vx62.put("config_app_id", str);
                wja3o2vx62.put("config_update_time", System.currentTimeMillis());
                C8639Wja3o2vx62 wja3o2vx622 = json;
                wja3o2vx62.put("config_response", wja3o2vx622.Wja3o2vx62(C8368OooOo0o.OoooOoo(wja3o2vx622.DxDJysLV5r(), C8256OooO0oO.OooO0Oo(o000000.class)), o000000));
                wja3o2vx62.apply();
                return;
            }
            C8255OooO0o0.Ooooo00("applicationId");
            throw null;
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Exception: " + e.getMessage() + " for updating cached config");
        }
    }

    public final void updateConfigExtension$vungle_ads_release(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "ext");
        configExt = str;
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        m4341updateConfigExtension$lambda1(HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new ConfigManager$updateConfigExtension$$inlined$inject$1(context))).put("config_extension", str).apply();
    }

    public final boolean validateConfig$vungle_ads_release(@Nullable o000000 o000000) {
        return ((o000000 != null ? o000000.getEndpoints() : null) == null || !validateEndpoints$vungle_ads_release(o000000.getEndpoints()) || o000000.getPlacements() == null) ? false : true;
    }

    public final boolean validateEndpoints$vungle_ads_release(@Nullable C7497o00o0O o00o0o) {
        boolean z;
        String str = null;
        String adsEndpoint = o00o0o != null ? o00o0o.getAdsEndpoint() : null;
        boolean z2 = false;
        if (adsEndpoint == null || adsEndpoint.length() == 0) {
            new InvalidEndpointError(Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT, "The ads endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
            z = false;
        } else {
            z = true;
        }
        String riEndpoint = o00o0o != null ? o00o0o.getRiEndpoint() : null;
        if (riEndpoint == null || riEndpoint.length() == 0) {
            new InvalidEndpointError(Sdk$SDKError.Reason.INVALID_RI_ENDPOINT, "The ri endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
        }
        String mraidEndpoint = o00o0o != null ? o00o0o.getMraidEndpoint() : null;
        if (mraidEndpoint == null || mraidEndpoint.length() == 0) {
            new InvalidEndpointError(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "The mraid endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
        } else {
            z2 = z;
        }
        String metricsEndpoint = o00o0o != null ? o00o0o.getMetricsEndpoint() : null;
        if (metricsEndpoint == null || metricsEndpoint.length() == 0) {
            new InvalidEndpointError(Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT, "The metrics endpoint was not provided in the config.").logErrorNoReturnValue$vungle_ads_release();
        }
        if (o00o0o != null) {
            str = o00o0o.getErrorLogsEndpoint();
        }
        if (str == null || str.length() == 0) {
            OooO.Companion.e(TAG, "The error logging endpoint was not provided in the config.");
        }
        return z2;
    }
}
