package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import com.inmobi.media.C5974q4;
import com.inmobi.media.C5979q9;
import com.inmobi.media.C6008sb;
import com.inmobi.media.C6022tb;
import com.inmobi.media.C6036ub;
import com.inmobi.media.C6045v6;
import com.inmobi.media.H4;
import com.inmobi.media.U5;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Keep
public final class RootConfig extends Config {
    @NotNull
    public static final e Companion = new e();
    public static final long DEFAULT_EXPIRY = 86400;
    @NotNull
    public static final String DEFAULT_FALLBACK_URL = "https://config.inmobi.com/config-server/v1/config/secure.cfg";
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int DEFAULT_RETRY_INTERVAL = 60;
    @NotNull
    public static final String DEFAULT_URL = "";
    public static final int DEFAULT_WAIT_TIME = 3;
    @NotNull
    public static final String IP_ADDRESS_TP_SUPPORT_KEY = "ipAddrTPSupport";
    /* access modifiers changed from: private */
    @NotNull
    public static final Object sAcquisitionLock = new Object();
    @H4
    private final String TAG = "RootConfig";
    @Nullable
    private List<ComponentConfig> components;
    @C5979q9
    @Nullable
    private GDPR gdpr = new GDPR();
    @NotNull
    private final List<String> ipAddrTPSupport;
    private int maxRetries = 3;
    private boolean monetizationDisabled;
    private int retryInterval = 60;
    private int waitTime = 3;

    @Keep
    public static final class ComponentConfig {
        private long expiry = Long.MAX_VALUE;
        @NotNull
        private String fallbackUrl = RootConfig.DEFAULT_FALLBACK_URL;
        @NotNull
        private String type = "";
        @NotNull
        private String url = "";

        public final long getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final String getFallbackUrl() {
            return this.fallbackUrl;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final boolean isValid() {
            if (OooOO0.o0000ooO(getType()).toString().length() != 0 && getExpiry() >= 0 && getExpiry() <= 864000 && !C5974q4.a(this.url)) {
                return !"root".equals(getType()) || !C5974q4.a(this.fallbackUrl);
            }
            return false;
        }
    }

    @Keep
    public static final class GDPR {
        @C5979q9
        @Nullable
        private Boolean transmitRequest = Boolean.TRUE;

        @Nullable
        public final Boolean getTransmitRequest() {
            return this.transmitRequest;
        }

        public final boolean isValid() {
            return this.transmitRequest != null;
        }
    }

    public RootConfig(@Nullable String str) {
        super(str);
        EmptyList emptyList = EmptyList.INSTANCE;
        this.components = emptyList;
        this.ipAddrTPSupport = emptyList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002f, code lost:
        return 86400;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long getExpiryForType(@org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "type"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.Object r0 = sAcquisitionLock
            monitor-enter(r0)
            java.util.List<com.inmobi.commons.core.configs.RootConfig$ComponentConfig> r1 = r4.components     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x002e
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x002c }
        L_0x0010:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x002c }
            if (r2 == 0) goto L_0x002e
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x002c }
            com.inmobi.commons.core.configs.RootConfig$ComponentConfig r2 = (com.inmobi.commons.core.configs.RootConfig.ComponentConfig) r2     // Catch:{ all -> 0x002c }
            java.lang.String r3 = r2.getType()     // Catch:{ all -> 0x002c }
            boolean r3 = r5.equals(r3)     // Catch:{ all -> 0x002c }
            if (r3 == 0) goto L_0x0010
            long r1 = r2.getExpiry()     // Catch:{ all -> 0x002c }
            monitor-exit(r0)
            return r1
        L_0x002c:
            r5 = move-exception
            goto L_0x0033
        L_0x002e:
            monitor-exit(r0)
            r0 = 86400(0x15180, double:4.26873E-319)
            return r0
        L_0x0033:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.commons.core.configs.RootConfig.getExpiryForType(java.lang.String):long");
    }

    @NotNull
    public final String getFallbackUrlForRootType() {
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if ("root".equals(componentConfig.getType())) {
                        String fallbackUrl = componentConfig.getFallbackUrl();
                        return fallbackUrl;
                    }
                }
            }
            return DEFAULT_FALLBACK_URL;
        }
    }

    @NotNull
    public final List<String> getIpAddrTPSupport() {
        return this.ipAddrTPSupport;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final int getRetryInterval() {
        return this.retryInterval;
    }

    @NotNull
    public String getType() {
        return "root";
    }

    @NotNull
    public final String getUrlForType(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "type");
        synchronized (sAcquisitionLock) {
            List<ComponentConfig> list = this.components;
            if (list != null) {
                for (ComponentConfig componentConfig : list) {
                    if (str.equals(componentConfig.getType())) {
                        String url = componentConfig.getUrl();
                        return url;
                    }
                }
            }
            return "";
        }
    }

    public final int getWaitTime() {
        return this.waitTime;
    }

    public final boolean isMonetizationDisabled() {
        return this.monetizationDisabled;
    }

    public final boolean isSameAs(@NotNull RootConfig rootConfig) {
        C8255OooO0o0.OooOOO0(rootConfig, "config");
        return ((getAccountId$media_release() == null && rootConfig.getAccountId$media_release() == null) || (getAccountId$media_release() != null && C8337OooOOo0.o00Oo0(getAccountId$media_release(), rootConfig.getAccountId$media_release(), false))) && rootConfig.maxRetries == this.maxRetries && rootConfig.retryInterval == this.retryInterval && rootConfig.waitTime == this.waitTime && rootConfig.monetizationDisabled == this.monetizationDisabled;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0046, code lost:
        r0 = r4.gdpr;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0048, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x004f, code lost:
        if (r0.isValid() != true) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isValid() {
        /*
            r4 = this;
            java.lang.String r0 = r4.TAG
            java.lang.String r1 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            com.inmobi.commons.core.configs.RootConfig$GDPR r0 = r4.gdpr
            java.util.Objects.toString(r0)
            int r0 = r4.maxRetries
            r1 = 0
            if (r0 < 0) goto L_0x0055
            int r0 = r4.retryInterval
            if (r0 < 0) goto L_0x0055
            int r0 = r4.waitTime
            if (r0 >= 0) goto L_0x001a
            goto L_0x0055
        L_0x001a:
            java.lang.Object r0 = sAcquisitionLock
            monitor-enter(r0)
            java.util.List<com.inmobi.commons.core.configs.RootConfig$ComponentConfig> r2 = r4.components     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x003e
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0039 }
        L_0x0025:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x0039 }
            if (r3 == 0) goto L_0x003b
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x0039 }
            com.inmobi.commons.core.configs.RootConfig$ComponentConfig r3 = (com.inmobi.commons.core.configs.RootConfig.ComponentConfig) r3     // Catch:{ all -> 0x0039 }
            boolean r3 = r3.isValid()     // Catch:{ all -> 0x0039 }
            if (r3 != 0) goto L_0x0025
            monitor-exit(r0)
            return r1
        L_0x0039:
            r1 = move-exception
            goto L_0x0053
        L_0x003b:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0039 }
            goto L_0x003f
        L_0x003e:
            r2 = 0
        L_0x003f:
            if (r2 != 0) goto L_0x0043
            monitor-exit(r0)
            return r1
        L_0x0043:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0039 }
            monitor-exit(r0)
            com.inmobi.commons.core.configs.RootConfig$GDPR r0 = r4.gdpr
            if (r0 == 0) goto L_0x0052
            boolean r0 = r0.isValid()
            r2 = 1
            if (r0 != r2) goto L_0x0052
            r1 = r2
        L_0x0052:
            return r1
        L_0x0053:
            monitor-exit(r0)
            throw r1
        L_0x0055:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.commons.core.configs.RootConfig.isValid():boolean");
    }

    public final boolean shouldTransmitRequest() {
        Boolean transmitRequest;
        GDPR gdpr2 = this.gdpr;
        if (gdpr2 == null || (transmitRequest = gdpr2.getTransmitRequest()) == null) {
            return true;
        }
        return transmitRequest.booleanValue();
    }

    @NotNull
    public JSONObject toJson() {
        Companion.getClass();
        Class<RootConfig> cls = RootConfig.class;
        JSONObject a = new U5().a(new C6036ub("components", cls), (C6022tb) new C6045v6(new d(), ComponentConfig.class)).a(new C6036ub(IP_ADDRESS_TP_SUPPORT_KEY, cls), (C6022tb) new C6045v6(new C6008sb(), String.class)).a((Object) this);
        if (a != null) {
            return a;
        }
        C8255OooO0o0.OooOO0o(this.TAG, "TAG");
        return new JSONObject();
    }
}
