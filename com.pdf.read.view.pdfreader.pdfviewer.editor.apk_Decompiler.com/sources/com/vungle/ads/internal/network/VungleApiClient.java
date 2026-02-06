package com.vungle.ads.internal.network;

import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.security.NetworkSecurityPolicy;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.URLUtil;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.grow.common.utilities.debug.model.PlacementOpportunity;
import com.ironsource.dc;
import com.ironsource.m5;
import com.ironsource.ne;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.privacy.COPPA;
import com.vungle.ads.internal.privacy.PrivacyManager$DeviceIdAllowed;
import com.vungle.ads.internal.protos.R7N8DF4OVS;
import com.vungle.ads.internal.protos.Sdk$MetricBatch;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKErrorBatch;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.oO00o0oO.cWbN6pumKk;
import oOOO0O0O.oO00oO0.C7450OooOo0O;
import oOOO0O0O.oO00oO0.C7453OooOoO0;
import oOOO0O0O.oO00oO0.C7458OooOooo;
import oOOO0O0O.oO00oO0.C7461Oooo00o;
import oOOO0O0O.oO00oO0.C7463Oooo0OO;
import oOOO0O0O.oO00oO0.C7467Oooo0oo;
import oOOO0O0O.oO00oO0.C7469OoooO0;
import oOOO0O0O.oO00oO0.C7472OoooOO0;
import oOOO0O0O.oO00oO0.C7474OoooOOo;
import oOOO0O0O.oO00oO0.C7477OoooOoo;
import oOOO0O0O.oO00oO0.C7478Ooooo00;
import oOOO0O0O.oO00oO0.C7490o00000Oo;
import oOOO0O0O.oO00oO0.o00000O;
import oOOO0O0O.oO00oO0.o00000OO;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oOO0.C7519Wja3o2vx62;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooO00o;
import oOOO0O0O.oO0OOOo0.BsUTWEAMAI;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.C7847OoooOO0;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OOOo0.C7850OoooOo0;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import oOOO0O0O.oO0OoooO.C8042OooO0Oo;
import oOOO0O0O.oO0OoooO.C8046OooOO0o;
import oOOO0O0O.oO0OoooO.C8047OooOOOo;
import oOOO0O0O.oO0OoooO.C8048OooOOo;
import oOOO0O0O.oO0OoooO.C8049OooOOo0;
import oOOO0O0O.oO0OoooO.C8050OooOOoo;
import oOOO0O0O.oO0OoooO.C8051OooOo0;
import oOOO0O0O.oO0OoooO.OooO0o;
import oOOO0O0O.oO0OoooO.OooOOO0;
import oOOO0O0O.oO0OoooO.OooOo;
import oOOO0O0O.oO0OoooO.OooOo00;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oOo00ooo.C9918DxDJysLV5r;
import oOOO0O0O.oOo00ooo.C9920Wja3o2vx62;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VungleApiClient {
    /* access modifiers changed from: private */
    @NotNull
    public static final String BASE_URL = "https://config.ads.vungle.com/";
    @NotNull
    public static final OooOOO0 Companion = new OooOOO0((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "VungleApiClient";
    @NotNull
    private static final C8639Wja3o2vx62 json = C8626OooO0Oo.HISPj7KHQ7(VungleApiClient$Companion$json$1.INSTANCE);
    @NotNull
    private static final Set<Interceptor> logInterceptors = new HashSet();
    @NotNull
    private static final Set<Interceptor> networkInterceptors = new HashSet();
    @Nullable
    private C7450OooOo0O advertisingInfo;
    @NotNull
    private VungleApi api;
    @Nullable
    private C7453OooOoO0 appBody;
    @NotNull
    private final Context applicationContext;
    @Nullable
    private o00000OO baseDeviceInfo;
    @NotNull
    private final C8033Wja3o2vx62 filePreferences;
    @NotNull
    private VungleApi gzipApi;
    @Nullable
    private Boolean isGooglePlayServicesAvailable;
    @NotNull
    private final C9918DxDJysLV5r platform;
    @NotNull
    private Interceptor responseInterceptor;
    @NotNull
    private Map<String, Long> retryAfterDataMap;
    @NotNull
    private final C8218SJowARcXwM signalManager$delegate;
    /* access modifiers changed from: private */
    @Nullable
    public String uaString = System.getProperty("http.agent");

    public VungleApiClient(@NotNull Context context, @NotNull C9918DxDJysLV5r dxDJysLV5r, @NotNull C8033Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(context, "applicationContext");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, ne.G);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "filePreferences");
        this.applicationContext = context;
        this.platform = dxDJysLV5r;
        this.filePreferences = wja3o2vx62;
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        this.signalManager$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new VungleApiClient$special$$inlined$inject$1(context));
        this.retryAfterDataMap = new ConcurrentHashMap();
        this.responseInterceptor = new C8046OooOO0o(this);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder proxySelector = builder.readTimeout(60, timeUnit).connectTimeout(60, timeUnit).addInterceptor(this.responseInterceptor).proxySelector(new C8049OooOOo0());
        OkHttpClient build = proxySelector.build();
        OkHttpClient build2 = proxySelector.addInterceptor(new C8047OooOOOo()).build();
        this.api = new HISPj7KHQ7(build);
        this.gzipApi = new HISPj7KHQ7(build2);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object, oOOO0O0O.oO0oooOO.OooO00o] */
    private final String bodyToString(RequestBody requestBody) {
        try {
            ? obj = new Object();
            if (requestBody == null) {
                return "";
            }
            requestBody.writeTo(obj);
            return obj.Oooo0o0();
        } catch (Exception unused) {
            return "";
        }
    }

    private final Response defaultErrorResponse(Request request) {
        return new Response.Builder().request(request).code(500).protocol(Protocol.HTTP_1_1).message("Server is busy").body(ResponseBody.Companion.create("{\"Error\":\"Server is busy\"}", MediaType.Companion.parse(dc.L))).build();
    }

    public static /* synthetic */ void getAppBody$vungle_ads_release$annotations() {
    }

    private final o00000OO getBasicDeviceBody(Context context) {
        Context context2 = context;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context2.getSystemService("window");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        String str = Build.MANUFACTURER;
        C8255OooO0o0.OooOO0o(str, "MANUFACTURER");
        String str2 = Build.MODEL;
        C8255OooO0o0.OooOO0o(str2, "MODEL");
        String str3 = Build.VERSION.RELEASE;
        C8255OooO0o0.OooOO0o(str3, "RELEASE");
        o00000OO o00000oo = new o00000OO(str, str2, str3, C9920Wja3o2vx62.Companion.getCarrierName$vungle_ads_release(context2), "Amazon".equals(str) ? "amazon" : "android", displayMetrics.widthPixels, displayMetrics.heightPixels, this.uaString, (String) null, (Integer) null, (o00000O) null, 1792, (C8263OyIbF7L6XB) null);
        try {
            String userAgent = ((C9920Wja3o2vx62) this.platform).getUserAgent();
            this.uaString = userAgent;
            o00000oo.setUa(userAgent);
            initUserAgentLazy();
            C7450OooOo0O oooOo0O = this.advertisingInfo;
            if (oooOo0O == null) {
                oooOo0O = ((C9920Wja3o2vx62) this.platform).getAdvertisingInfo();
            }
            this.advertisingInfo = oooOo0O;
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Cannot Get UserAgent. Setting Default Device UserAgent." + e.getLocalizedMessage());
        }
        return o00000oo;
    }

    private final String getConnectionType() {
        if (Wja3o2vx62.checkSelfPermission(this.applicationContext, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.applicationContext.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "NONE";
        }
        int type = activeNetworkInfo.getType();
        return type != 0 ? (type == 1 || type == 6) ? PlacementOpportunity.NETWORK_WIFI : type != 7 ? type != 9 ? "UNKNOWN" : "ETHERNET" : "BLUETOOTH" : PlacementOpportunity.NETWORK_MOBILE;
    }

    private final o00000OO getDeviceBody() throws IllegalStateException {
        return getDeviceBody$vungle_ads_release(false);
    }

    private final C7472OoooOO0 getExtBody(boolean z) {
        String str;
        String configExtension = ConfigManager.INSTANCE.getConfigExtension();
        if (configExtension != null && configExtension.length() == 0) {
            configExtension = this.filePreferences.getString("config_extension");
        }
        if (z) {
            try {
                str = getSignalManager().generateSignals();
            } catch (Exception e) {
                OooO.Companion.e(TAG, "Couldn't convert signals for sending. Error: " + e.getMessage());
            }
            if ((configExtension == null || configExtension.length() == 0) && (str == null || str.length() == 0)) {
                return null;
            }
            return new C7472OoooOO0(configExtension, str, Long.valueOf(ConfigManager.INSTANCE.configLastValidatedTimestamp()));
        }
        str = null;
        if (configExtension == null || configExtension.length() == 0) {
            return null;
        }
        return new C7472OoooOO0(configExtension, str, Long.valueOf(ConfigManager.INSTANCE.configLastValidatedTimestamp()));
    }

    public static /* synthetic */ C7472OoooOO0 getExtBody$default(VungleApiClient vungleApiClient, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return vungleApiClient.getExtBody(z);
    }

    public static /* synthetic */ void getGzipApi$vungle_ads_release$annotations() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0028, code lost:
        r5 = (r5 = r5.getPlacements()).get(0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String getPlacementID(okhttp3.RequestBody r5) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = json     // Catch:{ Exception -> 0x0033 }
            java.lang.String r5 = r4.bodyToString(r5)     // Catch:{ Exception -> 0x0033 }
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r2 = r1.DxDJysLV5r()     // Catch:{ Exception -> 0x0033 }
            java.lang.Class<oOOO0O0O.oO00oO0.Ooooo00> r3 = oOOO0O0O.oO00oO0.C7478Ooooo00.class
            oOOO0O0O.oO0oOO0O.OooOOO r3 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r3)     // Catch:{ Exception -> 0x0033 }
            kotlinx.serialization.KSerializer r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoo(r2, r3)     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r5 = r1.HISPj7KHQ7(r5, r2)     // Catch:{ Exception -> 0x0033 }
            oOOO0O0O.oO00oO0.Ooooo00 r5 = (oOOO0O0O.oO00oO0.C7478Ooooo00) r5     // Catch:{ Exception -> 0x0033 }
            oOOO0O0O.oO00oO0.OoooOOo r5 = r5.getRequest()     // Catch:{ Exception -> 0x0033 }
            if (r5 == 0) goto L_0x0033
            java.util.List r5 = r5.getPlacements()     // Catch:{ Exception -> 0x0033 }
            if (r5 == 0) goto L_0x0033
            r1 = 0
            java.lang.Object r5 = r5.get(r1)     // Catch:{ Exception -> 0x0033 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0033 }
            if (r5 != 0) goto L_0x0032
            goto L_0x0033
        L_0x0032:
            r0 = r5
        L_0x0033:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.VungleApiClient.getPlacementID(okhttp3.RequestBody):java.lang.String");
    }

    public static /* synthetic */ void getResponseInterceptor$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getRetryAfterDataMap$vungle_ads_release$annotations() {
    }

    private final SignalManager getSignalManager() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    private final C7477OoooOoo getUserBody(boolean z) {
        C7477OoooOoo ooooOoo = new C7477OoooOoo((C7467Oooo0oo) null, (C7461Oooo00o) null, (C7463Oooo0OO) null, (cWbN6pumKk) null, (C7469OoooO0) null, 31, (C8263OyIbF7L6XB) null);
        C7519Wja3o2vx62 wja3o2vx62 = C7519Wja3o2vx62.INSTANCE;
        ooooOoo.setGdpr(new C7467Oooo0oo(wja3o2vx62.getConsentStatus(), wja3o2vx62.getConsentSource(), wja3o2vx62.getConsentTimestamp(), wja3o2vx62.getConsentMessageVersion()));
        ooooOoo.setCcpa(new C7461Oooo00o(wja3o2vx62.getCcpaStatus()));
        if (wja3o2vx62.getCoppaStatus() != COPPA.COPPA_NOTSET) {
            ooooOoo.setCoppa(new C7463Oooo0OO(wja3o2vx62.getCoppaStatus().getValue()));
        }
        if (wja3o2vx62.shouldSendTCFString()) {
            ooooOoo.setIab(new C7469OoooO0(wja3o2vx62.getIABTCFString()));
        }
        if (z) {
            ooooOoo.setFpd(C7850OoooOo0.firstPartyData);
        }
        return ooooOoo;
    }

    public static /* synthetic */ C7477OoooOoo getUserBody$default(VungleApiClient vungleApiClient, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return vungleApiClient.getUserBody(z);
    }

    private final void initUserAgentLazy() {
        C7847OoooOO0 ooooOO0 = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.USER_AGENT_LOAD_DURATION_MS);
        ooooOO0.markStart();
        ((C9920Wja3o2vx62) this.platform).getUserAgentLazy(new C8048OooOOo(ooooOO0, this));
    }

    public static /* synthetic */ C7490o00000Oo pingTPAT$default(VungleApiClient vungleApiClient, String str, Map map, String str2, HttpMethod httpMethod, C7753OooO0oO oooO0oO, int i, Object obj) {
        Map map2 = (i & 2) != 0 ? null : map;
        String str3 = (i & 4) != 0 ? null : str2;
        if ((i & 8) != 0) {
            httpMethod = HttpMethod.GET;
        }
        return vungleApiClient.pingTPAT(str, map2, str3, httpMethod, (i & 16) != 0 ? null : oooO0oO);
    }

    public static /* synthetic */ C7478Ooooo00 requestBody$default(VungleApiClient vungleApiClient, boolean z, boolean z2, int i, Object obj) throws IllegalStateException {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return vungleApiClient.requestBody(z, z2);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        oOOO0O0O.oO0OO00O.OooO.Companion.d(TAG, "Retry-After value is not an valid value");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0095, code lost:
        r8 = oOOO0O0O.oO0OO00O.OooO.Companion;
        r8.e(TAG, "OOM for " + r1.url());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        return r7.defaultErrorResponse(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return r8;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x0064 */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[ExcHandler: OutOfMemoryError (unused java.lang.OutOfMemoryError), SYNTHETIC, Splitter:B:1:0x0010] */
    /* renamed from: responseInterceptor$lambda-0  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final okhttp3.Response m4368responseInterceptor$lambda0(com.vungle.ads.internal.network.VungleApiClient r7, okhttp3.Interceptor.Chain r8) {
        /*
            java.lang.String r0 = "VungleApiClient"
            java.lang.String r1 = "this$0"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)
            java.lang.String r1 = "chain"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)
            okhttp3.Request r1 = r8.request()
            okhttp3.Response r8 = r8.proceed(r1)     // Catch:{ OutOfMemoryError -> 0x0095, Exception -> 0x006c }
            okhttp3.Headers r2 = r8.headers()     // Catch:{ OutOfMemoryError -> 0x0095, Exception -> 0x006c }
            java.lang.String r3 = "Retry-After"
            java.lang.String r2 = r2.get(r3)     // Catch:{ OutOfMemoryError -> 0x0095, Exception -> 0x006c }
            if (r2 == 0) goto L_0x00b0
            int r3 = r2.length()     // Catch:{ OutOfMemoryError -> 0x0095, Exception -> 0x006c }
            if (r3 != 0) goto L_0x0028
            goto L_0x00b0
        L_0x0028:
            long r2 = java.lang.Long.parseLong(r2)     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x00b0
            okhttp3.HttpUrl r4 = r1.url()     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            java.lang.String r4 = r4.encodedPath()     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            r5 = 1000(0x3e8, float:1.401E-42)
            long r5 = (long) r5     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            long r2 = r2 * r5
            long r5 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            long r2 = r2 + r5
            java.lang.String r5 = "ads"
            r6 = 0
            boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00O0O(r4, r5, r6)     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            if (r4 == 0) goto L_0x00b0
            okhttp3.RequestBody r4 = r1.body()     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            java.lang.String r4 = r7.getPlacementID(r4)     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            int r5 = r4.length()     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            if (r5 <= 0) goto L_0x00b0
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            java.util.Map<java.lang.String, java.lang.Long> r3 = r7.retryAfterDataMap     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            r3.put(r4, r2)     // Catch:{ Exception -> 0x0064, OutOfMemoryError -> 0x0095 }
            goto L_0x00b0
        L_0x0064:
            oOOO0O0O.oO0OO00O.OooO0oo r2 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ OutOfMemoryError -> 0x0095, Exception -> 0x006c }
            java.lang.String r3 = "Retry-After value is not an valid value"
            r2.d(r0, r3)     // Catch:{ OutOfMemoryError -> 0x0095, Exception -> 0x006c }
            goto L_0x00b0
        L_0x006c:
            r8 = move-exception
            oOOO0O0O.oO0OO00O.OooO0oo r2 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Exception: "
            r3.<init>(r4)
            java.lang.String r8 = r8.getMessage()
            r3.append(r8)
            java.lang.String r8 = " for "
            r3.append(r8)
            okhttp3.HttpUrl r8 = r1.url()
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            r2.e(r0, r8)
            okhttp3.Response r8 = r7.defaultErrorResponse(r1)
            goto L_0x00b0
        L_0x0095:
            oOOO0O0O.oO0OO00O.OooO0oo r8 = oOOO0O0O.oO0OO00O.OooO.Companion
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "OOM for "
            r2.<init>(r3)
            okhttp3.HttpUrl r3 = r1.url()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r8.e(r0, r2)
            okhttp3.Response r8 = r7.defaultErrorResponse(r1)
        L_0x00b0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.VungleApiClient.m4368responseInterceptor$lambda0(com.vungle.ads.internal.network.VungleApiClient, okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    public final void addPlaySvcAvailabilityInCookie(boolean z) {
        this.filePreferences.put("isPlaySvcAvailable", z).apply();
    }

    public final boolean checkIsRetryAfterActive(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "placementID");
        Long l = this.retryAfterDataMap.get(str);
        if ((l != null ? l.longValue() : 0) > System.currentTimeMillis()) {
            return true;
        }
        this.retryAfterDataMap.remove(str);
        return false;
    }

    @Nullable
    public final C8038HISPj7KHQ7 config() throws IOException {
        C7453OooOoO0 oooOoO0 = this.appBody;
        if (oooOoO0 == null) {
            return null;
        }
        C7478Ooooo00 ooooo00 = new C7478Ooooo00(getDeviceBody$vungle_ads_release(true), oooOoO0, getUserBody$default(this, false, 1, (Object) null), (C7472OoooOO0) null, (C7474OoooOOo) null, 24, (C8263OyIbF7L6XB) null);
        C7472OoooOO0 extBody$default = getExtBody$default(this, false, 1, (Object) null);
        if (extBody$default != null) {
            ooooo00.setExt(extBody$default);
        }
        OooO00o oooO00o = OooO00o.INSTANCE;
        String str = BASE_URL;
        if (!oooO00o.isValidUrl(str)) {
            str = "https://config.ads.vungle.com/";
        }
        if (!C8337OooOOo0.o00O0O(str, RemoteSettings.FORWARD_SLASH_STRING, false)) {
            str = str.concat(RemoteSettings.FORWARD_SLASH_STRING);
        }
        VungleApi vungleApi = this.api;
        String headerUa = OooOo.INSTANCE.getHeaderUa();
        return vungleApi.config(headerUa, str + "config", ooooo00);
    }

    @Nullable
    public final C7453OooOoO0 getAppBody$vungle_ads_release() {
        return this.appBody;
    }

    @NotNull
    public final String getConnectionTypeDetail(int i) {
        if (i == 1) {
            return "gprs";
        }
        if (i == 2) {
            return "edge";
        }
        if (i == 20) {
            return "5g";
        }
        switch (i) {
            case 4:
                return "wcdma";
            case 5:
                return "cdma_evdo_0";
            case 6:
                return "cdma_evdo_a";
            case 7:
                return "cdma_1xrtt";
            case 8:
                return "hsdpa";
            case 9:
                return "hsupa";
            default:
                switch (i) {
                    case 12:
                        return "cdma_evdo_b";
                    case 13:
                        return "lte";
                    case 14:
                        return "hrpd";
                    default:
                        return "unknown";
                }
        }
    }

    @Nullable
    public final String getConnectionTypeDetail$vungle_ads_release() {
        if (Wja3o2vx62.checkSelfPermission(this.applicationContext, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.applicationContext.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null ? getConnectionTypeDetail(activeNetworkInfo.getSubtype()) : "unknown";
    }

    @NotNull
    public final synchronized o00000OO getDeviceBody$vungle_ads_release(boolean z) throws IllegalStateException {
        o00000OO copy$default;
        o00000O o00000o;
        String str;
        synchronized (this) {
            try {
                o00000OO o00000oo = this.baseDeviceInfo;
                if (o00000oo == null) {
                    o00000oo = getBasicDeviceBody(this.applicationContext);
                    this.baseDeviceInfo = o00000oo;
                }
                copy$default = o00000OO.copy$default(o00000oo, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, (String) null, (String) null, (Integer) null, (o00000O) null, 2047, (Object) null);
                o00000O o00000o2 = r2;
                o00000O o00000o3 = new o00000O(false, (String) null, (Integer) null, 0.0f, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, 0.0f, 0, false, 0, false, (String) null, (String) null, (Long) null, (Long) null, (Long) null, 2097151, (C8263OyIbF7L6XB) null);
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Object systemService = this.applicationContext.getSystemService("window");
                C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                if (defaultDisplay != null) {
                    defaultDisplay.getMetrics(displayMetrics);
                }
                copy$default.setH(displayMetrics.heightPixels);
                copy$default.setW(displayMetrics.widthPixels);
                C7450OooOo0O oooOo0O = this.advertisingInfo;
                if (oooOo0O == null) {
                    oooOo0O = ((C9920Wja3o2vx62) this.platform).getAdvertisingInfo();
                }
                this.advertisingInfo = oooOo0O;
                String advertisingId = oooOo0O != null ? oooOo0O.getAdvertisingId() : null;
                C7450OooOo0O oooOo0O2 = this.advertisingInfo;
                Boolean valueOf = oooOo0O2 != null ? Boolean.valueOf(oooOo0O2.getLimitAdTracking()) : null;
                C7519Wja3o2vx62 wja3o2vx62 = C7519Wja3o2vx62.INSTANCE;
                if (!wja3o2vx62.shouldSendAdIds()) {
                    o00000o = o00000o2;
                } else if (advertisingId != null) {
                    if ("Amazon".equals(Build.MANUFACTURER)) {
                        o00000o = o00000o2;
                        o00000o.setAmazonAdvertisingId(advertisingId);
                    } else {
                        o00000o = o00000o2;
                        o00000o.setGaid(advertisingId);
                    }
                    copy$default.setIfa(advertisingId);
                } else {
                    o00000o = o00000o2;
                    copy$default.setIfa("");
                }
                if (z || !wja3o2vx62.shouldSendAdIds()) {
                    copy$default.setIfa((String) null);
                    o00000o.setGaid((String) null);
                    o00000o.setAmazonAdvertisingId((String) null);
                }
                Boolean bool = Boolean.TRUE;
                boolean z2 = false;
                copy$default.setLmt(C8255OooO0o0.OooO0o(valueOf, bool) ? 1 : 0);
                o00000o.setGooglePlayServicesAvailable(bool.equals(isGooglePlayServicesAvailable()));
                if (wja3o2vx62.allowDeviceIDFromTCF() != PrivacyManager$DeviceIdAllowed.DISABLE_ID) {
                    String appSetId = ((C9920Wja3o2vx62) this.platform).getAppSetId();
                    if (appSetId != null) {
                        o00000o.setAppSetId(appSetId);
                    }
                    Integer appSetIdScope = ((C9920Wja3o2vx62) this.platform).getAppSetIdScope();
                    if (appSetIdScope != null) {
                        o00000o.setAppSetIdScope(Integer.valueOf(appSetIdScope.intValue()));
                    }
                }
                Intent registerReceiver = this.applicationContext.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (registerReceiver != null) {
                    int intExtra = registerReceiver.getIntExtra("level", -1);
                    int intExtra2 = registerReceiver.getIntExtra("scale", -1);
                    if (intExtra > 0 && intExtra2 > 0) {
                        o00000o.setBatteryLevel(((float) intExtra) / ((float) intExtra2));
                    }
                    int intExtra3 = registerReceiver.getIntExtra("status", -1);
                    if (intExtra3 == -1) {
                        str = "UNKNOWN";
                    } else if (intExtra3 == 2 || intExtra3 == 5) {
                        int intExtra4 = registerReceiver.getIntExtra("plugged", -1);
                        str = intExtra4 != 1 ? intExtra4 != 2 ? intExtra4 != 4 ? "BATTERY_PLUGGED_OTHERS" : "BATTERY_PLUGGED_WIRELESS" : "BATTERY_PLUGGED_USB" : "BATTERY_PLUGGED_AC";
                    } else {
                        str = "NOT_CHARGING";
                    }
                } else {
                    str = "UNKNOWN";
                }
                o00000o.setBatteryState(str);
                Object systemService2 = this.applicationContext.getSystemService("power");
                C8255OooO0o0.OooOO0O(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                o00000o.setBatterySaverEnabled(((PowerManager) systemService2).isPowerSaveMode() ? 1 : 0);
                String connectionType = getConnectionType();
                if (connectionType != null) {
                    o00000o.setConnectionType(connectionType);
                }
                String connectionTypeDetail$vungle_ads_release = getConnectionTypeDetail$vungle_ads_release();
                if (connectionTypeDetail$vungle_ads_release != null) {
                    o00000o.setConnectionTypeDetail(connectionTypeDetail$vungle_ads_release);
                }
                o00000o.setLocale(Locale.getDefault().toString());
                o00000o.setLanguage(Locale.getDefault().getLanguage());
                o00000o.setTimeZone(TimeZone.getDefault().getID());
                o00000o.setVolumeLevel(((C9920Wja3o2vx62) this.platform).getVolumeLevel());
                o00000o.setSoundEnabled(((C9920Wja3o2vx62) this.platform).isSoundEnabled() ? 1 : 0);
                if ("Amazon".equals(Build.MANUFACTURER)) {
                    z2 = this.applicationContext.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
                } else {
                    Object systemService3 = this.applicationContext.getSystemService("uimode");
                    C8255OooO0o0.OooOO0O(systemService3, "null cannot be cast to non-null type android.app.UiModeManager");
                    if (((UiModeManager) systemService3).getCurrentModeType() == 4) {
                        z2 = true;
                    }
                }
                o00000o.setTv(z2);
                o00000o.setSideloadEnabled(((C9920Wja3o2vx62) this.platform).isSideLoaded());
                o00000o.setSdCardAvailable(((C9920Wja3o2vx62) this.platform).isSdCardPresent() ? 1 : 0);
                if (ConfigManager.INSTANCE.otEnabled()) {
                    o00000o.setOit(Long.valueOf(((C9920Wja3o2vx62) this.platform).getOSInstallationTime()));
                    o00000o.setOrt(Long.valueOf(((C9920Wja3o2vx62) this.platform).getLastBootTime()));
                    o00000o.setObt(Long.valueOf(((C9920Wja3o2vx62) this.platform).getBuildTime()));
                }
                copy$default.setUa(this.uaString);
                copy$default.setExt(o00000o);
            } catch (Throwable th) {
                throw th;
            }
        }
        return copy$default;
    }

    @NotNull
    public final VungleApi getGzipApi$vungle_ads_release() {
        return this.gzipApi;
    }

    @Nullable
    public final Boolean getPlayServicesAvailabilityFromAPI() {
        try {
            GoogleApiAvailabilityLight instance = GoogleApiAvailabilityLight.getInstance();
            C8255OooO0o0.OooOO0o(instance, "getInstance()");
            boolean z = instance.isGooglePlayServicesAvailable(this.applicationContext) == 0;
            Boolean valueOf = Boolean.valueOf(z);
            addPlaySvcAvailabilityInCookie(z);
            return valueOf;
        } catch (NoClassDefFoundError unused) {
            OooO.Companion.w(TAG, "Play services Not available");
            Boolean bool = Boolean.FALSE;
            try {
                addPlaySvcAvailabilityInCookie(false);
                return bool;
            } catch (Exception unused2) {
                OooO.Companion.w(TAG, "Failure to write GPS availability to DB");
                return bool;
            }
        } catch (Exception unused3) {
            OooO.Companion.w(TAG, "Unexpected exception from Play services lib.");
            return null;
        }
    }

    @Nullable
    public final Boolean getPlayServicesAvailabilityFromCookie() {
        return this.filePreferences.getBoolean("isPlaySvcAvailable");
    }

    @NotNull
    public final Interceptor getResponseInterceptor$vungle_ads_release() {
        return this.responseInterceptor;
    }

    @NotNull
    public final Map<String, Long> getRetryAfterDataMap$vungle_ads_release() {
        return this.retryAfterDataMap;
    }

    public final long getRetryAfterHeaderValue(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "placementID");
        Long l = this.retryAfterDataMap.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(11:1|2|3|4|5|(1:7)(1:10)|11|12|13|14|15) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x004d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void initialize(@org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "appId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)     // Catch:{ all -> 0x002d }
            oOOO0O0O.oO0OoooO.OooOo r0 = oOOO0O0O.oO0OoooO.OooOo.INSTANCE     // Catch:{ all -> 0x002d }
            r0.setAppId(r5)     // Catch:{ all -> 0x002d }
            java.lang.String r0 = "1.0"
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x004d }
            r2 = 33
            if (r1 < r2) goto L_0x002f
            android.content.Context r1 = r4.applicationContext     // Catch:{ Exception -> 0x004d }
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch:{ Exception -> 0x004d }
            android.content.Context r2 = r4.applicationContext     // Catch:{ Exception -> 0x004d }
            java.lang.String r2 = r2.getPackageName()     // Catch:{ Exception -> 0x004d }
            android.content.pm.PackageManager$PackageInfoFlags r3 = android.content.pm.PackageManager.PackageInfoFlags.of(0)     // Catch:{ Exception -> 0x004d }
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch:{ Exception -> 0x004d }
            java.lang.String r2 = "{\n                    ap…      )\n                }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)     // Catch:{ Exception -> 0x004d }
            goto L_0x0045
        L_0x002d:
            r5 = move-exception
            goto L_0x0074
        L_0x002f:
            android.content.Context r1 = r4.applicationContext     // Catch:{ Exception -> 0x004d }
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch:{ Exception -> 0x004d }
            android.content.Context r2 = r4.applicationContext     // Catch:{ Exception -> 0x004d }
            java.lang.String r2 = r2.getPackageName()     // Catch:{ Exception -> 0x004d }
            r3 = 0
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch:{ Exception -> 0x004d }
            java.lang.String r2 = "{\n                    ap…      )\n                }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)     // Catch:{ Exception -> 0x004d }
        L_0x0045:
            java.lang.String r1 = r1.versionName     // Catch:{ Exception -> 0x004d }
            java.lang.String r2 = "packageInfo.versionName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)     // Catch:{ Exception -> 0x004d }
            r0 = r1
        L_0x004d:
            oOOO0O0O.oO0OoooO.OooOo r1 = oOOO0O0O.oO0OoooO.OooOo.INSTANCE     // Catch:{ all -> 0x002d }
            r1.setAppVersion(r0)     // Catch:{ all -> 0x002d }
            android.content.Context r1 = r4.applicationContext     // Catch:{ all -> 0x002d }
            oOOO0O0O.oO00oO0.o00000OO r1 = r4.getBasicDeviceBody(r1)     // Catch:{ all -> 0x002d }
            r4.baseDeviceInfo = r1     // Catch:{ all -> 0x002d }
            oOOO0O0O.oO00oO0.OooOoO0 r1 = new oOOO0O0O.oO00oO0.OooOoO0     // Catch:{ all -> 0x002d }
            android.content.Context r2 = r4.applicationContext     // Catch:{ all -> 0x002d }
            java.lang.String r2 = r2.getPackageName()     // Catch:{ all -> 0x002d }
            java.lang.String r3 = "applicationContext.packageName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ all -> 0x002d }
            r1.<init>(r2, r0, r5)     // Catch:{ all -> 0x002d }
            r4.appBody = r1     // Catch:{ all -> 0x002d }
            java.lang.Boolean r5 = r4.getPlayServicesAvailabilityFromAPI()     // Catch:{ all -> 0x002d }
            r4.isGooglePlayServicesAvailable = r5     // Catch:{ all -> 0x002d }
            monitor-exit(r4)
            return
        L_0x0074:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.VungleApiClient.initialize(java.lang.String):void");
    }

    @Nullable
    public final Boolean isGooglePlayServicesAvailable() {
        if (this.isGooglePlayServicesAvailable == null) {
            this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromCookie();
        }
        if (this.isGooglePlayServicesAvailable == null) {
            this.isGooglePlayServicesAvailable = getPlayServicesAvailabilityFromAPI();
        }
        return this.isGooglePlayServicesAvailable;
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    @Nullable
    public final C7490o00000Oo pingTPAT(@NotNull String str, @Nullable Map<String, String> map, @Nullable String str2, @NotNull HttpMethod httpMethod, @Nullable C7753OooO0oO oooO0oO) {
        Response raw;
        String str3 = str;
        String str4 = str2;
        C8255OooO0o0.OooOOO0(str3, "url");
        C8255OooO0o0.OooOOO0(httpMethod, "requestType");
        if (str.length() == 0 || HttpUrl.Companion.parse(str3) == null) {
            return new C7490o00000Oo("Invalid URL", true, false, 4, (C8263OyIbF7L6XB) null);
        }
        try {
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(new URL(str3).getHost()) && URLUtil.isHttpUrl(str)) {
                return new C7490o00000Oo("Clear Text Traffic is blocked", false, false, 6, (C8263OyIbF7L6XB) null);
            }
            try {
                String str5 = this.uaString;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = null;
                OooO0o execute = ((C8042OooO0Oo) this.api.pingTPAT(str5, str, httpMethod, map, str4 != null ? RequestBody.Companion.create(str4, MediaType.Companion.parse(dc.L)) : null)).execute();
                if (execute != null) {
                    if (execute.isSuccessful()) {
                        return null;
                    }
                }
                Integer valueOf = (execute == null || (raw = execute.raw()) == null) ? null : Integer.valueOf(raw.code());
                if (OooOO0.o00000(OooOO0O.o00Ooo(Integer.valueOf(Sdk$SDKError.Reason.MRAID_ERROR_VALUE), Integer.valueOf(Sdk$SDKError.Reason.INVALID_IFA_STATUS_VALUE), 307, 308), valueOf)) {
                    SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, Sdk$SDKMetric.SDKMetricType.NOTIFICATION_REDIRECT, 0, oooO0oO, str, 2, (Object) null);
                    return null;
                }
                boolean z = true;
                ? r7n8df4ovs = new C8301R7N8DF4OVS(500, 599, 1);
                if (valueOf == null || !r7n8df4ovs.SJowARcXwM(valueOf.intValue())) {
                    z = false;
                }
                boolean z2 = z;
                StringBuilder sb = new StringBuilder("unsuccessful response, error code: ");
                sb.append(valueOf);
                sb.append(", message: ");
                if (execute != null) {
                    str6 = execute.message();
                }
                sb.append(str6);
                return new C7490o00000Oo(sb.toString(), false, z2, 2, (C8263OyIbF7L6XB) null);
            } catch (Throwable th) {
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "IOException";
                }
                return new C7490o00000Oo(localizedMessage, false, true, 2, (C8263OyIbF7L6XB) null);
            }
        } catch (MalformedURLException e) {
            String localizedMessage2 = e.getLocalizedMessage();
            if (localizedMessage2 == null) {
                localizedMessage2 = "MalformedURLException";
            }
            return new C7490o00000Oo(localizedMessage2, true, false, 4, (C8263OyIbF7L6XB) null);
        }
    }

    public final void reportErrors(@NotNull BlockingQueue<com.vungle.ads.internal.protos.Wja3o2vx62> blockingQueue, @NotNull BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(blockingQueue, "errors");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "requestListener");
        String errorLoggingEndpoint = ConfigManager.INSTANCE.getErrorLoggingEndpoint();
        if (errorLoggingEndpoint.length() == 0) {
            bsUTWEAMAI.onFailure();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        for (com.vungle.ads.internal.protos.Wja3o2vx62 wja3o2vx62 : blockingQueue) {
            wja3o2vx62.setSessionId(getSignalManager().getUuid());
            o0000O00 placement = ConfigManager.INSTANCE.getPlacement(wja3o2vx62.getPlacementReferenceId());
            if (placement != null) {
                wja3o2vx62.setIsHbPlacement(placement.getHeaderBidding() ? 1 : 0);
                String type = placement.getType();
                if (type == null) {
                    type = "";
                }
                wja3o2vx62.setPlacementType(type);
            }
            String connectionType = getConnectionType();
            if (connectionType != null) {
                wja3o2vx62.setConnectionType(connectionType);
            }
            String connectionTypeDetail$vungle_ads_release = getConnectionTypeDetail$vungle_ads_release();
            if (connectionTypeDetail$vungle_ads_release != null) {
                wja3o2vx62.setConnectionTypeDetail(connectionTypeDetail$vungle_ads_release);
            }
            Sdk$SDKError sdk$SDKError = (Sdk$SDKError) wja3o2vx62.build();
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Sending Error: " + sdk$SDKError.getReason());
            linkedBlockingQueue.add(sdk$SDKError);
        }
        Sdk$SDKErrorBatch sdk$SDKErrorBatch = (Sdk$SDKErrorBatch) Sdk$SDKErrorBatch.newBuilder().addAllErrors(linkedBlockingQueue).build();
        RequestBody.Companion companion = RequestBody.Companion;
        byte[] byteArray = sdk$SDKErrorBatch.toByteArray();
        C8255OooO0o0.OooOO0o(byteArray, "batch.toByteArray()");
        ((C8042OooO0Oo) this.api.sendErrors(OooOo.INSTANCE.getHeaderUa(), errorLoggingEndpoint, companion.create(byteArray, MediaType.Companion.parse("application/x-protobuf"), 0, sdk$SDKErrorBatch.toByteArray().length))).enqueue(new C8050OooOOoo(bsUTWEAMAI));
    }

    public final void reportMetrics(@NotNull BlockingQueue<R7N8DF4OVS> blockingQueue, @NotNull BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(blockingQueue, "metrics");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "requestListener");
        String metricsEndpoint = ConfigManager.INSTANCE.getMetricsEndpoint();
        if (metricsEndpoint.length() == 0) {
            bsUTWEAMAI.onFailure();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        for (R7N8DF4OVS r7n8df4ovs : blockingQueue) {
            r7n8df4ovs.setSessionId(getSignalManager().getUuid());
            o0000O00 placement = ConfigManager.INSTANCE.getPlacement(r7n8df4ovs.getPlacementReferenceId());
            if (placement != null) {
                r7n8df4ovs.setIsHbPlacement(placement.getHeaderBidding() ? 1 : 0);
                String type = placement.getType();
                if (type == null) {
                    type = "";
                }
                r7n8df4ovs.setPlacementType(type);
            }
            String connectionType = getConnectionType();
            if (connectionType != null) {
                r7n8df4ovs.setConnectionType(connectionType);
            }
            String connectionTypeDetail$vungle_ads_release = getConnectionTypeDetail$vungle_ads_release();
            if (connectionTypeDetail$vungle_ads_release != null) {
                r7n8df4ovs.setConnectionTypeDetail(connectionTypeDetail$vungle_ads_release);
            }
            Sdk$SDKMetric sdk$SDKMetric = (Sdk$SDKMetric) r7n8df4ovs.build();
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Sending Metric: " + sdk$SDKMetric.getType());
            linkedBlockingQueue.add(sdk$SDKMetric);
        }
        RequestBody.Companion companion = RequestBody.Companion;
        MediaType parse = MediaType.Companion.parse("application/x-protobuf");
        byte[] byteArray = ((Sdk$MetricBatch) Sdk$MetricBatch.newBuilder().addAllMetrics(linkedBlockingQueue).build()).toByteArray();
        C8255OooO0o0.OooOO0o(byteArray, "batch.toByteArray()");
        ((C8042OooO0Oo) this.api.sendMetrics(OooOo.INSTANCE.getHeaderUa(), metricsEndpoint, RequestBody.Companion.create$default(companion, parse, byteArray, 0, 0, 12, (Object) null))).enqueue(new OooOo00(bsUTWEAMAI));
    }

    @Nullable
    public final C8038HISPj7KHQ7 requestAd(@NotNull String str, @Nullable C7848OoooOOO ooooOOO) throws IllegalStateException {
        C8255OooO0o0.OooOOO0(str, "placement");
        ConfigManager configManager = ConfigManager.INSTANCE;
        String adsEndpoint = configManager.getAdsEndpoint();
        C7478Ooooo00 requestBody = requestBody(!configManager.signalsDisabled(), configManager.fpdEnabled());
        C7474OoooOOo ooooOOo = new C7474OoooOOo(C8368OooOo0o.Oooo0o0(str), (C7458OooOooo) null, (Long) null, (String) null, (String) null, (String) null, 62, (C8263OyIbF7L6XB) null);
        if (ooooOOO != null) {
            ooooOOo.setAdSize(new C7458OooOooo(ooooOOO.getWidth(), ooooOOO.getHeight()));
        }
        requestBody.setRequest(ooooOOo);
        return this.gzipApi.ads(OooOo.INSTANCE.getHeaderUa(), adsEndpoint, requestBody);
    }

    @NotNull
    public final C7478Ooooo00 requestBody(boolean z, boolean z2) throws IllegalStateException {
        C7478Ooooo00 ooooo00 = new C7478Ooooo00(getDeviceBody(), this.appBody, getUserBody(z2), (C7472OoooOO0) null, (C7474OoooOOo) null, 24, (C8263OyIbF7L6XB) null);
        C7472OoooOO0 extBody = getExtBody(z);
        if (extBody != null) {
            ooooo00.setExt(extBody);
        }
        return ooooo00;
    }

    @Nullable
    public final C8038HISPj7KHQ7 ri(@NotNull C7474OoooOOo ooooOOo) {
        C7453OooOoO0 oooOoO0;
        C8255OooO0o0.OooOOO0(ooooOOo, "request");
        String riEndpoint = ConfigManager.INSTANCE.getRiEndpoint();
        if (riEndpoint == null || riEndpoint.length() == 0 || (oooOoO0 = this.appBody) == null) {
            return null;
        }
        C7478Ooooo00 ooooo00 = new C7478Ooooo00(getDeviceBody(), oooOoO0, getUserBody$default(this, false, 1, (Object) null), (C7472OoooOO0) null, (C7474OoooOOo) null, 24, (C8263OyIbF7L6XB) null);
        ooooo00.setRequest(ooooOOo);
        C7472OoooOO0 extBody$default = getExtBody$default(this, false, 1, (Object) null);
        if (extBody$default != null) {
            ooooo00.setExt(extBody$default);
        }
        return this.api.ri(OooOo.INSTANCE.getHeaderUa(), riEndpoint, ooooo00);
    }

    public final void sendAdMarkup(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, m5.o);
        C8255OooO0o0.OooOOO0(str2, dc.r);
        ((C8042OooO0Oo) this.api.sendAdMarkup(str2, RequestBody.Companion.create(str, MediaType.Companion.parse(dc.L)))).enqueue(new C8051OooOo0());
    }

    public final void setAppBody$vungle_ads_release(@Nullable C7453OooOoO0 oooOoO0) {
        this.appBody = oooOoO0;
    }

    public final void setGzipApi$vungle_ads_release(@NotNull VungleApi vungleApi) {
        C8255OooO0o0.OooOOO0(vungleApi, "<set-?>");
        this.gzipApi = vungleApi;
    }

    public final void setResponseInterceptor$vungle_ads_release(@NotNull Interceptor interceptor) {
        C8255OooO0o0.OooOOO0(interceptor, "<set-?>");
        this.responseInterceptor = interceptor;
    }

    public final void setRetryAfterDataMap$vungle_ads_release(@NotNull Map<String, Long> map) {
        C8255OooO0o0.OooOOO0(map, "<set-?>");
        this.retryAfterDataMap = map;
    }
}
