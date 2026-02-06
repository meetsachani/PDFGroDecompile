package com.facebook.appevents.iap;

import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.ironsource.d9;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0O0ooOO.C3955Wja3o2vx62;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class InAppPurchaseBillingClientWrapperV2V4 implements InAppPurchaseBillingClientWrapper {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final String TAG = InAppPurchaseBillingClientWrapperV2V4.class.getCanonicalName();
    @NotNull
    private static final Map<String, JSONObject> iapPurchaseDetailsMap = new ConcurrentHashMap();
    @Nullable
    private static InAppPurchaseBillingClientWrapperV2V4 instance;
    @NotNull
    private static final AtomicBoolean isServiceConnected = new AtomicBoolean(false);
    @NotNull
    private static final Map<String, JSONObject> skuDetailsMap = new ConcurrentHashMap();
    @NotNull
    private static final Map<String, JSONObject> subsPurchaseDetailsMap = new ConcurrentHashMap();
    @NotNull
    private final Object billingClient;
    @NotNull
    private final Class<?> billingClientClazz;
    @NotNull
    private final Method getOriginalJsonMethod;
    @NotNull
    private final Method getOriginalJsonPurchaseHistoryMethod;
    @NotNull
    private final Method getOriginalJsonSkuMethod;
    @NotNull
    private final Method getPurchaseListMethod;
    @NotNull
    private final InAppPurchaseSkuDetailsWrapper inAppPurchaseSkuDetailsWrapper;
    @NotNull
    private final Class<?> purchaseClazz;
    @NotNull
    private final Class<?> purchaseHistoryRecordClazz;
    @NotNull
    private final Class<?> purchaseHistoryResponseListenerClazz;
    @NotNull
    private final Class<?> purchaseResultClazz;
    @NotNull
    private final Method queryPurchaseHistoryAsyncMethod;
    @NotNull
    private final Method queryPurchasesMethod;
    @NotNull
    private final Method querySkuDetailsAsyncMethod;
    @NotNull
    private final Class<?> skuDetailsClazz;
    @NotNull
    private final Class<?> skuDetailsResponseListenerClazz;

    public static final class BillingClientStateListenerWrapper implements InvocationHandler {
        @Nullable
        private final Runnable runnable;

        public BillingClientStateListenerWrapper(@Nullable Runnable runnable2) {
            this.runnable = runnable2;
        }

        @Nullable
        public Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            Method method2;
            if (CrashShieldHandler.isObjectCrashing(this)) {
                return null;
            }
            try {
                C8255OooO0o0.OooOOO0(obj, "proxy");
                C8255OooO0o0.OooOOO0(method, "m");
                if (C8255OooO0o0.OooO0o(method.getName(), InAppPurchaseConstants.METHOD_ON_BILLING_SETUP_FINISHED)) {
                    Object o00oO0O = objArr != null ? C8179OooO0oO.o00oO0O(0, objArr) : null;
                    Class<?> cls = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_BILLING_RESULT);
                    if (!(cls == null || (method2 = InAppPurchaseUtils.getMethod(cls, InAppPurchaseConstants.METHOD_GET_RESPONSE_CODE, new Class[0])) == null || !C8255OooO0o0.OooO0o(InAppPurchaseUtils.invokeMethod(cls, method2, o00oO0O, new Object[0]), 0))) {
                        InAppPurchaseBillingClientWrapperV2V4.Companion.isServiceConnected().set(true);
                        Runnable runnable2 = this.runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                } else {
                    String name = method.getName();
                    C8255OooO0o0.OooOO0o(name, "m.name");
                    if (C8337OooOOo0.o00O0O(name, InAppPurchaseConstants.METHOD_ON_BILLING_SERVICE_DISCONNECTED, false)) {
                        InAppPurchaseBillingClientWrapperV2V4.Companion.isServiceConnected().set(false);
                    }
                }
                return null;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return null;
            }
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        /* JADX WARNING: Removed duplicated region for block: B:39:0x012a  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x0135  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4 HISPj7KHQ7(android.content.Context r25) {
            /*
                com.facebook.appevents.iap.InAppPurchaseSkuDetailsWrapper$Companion r0 = com.facebook.appevents.iap.InAppPurchaseSkuDetailsWrapper.Companion
                com.facebook.appevents.iap.InAppPurchaseSkuDetailsWrapper r17 = r0.getOrCreateInstance()
                r0 = 0
                if (r17 != 0) goto L_0x000a
                return r0
            L_0x000a:
                java.lang.String r1 = "com.android.billingclient.api.BillingClient"
                java.lang.Class r3 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r1 = "com.android.billingclient.api.Purchase"
                java.lang.Class r5 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r1 = "com.android.billingclient.api.Purchase$PurchasesResult"
                java.lang.Class r4 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r1 = "com.android.billingclient.api.SkuDetails"
                java.lang.Class r6 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r1 = "com.android.billingclient.api.PurchaseHistoryRecord"
                java.lang.Class r7 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r1 = "com.android.billingclient.api.SkuDetailsResponseListener"
                java.lang.Class r8 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r1 = "com.android.billingclient.api.PurchaseHistoryResponseListener"
                java.lang.Class r9 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r1 = "Failed to create Google Play billing library wrapper for in-app purchase auto-logging"
                if (r3 == 0) goto L_0x015a
                if (r4 == 0) goto L_0x015a
                if (r5 == 0) goto L_0x015a
                if (r6 == 0) goto L_0x015a
                if (r8 == 0) goto L_0x015a
                if (r7 == 0) goto L_0x015a
                if (r9 != 0) goto L_0x0046
                goto L_0x015a
            L_0x0046:
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.Class[] r10 = new java.lang.Class[]{r2}
                java.lang.String r11 = "queryPurchases"
                java.lang.reflect.Method r10 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r11, r10)
                r11 = 0
                java.lang.Class[] r12 = new java.lang.Class[r11]
                java.lang.String r13 = "getPurchasesList"
                java.lang.reflect.Method r12 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r4, r13, r12)
                java.lang.Class[] r13 = new java.lang.Class[r11]
                java.lang.String r14 = "getOriginalJson"
                java.lang.reflect.Method r13 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r5, r14, r13)
                java.lang.Class[] r15 = new java.lang.Class[r11]
                java.lang.reflect.Method r15 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r6, r14, r15)
                java.lang.Class[] r0 = new java.lang.Class[r11]
                java.lang.reflect.Method r14 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r7, r14, r0)
                java.lang.Class r0 = r17.getSkuDetailsParamsClazz()
                java.lang.Class[] r0 = new java.lang.Class[]{r0, r8}
                java.lang.String r11 = "querySkuDetailsAsync"
                java.lang.reflect.Method r0 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r11, r0)
                java.lang.String r11 = "queryPurchaseHistoryAsync"
                java.lang.Class[] r2 = new java.lang.Class[]{r2, r9}
                java.lang.reflect.Method r19 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r11, r2)
                if (r10 == 0) goto L_0x0151
                if (r12 == 0) goto L_0x0151
                if (r13 == 0) goto L_0x0151
                if (r15 == 0) goto L_0x0151
                if (r14 == 0) goto L_0x0151
                if (r0 == 0) goto L_0x0151
                if (r19 != 0) goto L_0x0097
                goto L_0x0151
            L_0x0097:
                java.lang.String r1 = "com.android.billingclient.api.BillingClient$Builder"
                java.lang.Class r1 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r2 = "com.android.billingclient.api.PurchasesUpdatedListener"
                java.lang.Class r2 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r2)
                if (r1 == 0) goto L_0x00a7
                if (r2 != 0) goto L_0x00b2
            L_0x00a7:
                r20 = r0
                r24 = r12
                r23 = r13
                r21 = r14
                r22 = r15
                goto L_0x00f8
            L_0x00b2:
                java.lang.Class<android.content.Context> r11 = android.content.Context.class
                java.lang.Class[] r11 = new java.lang.Class[]{r11}
                r20 = r0
                java.lang.String r0 = "newBuilder"
                java.lang.reflect.Method r0 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r0, r11)
                java.lang.String r11 = "enablePendingPurchases"
                r21 = r14
                r22 = r15
                r14 = 0
                java.lang.Class[] r15 = new java.lang.Class[r14]
                java.lang.reflect.Method r11 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r1, r11, r15)
                java.lang.String r15 = "setListener"
                java.lang.Class[] r14 = new java.lang.Class[]{r2}
                java.lang.reflect.Method r14 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r1, r15, r14)
                java.lang.String r15 = "build"
                r24 = r12
                r23 = r13
                r13 = 0
                java.lang.Class[] r12 = new java.lang.Class[r13]
                java.lang.reflect.Method r12 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r1, r15, r12)
                if (r0 == 0) goto L_0x00f8
                if (r11 == 0) goto L_0x00f8
                if (r14 == 0) goto L_0x00f8
                if (r12 != 0) goto L_0x00ed
                goto L_0x00f8
            L_0x00ed:
                java.lang.Object[] r13 = new java.lang.Object[]{r25}
                r15 = 0
                java.lang.Object r0 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r3, r0, r15, r13)
                if (r0 != 0) goto L_0x00fa
            L_0x00f8:
                r2 = 0
                goto L_0x0128
            L_0x00fa:
                java.lang.ClassLoader r13 = r2.getClassLoader()
                java.lang.Class[] r2 = new java.lang.Class[]{r2}
                com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4$PurchasesUpdatedListenerWrapper r15 = new com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4$PurchasesUpdatedListenerWrapper
                r15.<init>()
                java.lang.Object r2 = java.lang.reflect.Proxy.newProxyInstance(r13, r2, r15)
                java.lang.Object[] r2 = new java.lang.Object[]{r2}
                java.lang.Object r0 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r1, r14, r0, r2)
                if (r0 != 0) goto L_0x0116
                goto L_0x00f8
            L_0x0116:
                r2 = 0
                java.lang.Object[] r13 = new java.lang.Object[r2]
                java.lang.Object r0 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r1, r11, r0, r13)
                if (r0 != 0) goto L_0x0121
                r0 = 0
                goto L_0x0127
            L_0x0121:
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.Object r0 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r1, r12, r0, r2)
            L_0x0127:
                r2 = r0
            L_0x0128:
                if (r2 != 0) goto L_0x0135
                java.lang.String r0 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4.access$getTAG$cp()
                java.lang.String r1 = "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging"
                android.util.Log.w(r0, r1)
                r0 = 0
                return r0
            L_0x0135:
                com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4 r0 = new com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4
                r1 = r0
                r18 = 0
                r11 = r24
                r12 = r23
                r13 = r22
                r14 = r21
                r15 = r20
                r16 = r19
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4.access$setInstance$cp(r0)
                com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4 r0 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4.access$getInstance$cp()
                return r0
            L_0x0151:
                java.lang.String r0 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4.access$getTAG$cp()
                android.util.Log.w(r0, r1)
                r0 = 0
                return r0
            L_0x015a:
                java.lang.String r2 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4.access$getTAG$cp()
                android.util.Log.w(r2, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4.Companion.HISPj7KHQ7(android.content.Context):com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4");
        }

        @NotNull
        public final Map<String, JSONObject> getIapPurchaseDetailsMap() {
            return InAppPurchaseBillingClientWrapperV2V4.access$getIapPurchaseDetailsMap$cp();
        }

        @Nullable
        public final synchronized InAppPurchaseBillingClientWrapperV2V4 getOrCreateInstance(@NotNull Context context) {
            InAppPurchaseBillingClientWrapperV2V4 access$getInstance$cp;
            C8255OooO0o0.OooOOO0(context, "context");
            access$getInstance$cp = InAppPurchaseBillingClientWrapperV2V4.access$getInstance$cp();
            if (access$getInstance$cp == null) {
                access$getInstance$cp = HISPj7KHQ7(context);
            }
            return access$getInstance$cp;
        }

        @NotNull
        public final Map<String, JSONObject> getSkuDetailsMap() {
            return InAppPurchaseBillingClientWrapperV2V4.access$getSkuDetailsMap$cp();
        }

        @NotNull
        public final Map<String, JSONObject> getSubsPurchaseDetailsMap() {
            return InAppPurchaseBillingClientWrapperV2V4.access$getSubsPurchaseDetailsMap$cp();
        }

        @NotNull
        public final AtomicBoolean isServiceConnected() {
            return InAppPurchaseBillingClientWrapperV2V4.access$isServiceConnected$cp();
        }
    }

    public final class PurchaseHistoryResponseListenerWrapper implements InvocationHandler {
        public final /* synthetic */ InAppPurchaseBillingClientWrapperV2V4 HISPj7KHQ7;
        @NotNull
        private Runnable completionHandler;
        @NotNull
        private InAppPurchaseUtils.IAPProductType skuType;

        public PurchaseHistoryResponseListenerWrapper(@NotNull InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4, @NotNull InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
            C8255OooO0o0.OooOOO0(iAPProductType, "skuType");
            C8255OooO0o0.OooOOO0(runnable, "completionHandler");
            this.HISPj7KHQ7 = inAppPurchaseBillingClientWrapperV2V4;
            this.skuType = iAPProductType;
            this.completionHandler = runnable;
        }

        public void invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4;
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    C8255OooO0o0.OooOOO0(obj, "proxy");
                    C8255OooO0o0.OooOOO0(method, "method");
                    if (C8255OooO0o0.OooO0o(method.getName(), InAppPurchaseConstants.METHOD_ON_PURCHASE_HISTORY_RESPONSE)) {
                        Object o00oO0O = objArr != null ? C8179OooO0oO.o00oO0O(1, objArr) : null;
                        if (o00oO0O == null) {
                            return;
                        }
                        if (o00oO0O instanceof List) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = ((List) o00oO0O).iterator();
                            while (true) {
                                boolean hasNext = it2.hasNext();
                                inAppPurchaseBillingClientWrapperV2V4 = this.HISPj7KHQ7;
                                if (!hasNext) {
                                    break;
                                }
                                try {
                                    Object invokeMethod = InAppPurchaseUtils.invokeMethod(InAppPurchaseBillingClientWrapperV2V4.access$getPurchaseHistoryRecordClazz$p(inAppPurchaseBillingClientWrapperV2V4), InAppPurchaseBillingClientWrapperV2V4.access$getGetOriginalJsonPurchaseHistoryMethod$p(inAppPurchaseBillingClientWrapperV2V4), it2.next(), new Object[0]);
                                    String str = invokeMethod instanceof String ? (String) invokeMethod : null;
                                    if (str != null) {
                                        JSONObject jSONObject = new JSONObject(str);
                                        if (jSONObject.has("productId")) {
                                            String string = jSONObject.getString("productId");
                                            C8255OooO0o0.OooOO0o(string, "skuID");
                                            arrayList.add(string);
                                            if (this.skuType == InAppPurchaseUtils.IAPProductType.INAPP) {
                                                InAppPurchaseBillingClientWrapperV2V4.Companion.getIapPurchaseDetailsMap().put(string, jSONObject);
                                            } else {
                                                InAppPurchaseBillingClientWrapperV2V4.Companion.getSubsPurchaseDetailsMap().put(string, jSONObject);
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                InAppPurchaseBillingClientWrapperV2V4.access$querySkuDetailsAsync(inAppPurchaseBillingClientWrapperV2V4, this.skuType, arrayList, this.completionHandler);
                            } else {
                                this.completionHandler.run();
                            }
                        }
                    }
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }
    }

    public static final class PurchasesUpdatedListenerWrapper implements InvocationHandler {
        @Nullable
        public Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            if (CrashShieldHandler.isObjectCrashing(this)) {
                return null;
            }
            try {
                C8255OooO0o0.OooOOO0(obj, "proxy");
                C8255OooO0o0.OooOOO0(method, "m");
                return null;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return null;
            }
        }
    }

    public final class SkuDetailsResponseListenerWrapper implements InvocationHandler {
        public final /* synthetic */ InAppPurchaseBillingClientWrapperV2V4 HISPj7KHQ7;
        @NotNull
        private Runnable completionHandler;

        public SkuDetailsResponseListenerWrapper(@NotNull InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4, Runnable runnable) {
            C8255OooO0o0.OooOOO0(runnable, "completionHandler");
            this.HISPj7KHQ7 = inAppPurchaseBillingClientWrapperV2V4;
            this.completionHandler = runnable;
        }

        public void invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4 = this.HISPj7KHQ7;
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    C8255OooO0o0.OooOOO0(obj, "proxy");
                    C8255OooO0o0.OooOOO0(method, "m");
                    if (C8255OooO0o0.OooO0o(method.getName(), InAppPurchaseConstants.METHOD_ON_SKU_DETAILS_RESPONSE)) {
                        Object o00oO0O = objArr != null ? C8179OooO0oO.o00oO0O(1, objArr) : null;
                        if (o00oO0O == null) {
                            return;
                        }
                        if (o00oO0O instanceof List) {
                            for (Object invokeMethod : (List) o00oO0O) {
                                try {
                                    Object invokeMethod2 = InAppPurchaseUtils.invokeMethod(InAppPurchaseBillingClientWrapperV2V4.access$getSkuDetailsClazz$p(inAppPurchaseBillingClientWrapperV2V4), InAppPurchaseBillingClientWrapperV2V4.access$getGetOriginalJsonSkuMethod$p(inAppPurchaseBillingClientWrapperV2V4), invokeMethod, new Object[0]);
                                    String str = invokeMethod2 instanceof String ? (String) invokeMethod2 : null;
                                    if (str != null) {
                                        JSONObject jSONObject = new JSONObject(str);
                                        if (jSONObject.has("productId")) {
                                            String string = jSONObject.getString("productId");
                                            Map<String, JSONObject> skuDetailsMap = InAppPurchaseBillingClientWrapperV2V4.Companion.getSkuDetailsMap();
                                            C8255OooO0o0.OooOO0o(string, "skuID");
                                            skuDetailsMap.put(string, jSONObject);
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                            }
                            this.completionHandler.run();
                        }
                    }
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }
    }

    public InAppPurchaseBillingClientWrapperV2V4(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, InAppPurchaseSkuDetailsWrapper inAppPurchaseSkuDetailsWrapper2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.billingClient = obj;
        this.billingClientClazz = cls;
        this.purchaseResultClazz = cls2;
        this.purchaseClazz = cls3;
        this.skuDetailsClazz = cls4;
        this.purchaseHistoryRecordClazz = cls5;
        this.skuDetailsResponseListenerClazz = cls6;
        this.purchaseHistoryResponseListenerClazz = cls7;
        this.queryPurchasesMethod = method;
        this.getPurchaseListMethod = method2;
        this.getOriginalJsonMethod = method3;
        this.getOriginalJsonSkuMethod = method4;
        this.getOriginalJsonPurchaseHistoryMethod = method5;
        this.querySkuDetailsAsyncMethod = method6;
        this.queryPurchaseHistoryAsyncMethod = method7;
        this.inAppPurchaseSkuDetailsWrapper = inAppPurchaseSkuDetailsWrapper2;
    }

    public static void HISPj7KHQ7(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(inAppPurchaseBillingClientWrapperV2V4, "this$0");
                C8255OooO0o0.OooOOO0(iAPProductType, "$productType");
                C8255OooO0o0.OooOOO0(runnable, "$completionHandler");
                InAppPurchaseUtils.invokeMethod(inAppPurchaseBillingClientWrapperV2V4.billingClientClazz, inAppPurchaseBillingClientWrapperV2V4.queryPurchaseHistoryAsyncMethod, inAppPurchaseBillingClientWrapperV2V4.getBillingClient(), iAPProductType.getType(), Proxy.newProxyInstance(inAppPurchaseBillingClientWrapperV2V4.purchaseHistoryResponseListenerClazz.getClassLoader(), new Class[]{inAppPurchaseBillingClientWrapperV2V4.purchaseHistoryResponseListenerClazz}, new PurchaseHistoryResponseListenerWrapper(inAppPurchaseBillingClientWrapperV2V4, iAPProductType, runnable)));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static void Wja3o2vx62(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(inAppPurchaseBillingClientWrapperV2V4, "this$0");
                C8255OooO0o0.OooOOO0(iAPProductType, "$productType");
                C8255OooO0o0.OooOOO0(runnable, "$completionHandler");
                Object invokeMethod = InAppPurchaseUtils.invokeMethod(inAppPurchaseBillingClientWrapperV2V4.purchaseResultClazz, inAppPurchaseBillingClientWrapperV2V4.getPurchaseListMethod, InAppPurchaseUtils.invokeMethod(inAppPurchaseBillingClientWrapperV2V4.billingClientClazz, inAppPurchaseBillingClientWrapperV2V4.queryPurchasesMethod, inAppPurchaseBillingClientWrapperV2V4.getBillingClient(), iAPProductType.getType()), new Object[0]);
                List<Object> list = invokeMethod instanceof List ? (List) invokeMethod : null;
                try {
                    ArrayList arrayList = new ArrayList();
                    if (list != null) {
                        for (Object invokeMethod2 : list) {
                            Object invokeMethod3 = InAppPurchaseUtils.invokeMethod(inAppPurchaseBillingClientWrapperV2V4.purchaseClazz, inAppPurchaseBillingClientWrapperV2V4.getOriginalJsonMethod, invokeMethod2, new Object[0]);
                            String str = invokeMethod3 instanceof String ? (String) invokeMethod3 : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has("productId")) {
                                    String string = jSONObject.getString("productId");
                                    arrayList.add(string);
                                    if (iAPProductType == InAppPurchaseUtils.IAPProductType.INAPP) {
                                        Map<String, JSONObject> map = iapPurchaseDetailsMap;
                                        C8255OooO0o0.OooOO0o(string, "skuID");
                                        map.put(string, jSONObject);
                                    } else {
                                        Map<String, JSONObject> map2 = subsPurchaseDetailsMap;
                                        C8255OooO0o0.OooOO0o(string, "skuID");
                                        map2.put(string, jSONObject);
                                    }
                                }
                            }
                        }
                        if (!CrashShieldHandler.isObjectCrashing(inAppPurchaseBillingClientWrapperV2V4)) {
                            try {
                                inAppPurchaseBillingClientWrapperV2V4.DxDJysLV5r(new C3377HISPj7KHQ7((Object) inAppPurchaseBillingClientWrapperV2V4, (Object) runnable, (Object) iAPProductType, (Object) arrayList, 14));
                            } catch (Throwable th) {
                                CrashShieldHandler.handleThrowable(th, inAppPurchaseBillingClientWrapperV2V4);
                            }
                        }
                    }
                } catch (JSONException unused) {
                }
            } catch (Throwable th2) {
                CrashShieldHandler.handleThrowable(th2, cls);
            }
        }
    }

    public static final /* synthetic */ Method access$getGetOriginalJsonPurchaseHistoryMethod$p(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return inAppPurchaseBillingClientWrapperV2V4.getOriginalJsonPurchaseHistoryMethod;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ Method access$getGetOriginalJsonSkuMethod$p(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return inAppPurchaseBillingClientWrapperV2V4.getOriginalJsonSkuMethod;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ Map access$getIapPurchaseDetailsMap$cp() {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return iapPurchaseDetailsMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ InAppPurchaseBillingClientWrapperV2V4 access$getInstance$cp() {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return instance;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ Class access$getPurchaseHistoryRecordClazz$p(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return inAppPurchaseBillingClientWrapperV2V4.purchaseHistoryRecordClazz;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ Class access$getSkuDetailsClazz$p(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return inAppPurchaseBillingClientWrapperV2V4.skuDetailsClazz;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ Map access$getSkuDetailsMap$cp() {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return skuDetailsMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ Map access$getSubsPurchaseDetailsMap$cp() {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return subsPurchaseDetailsMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ AtomicBoolean access$isServiceConnected$cp() {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return isServiceConnected;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void access$querySkuDetailsAsync(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4, InAppPurchaseUtils.IAPProductType iAPProductType, List list, Runnable runnable) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                inAppPurchaseBillingClientWrapperV2V4.getClass();
                if (!CrashShieldHandler.isObjectCrashing(inAppPurchaseBillingClientWrapperV2V4)) {
                    inAppPurchaseBillingClientWrapperV2V4.DxDJysLV5r(new C3377HISPj7KHQ7((Object) inAppPurchaseBillingClientWrapperV2V4, (Object) runnable, (Object) iAPProductType, (Object) list, 14));
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ void access$setInstance$cp(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                instance = inAppPurchaseBillingClientWrapperV2V4;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static void eyd3OXAZgV(InAppPurchaseBillingClientWrapperV2V4 inAppPurchaseBillingClientWrapperV2V4, InAppPurchaseUtils.IAPProductType iAPProductType, List list, Runnable runnable) {
        Class<InAppPurchaseBillingClientWrapperV2V4> cls = InAppPurchaseBillingClientWrapperV2V4.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(inAppPurchaseBillingClientWrapperV2V4, "this$0");
                C8255OooO0o0.OooOOO0(runnable, "$completionHandler");
                C8255OooO0o0.OooOOO0(iAPProductType, "$skuType");
                C8255OooO0o0.OooOOO0(list, "$skuIDs");
                Object newProxyInstance = Proxy.newProxyInstance(inAppPurchaseBillingClientWrapperV2V4.skuDetailsResponseListenerClazz.getClassLoader(), new Class[]{inAppPurchaseBillingClientWrapperV2V4.skuDetailsResponseListenerClazz}, new SkuDetailsResponseListenerWrapper(inAppPurchaseBillingClientWrapperV2V4, runnable));
                InAppPurchaseUtils.invokeMethod(inAppPurchaseBillingClientWrapperV2V4.billingClientClazz, inAppPurchaseBillingClientWrapperV2V4.querySkuDetailsAsyncMethod, inAppPurchaseBillingClientWrapperV2V4.getBillingClient(), inAppPurchaseBillingClientWrapperV2V4.inAppPurchaseSkuDetailsWrapper.getSkuDetailsParams(iAPProductType, list), newProxyInstance);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @Nullable
    public static final synchronized InAppPurchaseBillingClientWrapperV2V4 getOrCreateInstance(@NotNull Context context) {
        synchronized (InAppPurchaseBillingClientWrapperV2V4.class) {
            if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV2V4.class)) {
                return null;
            }
            try {
                InAppPurchaseBillingClientWrapperV2V4 orCreateInstance = Companion.getOrCreateInstance(context);
                return orCreateInstance;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV2V4.class);
                return null;
            }
        }
    }

    public final void BsUTWEAMAI(Runnable runnable) {
        Method method;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Class<?> cls = InAppPurchaseUtils.getClass(InAppPurchaseConstants.CLASSNAME_BILLING_CLIENT_STATE_LISTENER);
                if (cls != null && (method = InAppPurchaseUtils.getMethod(this.billingClientClazz, InAppPurchaseConstants.METHOD_START_CONNECTION, cls)) != null) {
                    InAppPurchaseUtils.invokeMethod(this.billingClientClazz, method, getBillingClient(), Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new BillingClientStateListenerWrapper(runnable)));
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void DxDJysLV5r(Runnable runnable) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (isServiceConnected.get()) {
                    runnable.run();
                } else {
                    BsUTWEAMAI(runnable);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    @NotNull
    public Object getBillingClient() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return this.billingClient;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public void queryPurchaseHistory(@NotNull InAppPurchaseUtils.IAPProductType iAPProductType, @NotNull Runnable runnable) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(iAPProductType, d9.h.m);
                C8255OooO0o0.OooOOO0(runnable, "completionHandler");
                DxDJysLV5r(new C3955Wja3o2vx62(this, iAPProductType, runnable, 0));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public void queryPurchases(@NotNull InAppPurchaseUtils.IAPProductType iAPProductType, @NotNull Runnable runnable) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(iAPProductType, d9.h.m);
                C8255OooO0o0.OooOOO0(runnable, "completionHandler");
                DxDJysLV5r(new C3955Wja3o2vx62(this, iAPProductType, runnable, 1));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
