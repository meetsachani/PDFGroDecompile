package com.facebook.appevents.iap;

import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.appevents.OperationalData;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.internal.AutomaticAnalyticsLogger;
import com.facebook.appevents.internal.Constants;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InAppPurchaseManager {
    @NotNull
    private static final String GOOGLE_BILLINGCLIENT_VERSION = "com.google.android.play.billingclient.version";
    @NotNull
    public static final InAppPurchaseManager INSTANCE = new Object();
    @NotNull
    private static final AtomicBoolean enabled = new AtomicBoolean(false);
    @Nullable
    private static String specificBillingLibraryVersion;
    @NotNull
    private static final ConcurrentHashMap<InAppPurchase, List<Pair<Long, Pair<Bundle, OperationalData>>>> timesOfImplicitPurchases = new ConcurrentHashMap<>();
    @NotNull
    private static final ConcurrentHashMap<InAppPurchase, List<Pair<Long, Pair<Bundle, OperationalData>>>> timesOfManualPurchases = new ConcurrentHashMap<>();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion[] r0 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r1 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.NONE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r1 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V1     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r1 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V2_V4     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r1 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V5_V7     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseManager.WhenMappings.<clinit>():void");
        }
    }

    public static final void enableAutoLogging() {
        Class<InAppPurchaseManager> cls = InAppPurchaseManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (!AutomaticAnalyticsLogger.isImplicitPurchaseLoggingEnabled()) {
                    InAppPurchaseLoggerManager.updateLatestPossiblePurchaseTime();
                    return;
                }
                enabled.set(true);
                startTracking();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static /* synthetic */ String getDedupeParameter$default(InAppPurchaseManager inAppPurchaseManager, Bundle bundle, OperationalData operationalData, Bundle bundle2, OperationalData operationalData2, boolean z, boolean z2, int i, Object obj) {
        Class<InAppPurchaseManager> cls = InAppPurchaseManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return inAppPurchaseManager.getDedupeParameter(bundle, operationalData, bundle2, operationalData2, z, (i & 32) != 0 ? false : z2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final String getSpecificBillingLibraryVersion() {
        Class<InAppPurchaseManager> cls = InAppPurchaseManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return specificBillingLibraryVersion;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final synchronized Bundle performDedupe(@NotNull List<InAppPurchase> list, long j, boolean z, @NotNull List<Pair<Bundle, OperationalData>> list2) {
        boolean z2;
        Long l;
        String str;
        String str2;
        InAppPurchase inAppPurchase;
        List<InAppPurchase> list3 = list;
        List<Pair<Bundle, OperationalData>> list4 = list2;
        synchronized (InAppPurchaseManager.class) {
            Long l2 = null;
            if (CrashShieldHandler.isObjectCrashing(InAppPurchaseManager.class)) {
                return null;
            }
            try {
                C8255OooO0o0.OooOOO0(list3, "purchases");
                C8255OooO0o0.OooOOO0(list4, "purchaseParameters");
                if (list4.isEmpty()) {
                    return null;
                }
                if (list.size() != list2.size()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                Bundle bundle = null;
                int i = 0;
                while (i < size) {
                    InAppPurchase inAppPurchase2 = list3.get(i);
                    Pair pair = list4.get(i);
                    Bundle bundle2 = (Bundle) pair.component1();
                    OperationalData operationalData = (OperationalData) pair.component2();
                    InAppPurchase inAppPurchase3 = new InAppPurchase(inAppPurchase2.getEventName(), new BigDecimal(String.valueOf(inAppPurchase2.getAmount())).setScale(2, RoundingMode.HALF_UP).doubleValue(), inAppPurchase2.getCurrency());
                    List<Pair> list5 = z ? timesOfManualPurchases.get(inAppPurchase3) : timesOfImplicitPurchases.get(inAppPurchase3);
                    Collection collection = list5;
                    if (collection == null || collection.isEmpty()) {
                        inAppPurchase = inAppPurchase3;
                        str2 = null;
                        str = null;
                        l = null;
                        z2 = false;
                    } else {
                        str2 = l2;
                        str = str2;
                        l = str;
                        z2 = false;
                        for (Pair pair2 : list5) {
                            long longValue = ((Number) pair2.getFirst()).longValue();
                            Pair pair3 = (Pair) pair2.getSecond();
                            Bundle bundle3 = (Bundle) pair3.component1();
                            OperationalData operationalData2 = (OperationalData) pair3.component2();
                            if (Math.abs(j - longValue) <= InAppPurchaseDedupeConfig.INSTANCE.getDedupeWindow()) {
                                if (l == null || longValue < l.longValue()) {
                                    InAppPurchaseManager inAppPurchaseManager = INSTANCE;
                                    InAppPurchase inAppPurchase4 = inAppPurchase3;
                                    String dedupeParameter$default = getDedupeParameter$default(inAppPurchaseManager, bundle2, operationalData, bundle3, operationalData2, !z, false, 32, (Object) null);
                                    String dedupeParameter = inAppPurchaseManager.getDedupeParameter(bundle2, operationalData, bundle3, operationalData2, !z, true);
                                    if (dedupeParameter != null) {
                                        str2 = dedupeParameter;
                                    }
                                    if (dedupeParameter$default != null) {
                                        l = Long.valueOf(longValue);
                                        arrayList.add(new Pair(inAppPurchase4, Long.valueOf(longValue)));
                                        inAppPurchase3 = inAppPurchase4;
                                        str = dedupeParameter$default;
                                        z2 = true;
                                    } else {
                                        inAppPurchase3 = inAppPurchase4;
                                        str = dedupeParameter$default;
                                    }
                                }
                            }
                        }
                        inAppPurchase = inAppPurchase3;
                    }
                    if (str2 != null) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putString(Constants.IAP_TEST_DEDUP_RESULT, "1");
                        bundle.putString(Constants.IAP_TEST_DEDUP_KEY_USED, str2);
                    }
                    if (z2) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putString(Constants.IAP_NON_DEDUPED_EVENT_TIME, String.valueOf(l != null ? l.longValue() / ((long) 1000) : 0));
                        bundle.putString(Constants.IAP_ACTUAL_DEDUP_RESULT, "1");
                        bundle.putString(Constants.IAP_ACTUAL_DEDUP_KEY_USED, str);
                    }
                    if (z && !z2) {
                        ConcurrentHashMap<InAppPurchase, List<Pair<Long, Pair<Bundle, OperationalData>>>> concurrentHashMap = timesOfImplicitPurchases;
                        if (concurrentHashMap.get(inAppPurchase) == null) {
                            concurrentHashMap.put(inAppPurchase, new ArrayList());
                        }
                        List list6 = concurrentHashMap.get(inAppPurchase);
                        if (list6 != null) {
                            list6.add(new Pair(Long.valueOf(j), new Pair(bundle2, operationalData)));
                        }
                    } else if (!z && !z2) {
                        ConcurrentHashMap<InAppPurchase, List<Pair<Long, Pair<Bundle, OperationalData>>>> concurrentHashMap2 = timesOfManualPurchases;
                        if (concurrentHashMap2.get(inAppPurchase) == null) {
                            concurrentHashMap2.put(inAppPurchase, new ArrayList());
                        }
                        List list7 = concurrentHashMap2.get(inAppPurchase);
                        if (list7 != null) {
                            list7.add(new Pair(Long.valueOf(j), new Pair(bundle2, operationalData)));
                        }
                    }
                    i++;
                    list3 = list;
                    list4 = list2;
                    l2 = null;
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Pair pair4 = (Pair) it2.next();
                    List list8 = z ? timesOfManualPurchases.get(pair4.getFirst()) : timesOfImplicitPurchases.get(pair4.getFirst());
                    if (list8 != null) {
                        Iterator it3 = list8.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            int i3 = i2 + 1;
                            if (((Number) ((Pair) it3.next()).getFirst()).longValue() == ((Number) pair4.getSecond()).longValue()) {
                                list8.remove(i2);
                                break;
                            }
                            i2 = i3;
                        }
                        if (z) {
                            if (list8.isEmpty()) {
                                timesOfManualPurchases.remove(pair4.getFirst());
                            } else {
                                timesOfManualPurchases.put(pair4.getFirst(), list8);
                            }
                        } else if (list8.isEmpty()) {
                            timesOfImplicitPurchases.remove(pair4.getFirst());
                        } else {
                            timesOfImplicitPurchases.put(pair4.getFirst(), list8);
                        }
                    }
                }
                return bundle;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, InAppPurchaseManager.class);
                return null;
            }
        }
    }

    public static final void startTracking() {
        Class<InAppPurchaseManager> cls = InAppPurchaseManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (enabled.get()) {
                    InAppPurchaseUtils.BillingClientVersion HISPj7KHQ7 = INSTANCE.HISPj7KHQ7();
                    int i = WhenMappings.$EnumSwitchMapping$0[HISPj7KHQ7.ordinal()];
                    if (i == 2) {
                        InAppPurchaseActivityLifecycleTracker.startIapLogging(InAppPurchaseUtils.BillingClientVersion.V1);
                    } else if (i != 3) {
                        if (i == 4) {
                            if (FeatureManager.isEnabled(FeatureManager.Feature.IapLoggingLib5To7)) {
                                InAppPurchaseAutoLogger.startIapLogging(FacebookSdk.getApplicationContext(), HISPj7KHQ7);
                            }
                        }
                    } else if (FeatureManager.isEnabled(FeatureManager.Feature.IapLoggingLib2)) {
                        InAppPurchaseAutoLogger.startIapLogging(FacebookSdk.getApplicationContext(), HISPj7KHQ7);
                    } else {
                        InAppPurchaseActivityLifecycleTracker.startIapLogging(InAppPurchaseUtils.BillingClientVersion.V2_V4);
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007e, code lost:
        return com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V5_V7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007f, code lost:
        com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0082, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x007c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion HISPj7KHQ7() {
        /*
            r6 = this;
            java.lang.String r0 = "GPBL."
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r6)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            android.content.Context r1 = com.facebook.FacebookSdk.getApplicationContext()     // Catch:{ Exception -> 0x007c }
            android.content.pm.PackageManager r3 = r1.getPackageManager()     // Catch:{ Exception -> 0x007c }
            java.lang.String r1 = r1.getPackageName()     // Catch:{ Exception -> 0x007c }
            r4 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r1 = r3.getApplicationInfo(r1, r4)     // Catch:{ Exception -> 0x007c }
            java.lang.String r3 = "context.packageManager.g…TA_DATA\n                )"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r3)     // Catch:{ Exception -> 0x007c }
            android.os.Bundle r1 = r1.metaData     // Catch:{ Exception -> 0x007c }
            java.lang.String r3 = "com.google.android.play.billingclient.version"
            java.lang.String r1 = r1.getString(r3)     // Catch:{ Exception -> 0x007c }
            if (r1 != 0) goto L_0x0030
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r0 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.NONE     // Catch:{ Exception -> 0x007c }
            return r0
        L_0x002e:
            r0 = move-exception
            goto L_0x007f
        L_0x0030:
            java.lang.String r3 = "."
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch:{ Exception -> 0x007c }
            r4 = 2
            r5 = 3
            java.util.List r3 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r1, r3, r5, r4)     // Catch:{ Exception -> 0x007c }
            int r4 = r1.length()     // Catch:{ Exception -> 0x007c }
            if (r4 != 0) goto L_0x0045
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r0 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V5_V7     // Catch:{ Exception -> 0x007c }
            return r0
        L_0x0045:
            java.lang.String r0 = r0.concat(r1)     // Catch:{ Exception -> 0x007c }
            java.lang.Class<com.facebook.appevents.iap.InAppPurchaseManager> r1 = com.facebook.appevents.iap.InAppPurchaseManager.class
            boolean r4 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ Exception -> 0x007c }
            if (r4 == 0) goto L_0x0052
            goto L_0x0059
        L_0x0052:
            specificBillingLibraryVersion = r0     // Catch:{ all -> 0x0055 }
            goto L_0x0059
        L_0x0055:
            r0 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r1)     // Catch:{ Exception -> 0x007c }
        L_0x0059:
            r0 = 0
            java.lang.Object r0 = r3.get(r0)     // Catch:{ Exception -> 0x007c }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x007c }
            java.lang.Integer r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r0)     // Catch:{ Exception -> 0x007c }
            if (r0 == 0) goto L_0x0079
            int r0 = r0.intValue()     // Catch:{ Exception -> 0x007c }
            r1 = 1
            if (r0 != r1) goto L_0x0070
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r0 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V1     // Catch:{ Exception -> 0x007c }
            goto L_0x0078
        L_0x0070:
            r1 = 5
            if (r0 >= r1) goto L_0x0076
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r0 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V2_V4     // Catch:{ Exception -> 0x007c }
            goto L_0x0078
        L_0x0076:
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r0 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V5_V7     // Catch:{ Exception -> 0x007c }
        L_0x0078:
            return r0
        L_0x0079:
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r0 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V5_V7     // Catch:{ Exception -> 0x007c }
            return r0
        L_0x007c:
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r0 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V5_V7     // Catch:{ all -> 0x002e }
            return r0
        L_0x007f:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseManager.HISPj7KHQ7():com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion");
    }

    @Nullable
    public final String getDedupeParameter(@Nullable Bundle bundle, @Nullable OperationalData operationalData, @Nullable Bundle bundle2, @Nullable OperationalData operationalData2, boolean z, boolean z2) {
        List<Pair<String, List<String>>> list;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        if (z2) {
            try {
                list = InAppPurchaseDedupeConfig.INSTANCE.getTestDedupeParameters(z);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return null;
            }
        } else {
            list = InAppPurchaseDedupeConfig.INSTANCE.getDedupeParameters(z);
        }
        if (list == null) {
            return null;
        }
        for (Pair next : list) {
            Object parameter = OperationalData.Companion.getParameter(OperationalDataEnum.IAPParameters, (String) next.getFirst(), bundle, operationalData);
            String str = parameter instanceof String ? (String) parameter : null;
            if (str != null) {
                if (str.length() != 0) {
                    for (String str2 : (List) next.getSecond()) {
                        Object parameter2 = OperationalData.Companion.getParameter(OperationalDataEnum.IAPParameters, str2, bundle2, operationalData2);
                        String str3 = parameter2 instanceof String ? (String) parameter2 : null;
                        if (str3 != null) {
                            if (str3.length() != 0) {
                                if (C8255OooO0o0.OooO0o(str3, str)) {
                                    return z ? (String) next.getFirst() : str2;
                                }
                            }
                        }
                    }
                    continue;
                }
            }
        }
        return null;
    }
}
