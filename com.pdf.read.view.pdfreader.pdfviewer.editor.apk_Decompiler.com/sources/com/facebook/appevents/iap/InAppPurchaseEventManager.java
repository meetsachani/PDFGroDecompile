package com.facebook.appevents.iap;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.FacebookSdk;
import com.facebook.appevents.internal.Constants;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class InAppPurchaseEventManager {
    @NotNull
    private static final String AS_INTERFACE = "asInterface";
    private static final int CACHE_CLEAR_TIME_LIMIT_SEC = 604800;
    @NotNull
    private static final String DETAILS_LIST = "DETAILS_LIST";
    @NotNull
    private static final String GET_PURCHASES = "getPurchases";
    @NotNull
    private static final String GET_PURCHASE_HISTORY = "getPurchaseHistory";
    @NotNull
    private static final String GET_SKU_DETAILS = "getSkuDetails";
    @NotNull
    private static final String INAPP = "inapp";
    @NotNull
    private static final String INAPP_CONTINUATION_TOKEN = "INAPP_CONTINUATION_TOKEN";
    @NotNull
    private static final String INAPP_PURCHASE_DATA_LIST = "INAPP_PURCHASE_DATA_LIST";
    @NotNull
    public static final InAppPurchaseEventManager INSTANCE = new Object();
    @NotNull
    private static final String IN_APP_BILLING_SERVICE = "com.android.vending.billing.IInAppBillingService";
    @NotNull
    private static final String IN_APP_BILLING_SERVICE_STUB = "com.android.vending.billing.IInAppBillingService$Stub";
    @NotNull
    private static final String IS_BILLING_SUPPORTED = "isBillingSupported";
    @NotNull
    private static final String ITEM_ID_LIST = "ITEM_ID_LIST";
    @NotNull
    private static final String LAST_CLEARED_TIME = "LAST_CLEARED_TIME";
    private static final int MAX_QUERY_PURCHASE_NUM = 30;
    private static final String PACKAGE_NAME = FacebookSdk.getApplicationContext().getPackageName();
    private static final int PURCHASE_EXPIRE_TIME_SEC = 86400;
    @NotNull
    private static final String PURCHASE_INAPP_STORE = "com.facebook.internal.PURCHASE";
    private static final int PURCHASE_STOP_QUERY_TIME_SEC = 1200;
    @NotNull
    private static final String RESPONSE_CODE = "RESPONSE_CODE";
    @NotNull
    private static final String SKU_DETAILS_STORE = "com.facebook.internal.SKU_DETAILS";
    private static final int SKU_DETAIL_EXPIRE_TIME_SEC = 43200;
    @NotNull
    private static final String SUBSCRIPTION = "subs";
    @NotNull
    private static final HashMap<String, Class<?>> classMap = new HashMap<>();
    @NotNull
    private static final HashMap<String, Method> methodMap = new HashMap<>();
    private static final SharedPreferences purchaseInappSharedPrefs = FacebookSdk.getApplicationContext().getSharedPreferences(PURCHASE_INAPP_STORE, 0);
    private static final SharedPreferences skuDetailSharedPrefs = FacebookSdk.getApplicationContext().getSharedPreferences(SKU_DETAILS_STORE, 0);

    @Nullable
    public static final Object asInterface(@NotNull Context context, @Nullable IBinder iBinder) {
        Class<InAppPurchaseEventManager> cls = InAppPurchaseEventManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context, "context");
            return INSTANCE.cWbN6pumKk(context, IN_APP_BILLING_SERVICE_STUB, AS_INTERFACE, (Object) null, new Object[]{iBinder});
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void clearSkuDetailsCache() {
        Class<InAppPurchaseEventManager> cls = InAppPurchaseEventManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                SharedPreferences sharedPreferences = skuDetailSharedPrefs;
                long j = sharedPreferences.getLong(LAST_CLEARED_TIME, 0);
                if (j == 0) {
                    sharedPreferences.edit().putLong(LAST_CLEARED_TIME, currentTimeMillis).apply();
                } else if (currentTimeMillis - j > TelemetryConfig.DEFAULT_EVENT_TTL_SEC) {
                    sharedPreferences.edit().clear().putLong(LAST_CLEARED_TIME, currentTimeMillis).apply();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r3 = INSTANCE;
        r4 = r3.Wja3o2vx62(r6, IN_APP_BILLING_SERVICE);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.ArrayList<java.lang.String> getPurchaseHistoryInapp(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.Nullable java.lang.Object r7) {
        /*
            java.lang.Class<com.facebook.appevents.iap.InAppPurchaseEventManager> r0 = com.facebook.appevents.iap.InAppPurchaseEventManager.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            java.lang.String r1 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r1)     // Catch:{ all -> 0x0034 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r1.<init>()     // Catch:{ all -> 0x0034 }
            if (r7 != 0) goto L_0x0017
            return r1
        L_0x0017:
            com.facebook.appevents.iap.InAppPurchaseEventManager r3 = INSTANCE     // Catch:{ all -> 0x0034 }
            java.lang.String r4 = "com.android.vending.billing.IInAppBillingService"
            java.lang.Class r4 = r3.Wja3o2vx62(r6, r4)     // Catch:{ all -> 0x0034 }
            if (r4 != 0) goto L_0x0022
            return r1
        L_0x0022:
            java.lang.String r5 = "getPurchaseHistory"
            java.lang.reflect.Method r4 = r3.eyd3OXAZgV(r4, r5)     // Catch:{ all -> 0x0034 }
            if (r4 != 0) goto L_0x002b
            return r1
        L_0x002b:
            java.util.ArrayList r6 = r3.DxDJysLV5r(r6, r7)     // Catch:{ all -> 0x0034 }
            java.util.ArrayList r6 = r3.HISPj7KHQ7(r6)     // Catch:{ all -> 0x0034 }
            return r6
        L_0x0034:
            r6 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r6, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseEventManager.getPurchaseHistoryInapp(android.content.Context, java.lang.Object):java.util.ArrayList");
    }

    @NotNull
    public static final ArrayList<String> getPurchasesInapp(@NotNull Context context, @Nullable Object obj) {
        Class<InAppPurchaseEventManager> cls = InAppPurchaseEventManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context, "context");
            InAppPurchaseEventManager inAppPurchaseEventManager = INSTANCE;
            return inAppPurchaseEventManager.HISPj7KHQ7(inAppPurchaseEventManager.BsUTWEAMAI(context, INAPP, obj));
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final ArrayList<String> getPurchasesSubs(@NotNull Context context, @Nullable Object obj) {
        Class<InAppPurchaseEventManager> cls = InAppPurchaseEventManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context, "context");
            InAppPurchaseEventManager inAppPurchaseEventManager = INSTANCE;
            return inAppPurchaseEventManager.HISPj7KHQ7(inAppPurchaseEventManager.BsUTWEAMAI(context, SUBSCRIPTION, obj));
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final Map<String, String> getSkuDetails(@NotNull Context context, @NotNull ArrayList<String> arrayList, @Nullable Object obj, boolean z) {
        Class<InAppPurchaseEventManager> cls = InAppPurchaseEventManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(arrayList, "skuList");
            LinkedHashMap OyIbF7L6XB = INSTANCE.OyIbF7L6XB(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                if (!OyIbF7L6XB.containsKey(next)) {
                    arrayList2.add(next);
                }
            }
            OyIbF7L6XB.putAll(INSTANCE.R7N8DF4OVS(context, arrayList2, obj, z));
            return OyIbF7L6XB;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x005a A[EDGE_INSN: B:26:0x005a->B:22:0x005a ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList BsUTWEAMAI(android.content.Context r13, java.lang.String r14, java.lang.Object r15) {
        /*
            r12 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r12)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0051 }
            r0.<init>()     // Catch:{ all -> 0x0051 }
            if (r15 != 0) goto L_0x0010
            return r0
        L_0x0010:
            boolean r2 = r12.SJowARcXwM(r13, r14, r15)     // Catch:{ all -> 0x0051 }
            if (r2 == 0) goto L_0x005a
            r2 = 0
            r3 = r1
        L_0x0018:
            r4 = 3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0051 }
            java.lang.String r5 = PACKAGE_NAME     // Catch:{ all -> 0x0051 }
            java.lang.Object[] r11 = new java.lang.Object[]{r4, r5, r14, r3}     // Catch:{ all -> 0x0051 }
            java.lang.String r8 = "com.android.vending.billing.IInAppBillingService"
            java.lang.String r9 = "getPurchases"
            r6 = r12
            r7 = r13
            r10 = r15
            java.lang.Object r3 = r6.cWbN6pumKk(r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0051 }
            if (r3 == 0) goto L_0x0053
            android.os.Bundle r3 = (android.os.Bundle) r3     // Catch:{ all -> 0x0051 }
            java.lang.String r4 = "RESPONSE_CODE"
            int r4 = r3.getInt(r4)     // Catch:{ all -> 0x0051 }
            if (r4 != 0) goto L_0x0053
            java.lang.String r4 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r4 = r3.getStringArrayList(r4)     // Catch:{ all -> 0x0051 }
            if (r4 == 0) goto L_0x005a
            int r5 = r4.size()     // Catch:{ all -> 0x0051 }
            int r2 = r2 + r5
            r0.addAll(r4)     // Catch:{ all -> 0x0051 }
            java.lang.String r4 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r3 = r3.getString(r4)     // Catch:{ all -> 0x0051 }
            goto L_0x0054
        L_0x0051:
            r13 = move-exception
            goto L_0x005b
        L_0x0053:
            r3 = r1
        L_0x0054:
            r4 = 30
            if (r2 >= r4) goto L_0x005a
            if (r3 != 0) goto L_0x0018
        L_0x005a:
            return r0
        L_0x005b:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r13, r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseEventManager.BsUTWEAMAI(android.content.Context, java.lang.String, java.lang.Object):java.util.ArrayList");
    }

    public final ArrayList DxDJysLV5r(Context context, Object obj) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (SJowARcXwM(context, INAPP, obj)) {
                int i = 0;
                boolean z = false;
                String str = null;
                while (true) {
                    Object cWbN6pumKk = cWbN6pumKk(context, IN_APP_BILLING_SERVICE, GET_PURCHASE_HISTORY, obj, new Object[]{6, PACKAGE_NAME, INAPP, str, new Bundle()});
                    if (cWbN6pumKk != null) {
                        long currentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle = (Bundle) cWbN6pumKk;
                        if (bundle.getInt(RESPONSE_CODE) == 0) {
                            ArrayList<String> stringArrayList = bundle.getStringArrayList(INAPP_PURCHASE_DATA_LIST);
                            if (stringArrayList != null) {
                                Iterator<String> it2 = stringArrayList.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    String next = it2.next();
                                    try {
                                        if (currentTimeMillis - (new JSONObject(next).getLong(Constants.GP_IAP_PURCHASE_TIME) / 1000) > 1200) {
                                            z = true;
                                            break;
                                        }
                                        arrayList.add(next);
                                        i++;
                                    } catch (JSONException unused) {
                                    }
                                }
                                str = bundle.getString(INAPP_CONTINUATION_TOKEN);
                                if (i >= 30 || str == null || z) {
                                    break;
                                }
                            }
                        }
                    }
                    str = null;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final ArrayList HISPj7KHQ7(ArrayList arrayList) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            SharedPreferences.Editor edit = purchaseInappSharedPrefs.edit();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("productId");
                    long j = jSONObject.getLong(Constants.GP_IAP_PURCHASE_TIME);
                    String string2 = jSONObject.getString("purchaseToken");
                    if (currentTimeMillis - (j / 1000) <= 86400) {
                        if (!C8255OooO0o0.OooO0o(purchaseInappSharedPrefs.getString(string, ""), string2)) {
                            edit.putString(string, string2);
                            arrayList2.add(str);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            edit.apply();
            return arrayList2;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final void OooO00o(LinkedHashMap linkedHashMap) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                SharedPreferences.Editor edit = skuDetailSharedPrefs.edit();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    edit.putString((String) entry.getKey(), currentTimeMillis + ';' + ((String) entry.getValue()));
                }
                edit.apply();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final LinkedHashMap OyIbF7L6XB(ArrayList arrayList) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                String string = skuDetailSharedPrefs.getString(str, (String) null);
                if (string != null) {
                    List o0000OO = OooOO0.o0000OO(string, new String[]{";"}, 2, 2);
                    if (currentTimeMillis - Long.parseLong((String) o0000OO.get(0)) < 43200) {
                        C8255OooO0o0.OooOO0o(str, AppLovinEventParameters.PRODUCT_IDENTIFIER);
                        linkedHashMap.put(str, o0000OO.get(1));
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final LinkedHashMap R7N8DF4OVS(Context context, ArrayList arrayList, Object obj, boolean z) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null) {
                if (!arrayList.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList(ITEM_ID_LIST, arrayList);
                    Object cWbN6pumKk = cWbN6pumKk(context, IN_APP_BILLING_SERVICE, GET_SKU_DETAILS, obj, new Object[]{3, PACKAGE_NAME, z ? SUBSCRIPTION : INAPP, bundle});
                    if (cWbN6pumKk != null) {
                        Bundle bundle2 = (Bundle) cWbN6pumKk;
                        if (bundle2.getInt(RESPONSE_CODE) == 0) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList(DETAILS_LIST);
                            if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    Object obj2 = arrayList.get(i);
                                    C8255OooO0o0.OooOO0o(obj2, "skuList[i]");
                                    String str = stringArrayList.get(i);
                                    C8255OooO0o0.OooOO0o(str, "skuDetailsList[i]");
                                    linkedHashMap.put(obj2, str);
                                }
                            }
                            OooO00o(linkedHashMap);
                        }
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final boolean SJowARcXwM(Context context, String str, Object obj) {
        if (CrashShieldHandler.isObjectCrashing(this) || obj == null) {
            return false;
        }
        try {
            Object cWbN6pumKk = cWbN6pumKk(context, IN_APP_BILLING_SERVICE, IS_BILLING_SUPPORTED, obj, new Object[]{3, PACKAGE_NAME, str});
            return cWbN6pumKk != null && ((Integer) cWbN6pumKk).intValue() == 0;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final Class Wja3o2vx62(Context context, String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            HashMap<String, Class<?>> hashMap = classMap;
            Class cls = hashMap.get(str);
            if (cls != null) {
                return cls;
            }
            Class<?> classFromContext$facebook_core_release = InAppPurchaseUtils.getClassFromContext$facebook_core_release(context, str);
            if (classFromContext$facebook_core_release != null) {
                hashMap.put(str, classFromContext$facebook_core_release);
            }
            return classFromContext$facebook_core_release;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final Object cWbN6pumKk(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method eyd3OXAZgV;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            Class Wja3o2vx62 = Wja3o2vx62(context, str);
            if (Wja3o2vx62 == null || (eyd3OXAZgV = eyd3OXAZgV(Wja3o2vx62, str2)) == null) {
                return null;
            }
            return InAppPurchaseUtils.invokeMethod(Wja3o2vx62, eyd3OXAZgV, obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.reflect.Method eyd3OXAZgV(java.lang.Class r7, java.lang.String r8) {
        /*
            r6 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r6)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            java.util.HashMap<java.lang.String, java.lang.reflect.Method> r0 = methodMap     // Catch:{ all -> 0x0034 }
            java.lang.Object r2 = r0.get(r8)     // Catch:{ all -> 0x0034 }
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x0013
            return r2
        L_0x0013:
            int r2 = r8.hashCode()     // Catch:{ all -> 0x0034 }
            java.lang.Class<android.os.Bundle> r3 = android.os.Bundle.class
            java.lang.String r4 = "TYPE"
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            switch(r2) {
                case -1801122596: goto L_0x006d;
                case -1450694211: goto L_0x005a;
                case -1123215065: goto L_0x004a;
                case -594356707: goto L_0x0037;
                case -573310373: goto L_0x0021;
                default: goto L_0x0020;
            }
        L_0x0020:
            goto L_0x0075
        L_0x0021:
            java.lang.String r2 = "getSkuDetails"
            boolean r2 = r8.equals(r2)     // Catch:{ all -> 0x0034 }
            if (r2 != 0) goto L_0x002a
            goto L_0x0075
        L_0x002a:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)     // Catch:{ all -> 0x0034 }
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r5, r5, r3}     // Catch:{ all -> 0x0034 }
            goto L_0x0080
        L_0x0034:
            r7 = move-exception
            goto L_0x009c
        L_0x0037:
            java.lang.String r2 = "getPurchaseHistory"
            boolean r2 = r8.equals(r2)     // Catch:{ all -> 0x0034 }
            if (r2 != 0) goto L_0x0040
            goto L_0x0075
        L_0x0040:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)     // Catch:{ all -> 0x0034 }
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r5, r5, r5, r3}     // Catch:{ all -> 0x0034 }
            goto L_0x0080
        L_0x004a:
            java.lang.String r2 = "asInterface"
            boolean r2 = r8.equals(r2)     // Catch:{ all -> 0x0034 }
            if (r2 != 0) goto L_0x0053
            goto L_0x0075
        L_0x0053:
            java.lang.Class<android.os.IBinder> r2 = android.os.IBinder.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch:{ all -> 0x0034 }
            goto L_0x0080
        L_0x005a:
            java.lang.String r2 = "isBillingSupported"
            boolean r2 = r8.equals(r2)     // Catch:{ all -> 0x0034 }
            if (r2 != 0) goto L_0x0063
            goto L_0x0075
        L_0x0063:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)     // Catch:{ all -> 0x0034 }
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r5, r5}     // Catch:{ all -> 0x0034 }
            goto L_0x0080
        L_0x006d:
            java.lang.String r2 = "getPurchases"
            boolean r2 = r8.equals(r2)     // Catch:{ all -> 0x0034 }
            if (r2 != 0) goto L_0x0077
        L_0x0075:
            r2 = r1
            goto L_0x0080
        L_0x0077:
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)     // Catch:{ all -> 0x0034 }
            java.lang.Class[] r2 = new java.lang.Class[]{r2, r5, r5, r5}     // Catch:{ all -> 0x0034 }
        L_0x0080:
            if (r2 != 0) goto L_0x008b
            java.lang.Class[] r2 = new java.lang.Class[]{r1}     // Catch:{ all -> 0x0034 }
            java.lang.reflect.Method r7 = com.facebook.appevents.iap.InAppPurchaseUtils.getDeclaredMethod$facebook_core_release(r7, r8, r2)     // Catch:{ all -> 0x0034 }
            goto L_0x0096
        L_0x008b:
            int r3 = r2.length     // Catch:{ all -> 0x0034 }
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)     // Catch:{ all -> 0x0034 }
            java.lang.Class[] r2 = (java.lang.Class[]) r2     // Catch:{ all -> 0x0034 }
            java.lang.reflect.Method r7 = com.facebook.appevents.iap.InAppPurchaseUtils.getDeclaredMethod$facebook_core_release(r7, r8, r2)     // Catch:{ all -> 0x0034 }
        L_0x0096:
            if (r7 == 0) goto L_0x009b
            r0.put(r8, r7)     // Catch:{ all -> 0x0034 }
        L_0x009b:
            return r7
        L_0x009c:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r7, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseEventManager.eyd3OXAZgV(java.lang.Class, java.lang.String):java.lang.reflect.Method");
    }

    public final boolean hasFreeTrialPeirod(@NotNull String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "skuDetail");
            try {
                String optString = new JSONObject(str).optString(Constants.GP_IAP_FREE_TRIAL_PERIOD);
                return optString != null && optString.length() > 0;
            } catch (JSONException unused) {
                return false;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }
}
