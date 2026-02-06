package oOOO0O0O.oO0OOOo0;

import android.os.Build;
import com.vungle.ads.AnalyticsClient$LogLevel;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.R7N8DF4OVS;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.protos.Wja3o2vx62;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oo0OOO.C6520OooO00o;
import oOOO0O0O.o0oo0OOo.C6575HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.DxDJysLV5r;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OoooO.OooOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM {
    @NotNull
    public static final SJowARcXwM INSTANCE = new SJowARcXwM();
    private static final int MAX_BATCH_SIZE = 20;
    private static final long REFRESH_TIME_MILLIS = 5000;
    @NotNull
    private static final String TAG = "AnalyticsClient";
    @NotNull
    private static final BlockingQueue<Wja3o2vx62> errors = new LinkedBlockingQueue();
    @Nullable
    private static VungleThreadPoolExecutor executor;
    @NotNull
    private static final AtomicBoolean isInitialized = new AtomicBoolean(false);
    @NotNull
    private static AnalyticsClient$LogLevel logLevel = AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_ERROR;
    @NotNull
    private static final BlockingQueue<R7N8DF4OVS> metrics = new LinkedBlockingQueue();
    private static boolean metricsEnabled;
    @NotNull
    private static final BlockingQueue<Wja3o2vx62> pendingErrors = new LinkedBlockingQueue();
    @NotNull
    private static final BlockingQueue<R7N8DF4OVS> pendingMetrics = new LinkedBlockingQueue();
    private static boolean refreshEnabled = true;
    @Nullable
    private static VungleApiClient vungleApiClient;

    private SJowARcXwM() {
    }

    private final void flushErrors() {
        VungleApiClient vungleApiClient2;
        C7754OooO0oo oooO0oo = OooO.Companion;
        StringBuilder sb = new StringBuilder("Sending ");
        BlockingQueue<Wja3o2vx62> blockingQueue = errors;
        sb.append(blockingQueue.size());
        sb.append(" errors");
        oooO0oo.d(TAG, sb.toString());
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        blockingQueue.drainTo(linkedBlockingQueue);
        if (!linkedBlockingQueue.isEmpty() && (vungleApiClient2 = vungleApiClient) != null) {
            vungleApiClient2.reportErrors(linkedBlockingQueue, new R7N8DF4OVS(linkedBlockingQueue));
        }
    }

    private final void flushMetrics() {
        VungleApiClient vungleApiClient2;
        C7754OooO0oo oooO0oo = OooO.Companion;
        StringBuilder sb = new StringBuilder("Sending ");
        BlockingQueue<R7N8DF4OVS> blockingQueue = metrics;
        sb.append(blockingQueue.size());
        sb.append(" metrics");
        oooO0oo.d(TAG, sb.toString());
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        blockingQueue.drainTo(linkedBlockingQueue);
        if (!linkedBlockingQueue.isEmpty() && (vungleApiClient2 = vungleApiClient) != null) {
            vungleApiClient2.reportMetrics(linkedBlockingQueue, new cWbN6pumKk(linkedBlockingQueue));
        }
    }

    private final R7N8DF4OVS genMetric(Sdk$SDKMetric.SDKMetricType sDKMetricType, long j, C7753OooO0oO oooO0oO, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String vmVersion$vungle_ads_release;
        R7N8DF4OVS value = Sdk$SDKMetric.newBuilder().setType(sDKMetricType).setValue(j);
        String str7 = Build.MANUFACTURER;
        R7N8DF4OVS osVersion = value.setMake(str7).setModel(Build.MODEL).setOs("Amazon".equals(str7) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT));
        String str8 = "";
        if (oooO0oO == null || (str2 = oooO0oO.getPlacementRefId$vungle_ads_release()) == null) {
            str2 = str8;
        }
        R7N8DF4OVS placementReferenceId = osVersion.setPlacementReferenceId(str2);
        if (oooO0oO == null || (str3 = oooO0oO.getCreativeId$vungle_ads_release()) == null) {
            str3 = str8;
        }
        R7N8DF4OVS creativeId = placementReferenceId.setCreativeId(str3);
        if (oooO0oO == null || (str4 = oooO0oO.getEventId$vungle_ads_release()) == null) {
            str4 = str8;
        }
        R7N8DF4OVS eventId = creativeId.setEventId(str4);
        if (str == null) {
            str = str8;
        }
        R7N8DF4OVS meta = eventId.setMeta(str);
        if (oooO0oO == null || (str5 = oooO0oO.getMediationName$vungle_ads_release()) == null) {
            str5 = OooOo.INSTANCE.getHeaderUa();
        }
        R7N8DF4OVS mediationName = meta.setMediationName(str5);
        if (oooO0oO == null || (str6 = oooO0oO.getAdSource$vungle_ads_release()) == null) {
            str6 = str8;
        }
        R7N8DF4OVS adSource = mediationName.setAdSource(str6);
        if (!(oooO0oO == null || (vmVersion$vungle_ads_release = oooO0oO.getVmVersion$vungle_ads_release()) == null)) {
            str8 = vmVersion$vungle_ads_release;
        }
        R7N8DF4OVS appState = adSource.setVmVersion(str8).setAppState(DxDJysLV5r.Companion.isForeground() ? 0 : 2);
        C8255OooO0o0.OooOO0o(appState, "newBuilder()\n           …isForeground()) 0 else 2)");
        return appState;
    }

    public static /* synthetic */ R7N8DF4OVS genMetric$default(SJowARcXwM sJowARcXwM, Sdk$SDKMetric.SDKMetricType sDKMetricType, long j, C7753OooO0oO oooO0oO, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        return sJowARcXwM.genMetric(sDKMetricType, j, (i & 4) != 0 ? null : oooO0oO, (i & 8) != 0 ? null : str);
    }

    private final Wja3o2vx62 genSDKError(Sdk$SDKError.Reason reason, String str, C7753OooO0oO oooO0oO) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String vmVersion$vungle_ads_release;
        Wja3o2vx62 newBuilder = Sdk$SDKError.newBuilder();
        String str7 = Build.MANUFACTURER;
        Wja3o2vx62 at = newBuilder.setOs("Amazon".equals(str7) ? "amazon" : "android").setOsVersion(String.valueOf(Build.VERSION.SDK_INT)).setMake(str7).setModel(Build.MODEL).setReason(reason).setMessage(str).setAt(System.currentTimeMillis());
        String str8 = "";
        if (oooO0oO == null || (str2 = oooO0oO.getPlacementRefId$vungle_ads_release()) == null) {
            str2 = str8;
        }
        Wja3o2vx62 placementReferenceId = at.setPlacementReferenceId(str2);
        if (oooO0oO == null || (str3 = oooO0oO.getCreativeId$vungle_ads_release()) == null) {
            str3 = str8;
        }
        Wja3o2vx62 creativeId = placementReferenceId.setCreativeId(str3);
        if (oooO0oO == null || (str4 = oooO0oO.getEventId$vungle_ads_release()) == null) {
            str4 = str8;
        }
        Wja3o2vx62 eventId = creativeId.setEventId(str4);
        if (oooO0oO == null || (str5 = oooO0oO.getAdSource$vungle_ads_release()) == null) {
            str5 = str8;
        }
        Wja3o2vx62 adSource = eventId.setAdSource(str5);
        if (!(oooO0oO == null || (vmVersion$vungle_ads_release = oooO0oO.getVmVersion$vungle_ads_release()) == null)) {
            str8 = vmVersion$vungle_ads_release;
        }
        Wja3o2vx62 vmVersion = adSource.setVmVersion(str8);
        if (oooO0oO == null || (str6 = oooO0oO.getMediationName$vungle_ads_release()) == null) {
            str6 = OooOo.INSTANCE.getHeaderUa();
        }
        Wja3o2vx62 appState = vmVersion.setMediationName(str6).setAppState(DxDJysLV5r.Companion.isForeground() ? 0 : 2);
        C8255OooO0o0.OooOO0o(appState, "newBuilder()\n           …isForeground()) 0 else 2)");
        return appState;
    }

    public static /* synthetic */ Wja3o2vx62 genSDKError$default(SJowARcXwM sJowARcXwM, Sdk$SDKError.Reason reason, String str, C7753OooO0oO oooO0oO, int i, Object obj) {
        if ((i & 4) != 0) {
            oooO0oO = null;
        }
        return sJowARcXwM.genSDKError(reason, str, oooO0oO);
    }

    public static /* synthetic */ void getErrors$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getExecutor$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMetrics$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMetricsEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getPendingErrors$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getPendingMetrics$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getRefreshEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getVungleApiClient$vungle_ads_release$annotations() {
    }

    /* access modifiers changed from: private */
    /* renamed from: initOrUpdate$lambda-1  reason: not valid java name */
    public static final void m4422initOrUpdate$lambda1(VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        C8255OooO0o0.OooOOO0(vungleThreadPoolExecutor, "$executor");
        vungleThreadPoolExecutor.execute(new C6520OooO00o(8));
    }

    /* access modifiers changed from: private */
    /* renamed from: initOrUpdate$lambda-1$lambda-0  reason: not valid java name */
    public static final void m4423initOrUpdate$lambda1$lambda0() {
        INSTANCE.report();
    }

    public static /* synthetic */ void isInitialized$vungle_ads_release$annotations() {
    }

    /* access modifiers changed from: private */
    /* renamed from: logError$lambda-2  reason: not valid java name */
    public static final void m4424logError$lambda2(Sdk$SDKError.Reason reason, String str, C7753OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(reason, "$reason");
        C8255OooO0o0.OooOOO0(str, "$message");
        INSTANCE.logErrorInSameThread(reason, str, oooO0oO);
    }

    public static /* synthetic */ void logError$vungle_ads_release$default(SJowARcXwM sJowARcXwM, Sdk$SDKError.Reason reason, String str, C7753OooO0oO oooO0oO, int i, Object obj) {
        if ((i & 4) != 0) {
            oooO0oO = null;
        }
        sJowARcXwM.logError$vungle_ads_release(reason, str, oooO0oO);
    }

    private final synchronized void logErrorInSameThread(Sdk$SDKError.Reason reason, String str, C7753OooO0oO oooO0oO) {
        if (logLevel != AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_OFF) {
            try {
                Wja3o2vx62 genSDKError = genSDKError(reason, str, oooO0oO);
                BlockingQueue<Wja3o2vx62> blockingQueue = errors;
                blockingQueue.put(genSDKError);
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.w(TAG, "Logging error: " + reason + " with message: " + str + ", mediation: " + genSDKError.getMediationName());
                if (blockingQueue.size() >= 20) {
                    report();
                }
            } catch (Exception e) {
                OooO.Companion.e(TAG, "Cannot logError", e);
            }
        } else {
            return;
        }
        return;
    }

    public static /* synthetic */ void logErrorInSameThread$default(SJowARcXwM sJowARcXwM, Sdk$SDKError.Reason reason, String str, C7753OooO0oO oooO0oO, int i, Object obj) {
        if ((i & 4) != 0) {
            oooO0oO = null;
        }
        sJowARcXwM.logErrorInSameThread(reason, str, oooO0oO);
    }

    /* access modifiers changed from: private */
    /* renamed from: logMetric$lambda-3  reason: not valid java name */
    public static final void m4425logMetric$lambda3(Sdk$SDKMetric.SDKMetricType sDKMetricType, long j, C7753OooO0oO oooO0oO, String str) {
        C8255OooO0o0.OooOOO0(sDKMetricType, "$metricType");
        INSTANCE.logMetricInSameThread(sDKMetricType, j, oooO0oO, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(SJowARcXwM sJowARcXwM, Sdk$SDKMetric.SDKMetricType sDKMetricType, long j, C7753OooO0oO oooO0oO, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        sJowARcXwM.logMetric$vungle_ads_release(sDKMetricType, j, (i & 4) != 0 ? null : oooO0oO, (i & 8) != 0 ? null : str);
    }

    private final synchronized void logMetricInSameThread(Sdk$SDKMetric.SDKMetricType sDKMetricType, long j, C7753OooO0oO oooO0oO, String str) {
        try {
            if (metricsEnabled) {
                R7N8DF4OVS genMetric = genMetric(sDKMetricType, j, oooO0oO, str);
                BlockingQueue<R7N8DF4OVS> blockingQueue = metrics;
                blockingQueue.put(genMetric);
                C7754OooO0oo oooO0oo = OooO.Companion;
                StringBuilder sb = new StringBuilder("Logging Metric ");
                sb.append(sDKMetricType);
                sb.append(" with value ");
                sb.append(j);
                sb.append(" for placement ");
                sb.append(oooO0oO != null ? oooO0oO.getPlacementRefId$vungle_ads_release() : null);
                sb.append(" mediation:");
                sb.append(genMetric.getMediationName());
                oooO0oo.w(TAG, sb.toString());
                if (blockingQueue.size() >= 20) {
                    report();
                }
            }
        } catch (Exception e) {
            OooO.Companion.e(TAG, "Cannot logMetrics", e);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ void logMetricInSameThread$default(SJowARcXwM sJowARcXwM, Sdk$SDKMetric.SDKMetricType sDKMetricType, long j, C7753OooO0oO oooO0oO, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        sJowARcXwM.logMetricInSameThread(sDKMetricType, j, (i & 4) != 0 ? null : oooO0oO, (i & 8) != 0 ? null : str);
    }

    private final synchronized void report() {
        try {
            if (logLevel != AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_OFF && errors.size() > 0) {
                flushErrors();
            }
            if (metricsEnabled && metrics.size() > 0) {
                flushMetrics();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final BlockingQueue<Wja3o2vx62> getErrors$vungle_ads_release() {
        return errors;
    }

    @Nullable
    public final VungleThreadPoolExecutor getExecutor$vungle_ads_release() {
        return executor;
    }

    @NotNull
    public final BlockingQueue<R7N8DF4OVS> getMetrics$vungle_ads_release() {
        return metrics;
    }

    public final boolean getMetricsEnabled$vungle_ads_release() {
        return metricsEnabled;
    }

    @NotNull
    public final BlockingQueue<Wja3o2vx62> getPendingErrors$vungle_ads_release() {
        return pendingErrors;
    }

    @NotNull
    public final BlockingQueue<R7N8DF4OVS> getPendingMetrics$vungle_ads_release() {
        return pendingMetrics;
    }

    public final boolean getRefreshEnabled$vungle_ads_release() {
        return refreshEnabled;
    }

    @Nullable
    public final VungleApiClient getVungleApiClient$vungle_ads_release() {
        return vungleApiClient;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00a4, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void initOrUpdate$vungle_ads_release(@org.jetbrains.annotations.NotNull com.vungle.ads.internal.network.VungleApiClient r8, @org.jetbrains.annotations.NotNull com.vungle.ads.internal.executor.VungleThreadPoolExecutor r9, int r10, boolean r11) {
        /*
            r7 = this;
            monitor-enter(r7)
            java.lang.String r0 = "vungleApiClient"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)     // Catch:{ all -> 0x0024 }
            java.lang.String r0 = "executor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)     // Catch:{ all -> 0x0024 }
            oOOO0O0O.oO0OOOo0.DxDJysLV5r r0 = com.vungle.ads.AnalyticsClient$LogLevel.Companion     // Catch:{ all -> 0x0024 }
            com.vungle.ads.AnalyticsClient$LogLevel r0 = r0.fromValue(r10)     // Catch:{ all -> 0x0024 }
            logLevel = r0     // Catch:{ all -> 0x0024 }
            metricsEnabled = r11     // Catch:{ all -> 0x0024 }
            com.vungle.ads.AnalyticsClient$LogLevel r11 = com.vungle.ads.AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_DEBUG     // Catch:{ all -> 0x0024 }
            int r11 = r11.getLevel()     // Catch:{ all -> 0x0024 }
            r0 = 1
            if (r10 != r11) goto L_0x0027
            oOOO0O0O.oO0OO00O.OooO0oo r10 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0024 }
            r10.enable(r0)     // Catch:{ all -> 0x0024 }
            goto L_0x0043
        L_0x0024:
            r8 = move-exception
            goto L_0x00a5
        L_0x0027:
            com.vungle.ads.AnalyticsClient$LogLevel r11 = com.vungle.ads.AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_ERROR     // Catch:{ all -> 0x0024 }
            int r11 = r11.getLevel()     // Catch:{ all -> 0x0024 }
            r1 = 0
            if (r10 != r11) goto L_0x0036
            oOOO0O0O.oO0OO00O.OooO0oo r10 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0024 }
            r10.enable(r1)     // Catch:{ all -> 0x0024 }
            goto L_0x0043
        L_0x0036:
            com.vungle.ads.AnalyticsClient$LogLevel r11 = com.vungle.ads.AnalyticsClient$LogLevel.ERROR_LOG_LEVEL_OFF     // Catch:{ all -> 0x0024 }
            int r11 = r11.getLevel()     // Catch:{ all -> 0x0024 }
            if (r10 != r11) goto L_0x0043
            oOOO0O0O.oO0OO00O.OooO0oo r10 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0024 }
            r10.enable(r1)     // Catch:{ all -> 0x0024 }
        L_0x0043:
            java.util.concurrent.atomic.AtomicBoolean r10 = isInitialized     // Catch:{ all -> 0x0024 }
            boolean r10 = r10.getAndSet(r0)     // Catch:{ all -> 0x0024 }
            if (r10 == 0) goto L_0x0056
            oOOO0O0O.oO0OO00O.OooO0oo r8 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0024 }
            java.lang.String r9 = "AnalyticsClient"
            java.lang.String r10 = "AnalyticsClient already initialized"
            r8.d(r9, r10)     // Catch:{ all -> 0x0024 }
            monitor-exit(r7)
            return
        L_0x0056:
            executor = r9     // Catch:{ all -> 0x0024 }
            vungleApiClient = r8     // Catch:{ all -> 0x0024 }
            java.util.concurrent.BlockingQueue<com.vungle.ads.internal.protos.Wja3o2vx62> r8 = pendingErrors     // Catch:{ Exception -> 0x0069 }
            boolean r10 = r8.isEmpty()     // Catch:{ Exception -> 0x0069 }
            r10 = r10 ^ r0
            if (r10 == 0) goto L_0x0073
            java.util.concurrent.BlockingQueue<com.vungle.ads.internal.protos.Wja3o2vx62> r10 = errors     // Catch:{ Exception -> 0x0069 }
            r8.drainTo(r10)     // Catch:{ Exception -> 0x0069 }
            goto L_0x0073
        L_0x0069:
            r8 = move-exception
            oOOO0O0O.oO0OO00O.OooO0oo r10 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0024 }
            java.lang.String r11 = "AnalyticsClient"
            java.lang.String r1 = "Failed to add pendingErrors to errors queue."
            r10.e(r11, r1, r8)     // Catch:{ all -> 0x0024 }
        L_0x0073:
            java.util.concurrent.BlockingQueue<com.vungle.ads.internal.protos.R7N8DF4OVS> r8 = pendingMetrics     // Catch:{ Exception -> 0x0082 }
            boolean r10 = r8.isEmpty()     // Catch:{ Exception -> 0x0082 }
            r10 = r10 ^ r0
            if (r10 == 0) goto L_0x008c
            java.util.concurrent.BlockingQueue<com.vungle.ads.internal.protos.R7N8DF4OVS> r10 = metrics     // Catch:{ Exception -> 0x0082 }
            r8.drainTo(r10)     // Catch:{ Exception -> 0x0082 }
            goto L_0x008c
        L_0x0082:
            r8 = move-exception
            oOOO0O0O.oO0OO00O.OooO0oo r10 = oOOO0O0O.oO0OO00O.OooO.Companion     // Catch:{ all -> 0x0024 }
            java.lang.String r11 = "AnalyticsClient"
            java.lang.String r0 = "Failed to add pendingMetrics to metrics queue."
            r10.e(r11, r0, r8)     // Catch:{ all -> 0x0024 }
        L_0x008c:
            boolean r8 = refreshEnabled     // Catch:{ all -> 0x0024 }
            if (r8 == 0) goto L_0x00a3
            java.util.concurrent.ScheduledExecutorService r0 = java.util.concurrent.Executors.newSingleThreadScheduledExecutor()     // Catch:{ all -> 0x0024 }
            oOOO0O0O.oO0OO0oO.cWbN6pumKk r1 = new oOOO0O0O.oO0OO0oO.cWbN6pumKk     // Catch:{ all -> 0x0024 }
            r8 = 3
            r1.<init>(r9, r8)     // Catch:{ all -> 0x0024 }
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x0024 }
            r2 = 5000(0x1388, double:2.4703E-320)
            r4 = 5000(0x1388, double:2.4703E-320)
            r0.scheduleWithFixedDelay(r1, r2, r4, r6)     // Catch:{ all -> 0x0024 }
        L_0x00a3:
            monitor-exit(r7)
            return
        L_0x00a5:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OOOo0.SJowARcXwM.initOrUpdate$vungle_ads_release(com.vungle.ads.internal.network.VungleApiClient, com.vungle.ads.internal.executor.VungleThreadPoolExecutor, int, boolean):void");
    }

    @NotNull
    public final AtomicBoolean isInitialized$vungle_ads_release() {
        return isInitialized;
    }

    public final synchronized void logError$vungle_ads_release(@NotNull Sdk$SDKError.Reason reason, @NotNull String str, @Nullable C7753OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(reason, "reason");
        C8255OooO0o0.OooOOO0(str, "message");
        try {
            VungleThreadPoolExecutor vungleThreadPoolExecutor = executor;
            if (vungleThreadPoolExecutor == null) {
                pendingErrors.put(genSDKError(reason, str, oooO0oO));
                return;
            } else if (vungleThreadPoolExecutor != null) {
                vungleThreadPoolExecutor.execute(new C6610SJowARcXwM(reason, 12, str, oooO0oO));
            }
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Cannot logError " + reason + ", " + str + ", " + oooO0oO, e);
        }
        return;
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull Sdk$SDKMetric.SDKMetricType sDKMetricType, long j, @Nullable C7753OooO0oO oooO0oO, @Nullable String str) {
        C8255OooO0o0.OooOOO0(sDKMetricType, "metricType");
        try {
            VungleThreadPoolExecutor vungleThreadPoolExecutor = executor;
            if (vungleThreadPoolExecutor == null) {
                pendingMetrics.put(genMetric(sDKMetricType, j, oooO0oO, str));
                return;
            } else if (vungleThreadPoolExecutor != null) {
                vungleThreadPoolExecutor.execute(new C6575HISPj7KHQ7(sDKMetricType, j, oooO0oO, str));
            }
        } catch (Exception e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Cannot logMetric " + sDKMetricType + ", " + j + ", " + oooO0oO + ", " + str, e);
        }
        return;
    }

    public final void setExecutor$vungle_ads_release(@Nullable VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        executor = vungleThreadPoolExecutor;
    }

    public final void setMetricsEnabled$vungle_ads_release(boolean z) {
        metricsEnabled = z;
    }

    public final void setRefreshEnabled$vungle_ads_release(boolean z) {
        refreshEnabled = z;
    }

    public final void setVungleApiClient$vungle_ads_release(@Nullable VungleApiClient vungleApiClient2) {
        vungleApiClient = vungleApiClient2;
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(SJowARcXwM sJowARcXwM, C7843OoooO ooooO, C7753OooO0oO oooO0oO, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            oooO0oO = null;
        }
        if ((i & 4) != 0) {
            str = ooooO.getMeta();
        }
        sJowARcXwM.logMetric$vungle_ads_release(ooooO, oooO0oO, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(SJowARcXwM sJowARcXwM, C7847OoooOO0 ooooOO0, C7753OooO0oO oooO0oO, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            oooO0oO = null;
        }
        if ((i & 4) != 0) {
            str = ooooOO0.getMeta();
        }
        sJowARcXwM.logMetric$vungle_ads_release(ooooOO0, oooO0oO, str);
    }

    public static /* synthetic */ void logMetric$vungle_ads_release$default(SJowARcXwM sJowARcXwM, C7828OooOoO0 oooOoO0, C7753OooO0oO oooO0oO, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            oooO0oO = null;
        }
        if ((i & 4) != 0) {
            str = oooOoO0.getMeta();
        }
        sJowARcXwM.logMetric$vungle_ads_release(oooOoO0, oooO0oO, str);
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull C7843OoooO ooooO, @Nullable C7753OooO0oO oooO0oO, @Nullable String str) {
        C8255OooO0o0.OooOOO0(ooooO, "singleValueMetric");
        logMetric$vungle_ads_release(ooooO.getMetricType(), ooooO.getValue(), oooO0oO, str);
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull C7847OoooOO0 ooooOO0, @Nullable C7753OooO0oO oooO0oO, @Nullable String str) {
        C8255OooO0o0.OooOOO0(ooooOO0, "timeIntervalMetric");
        logMetric$vungle_ads_release(ooooOO0.getMetricType(), ooooOO0.getValue(), oooO0oO, str);
    }

    public final synchronized void logMetric$vungle_ads_release(@NotNull C7828OooOoO0 oooOoO0, @Nullable C7753OooO0oO oooO0oO, @Nullable String str) {
        C8255OooO0o0.OooOOO0(oooOoO0, "oneShotTimeIntervalMetric");
        if (!oooOoO0.isLogged()) {
            logMetric$vungle_ads_release((C7847OoooOO0) oooOoO0, oooO0oO, str);
            oooOoO0.markLogged();
        }
    }
}
