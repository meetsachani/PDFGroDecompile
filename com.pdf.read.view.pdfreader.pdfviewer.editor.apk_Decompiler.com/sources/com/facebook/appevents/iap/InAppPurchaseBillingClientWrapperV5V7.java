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
import kotlin.text.Regex;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0O0ooOO.C3956eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooO0OO;
import oOOO0O0O.oO0oOo00.OooO0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class InAppPurchaseBillingClientWrapperV5V7 implements InAppPurchaseBillingClientWrapper {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final String TAG = InAppPurchaseBillingClientWrapperV5V7.class.getCanonicalName();
    @NotNull
    private static final Map<String, JSONObject> iapPurchaseDetailsMap = new ConcurrentHashMap();
    @Nullable
    private static InAppPurchaseBillingClientWrapperV5V7 instance;
    @NotNull
    private static final AtomicBoolean isServiceConnected = new AtomicBoolean(false);
    @NotNull
    private static final Map<String, JSONObject> productDetailsMap = new ConcurrentHashMap();
    @NotNull
    private static final Map<String, JSONObject> subsPurchaseDetailsMap = new ConcurrentHashMap();
    @NotNull
    private final Object billingClient;
    @NotNull
    private final Class<?> billingClientClazz;
    @NotNull
    private final Method billingClientStartConnectionMethod;
    @NotNull
    private final Class<?> billingClientStateListenerClazz;
    @NotNull
    private final Class<?> billingResultClazz;
    @NotNull
    private final Method billingResultGetResponseCodeMethod;
    @NotNull
    private final Class<?> productDetailsClazz;
    @NotNull
    private final Class<?> productDetailsResponseListenerClazz;
    @NotNull
    private final Method productDetailsToStringMethod;
    @NotNull
    private final Class<?> purchaseClazz;
    @NotNull
    private final Method purchaseGetOriginalJsonMethod;
    @NotNull
    private final Class<?> purchaseHistoryRecordClazz;
    @NotNull
    private final Method purchaseHistoryRecordGetOriginalJsonMethod;
    @NotNull
    private final Class<?> purchaseHistoryResponseListenerClazz;
    @NotNull
    private final Class<?> purchasesResponseListenerClazz;
    @NotNull
    private final Method queryProductDetailsAsyncMethod;
    @NotNull
    private final Method queryProductDetailsParamsBuilderBuildMethod;
    @NotNull
    private final Class<?> queryProductDetailsParamsBuilderClazz;
    @NotNull
    private final Method queryProductDetailsParamsBuilderSetProductListMethod;
    @NotNull
    private final Class<?> queryProductDetailsParamsClazz;
    @NotNull
    private final Method queryProductDetailsParamsNewBuilderMethod;
    @NotNull
    private final Method queryProductDetailsParamsProductBuilderBuildMethod;
    @NotNull
    private final Class<?> queryProductDetailsParamsProductBuilderClazz;
    @NotNull
    private final Method queryProductDetailsParamsProductBuilderSetProductIdMethod;
    @NotNull
    private final Method queryProductDetailsParamsProductBuilderSetProductTypeMethod;
    @NotNull
    private final Class<?> queryProductDetailsParamsProductClazz;
    @NotNull
    private final Method queryProductDetailsParamsProductNewBuilderMethod;
    @NotNull
    private final Method queryPurchaseHistoryAsyncMethod;
    @NotNull
    private final Method queryPurchaseHistoryParamsBuilderBuildMethod;
    @NotNull
    private final Class<?> queryPurchaseHistoryParamsBuilderClazz;
    @NotNull
    private final Method queryPurchaseHistoryParamsBuilderSetProductTypeMethod;
    @NotNull
    private final Class<?> queryPurchaseHistoryParamsClazz;
    @NotNull
    private final Method queryPurchaseHistoryParamsNewBuilderMethod;
    @NotNull
    private final Method queryPurchasesAsyncMethod;
    @NotNull
    private final Method queryPurchasesParamsBuilderBuildMethod;
    @NotNull
    private final Class<?> queryPurchasesParamsBuilderClazz;
    @NotNull
    private final Method queryPurchasesParamsBuilderSetProductTypeMethod;
    @NotNull
    private final Class<?> queryPurchasesParamsClazz;
    @NotNull
    private final Method queryPurchasesParamsNewBuilderMethod;

    public static final class Companion implements InvocationHandler {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        /* JADX WARNING: Removed duplicated region for block: B:54:0x0208  */
        /* JADX WARNING: Removed duplicated region for block: B:56:0x0213  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7 HISPj7KHQ7(android.content.Context r52) {
            /*
                r51 = this;
                java.lang.String r0 = "com.android.billingclient.api.BillingClient"
                java.lang.Class r3 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.Purchase"
                java.lang.Class r4 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.ProductDetails"
                java.lang.Class r5 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.PurchaseHistoryRecord"
                java.lang.Class r6 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.QueryProductDetailsParams$Product"
                java.lang.Class r7 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.BillingResult"
                java.lang.Class r8 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.QueryProductDetailsParams"
                java.lang.Class r9 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.QueryPurchaseHistoryParams"
                java.lang.Class r10 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.QueryPurchasesParams"
                java.lang.Class r11 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.QueryProductDetailsParams$Builder"
                java.lang.Class r12 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.QueryPurchaseHistoryParams$Builder"
                java.lang.Class r13 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.QueryPurchasesParams$Builder"
                java.lang.Class r14 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.QueryProductDetailsParams$Product$Builder"
                java.lang.Class r15 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r0 = "com.android.billingclient.api.BillingClient$Builder"
                java.lang.Class r0 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r0)
                java.lang.String r1 = "com.android.billingclient.api.PurchasesUpdatedListener"
                java.lang.Class r1 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r1)
                java.lang.String r2 = "com.android.billingclient.api.BillingClientStateListener"
                java.lang.Class r16 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r2)
                java.lang.String r2 = "com.android.billingclient.api.ProductDetailsResponseListener"
                java.lang.Class r2 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r2)
                java.lang.String r17 = "com.android.billingclient.api.PurchasesResponseListener"
                r18 = r2
                java.lang.Class r2 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r17)
                java.lang.String r17 = "com.android.billingclient.api.PurchaseHistoryResponseListener"
                r19 = r2
                java.lang.Class r2 = com.facebook.appevents.iap.InAppPurchaseUtils.getClass(r17)
                r17 = r2
                java.lang.String r2 = "Failed to create Google Play billing library wrapper for in-app purchase auto-logging"
                r20 = r2
                if (r3 == 0) goto L_0x00a2
                if (r4 == 0) goto L_0x00a2
                if (r5 == 0) goto L_0x00a2
                if (r6 == 0) goto L_0x00a2
                if (r7 == 0) goto L_0x00a2
                if (r8 == 0) goto L_0x00a2
                if (r9 == 0) goto L_0x00a2
                if (r10 == 0) goto L_0x00a2
                if (r11 == 0) goto L_0x00a2
                if (r12 == 0) goto L_0x00a2
                if (r13 == 0) goto L_0x00a2
                if (r14 == 0) goto L_0x00a2
                if (r15 == 0) goto L_0x00a2
                if (r0 == 0) goto L_0x00a2
                if (r1 == 0) goto L_0x00a2
                if (r16 == 0) goto L_0x00a2
                if (r18 == 0) goto L_0x00a2
                if (r19 == 0) goto L_0x00a2
                if (r17 != 0) goto L_0x00a6
            L_0x00a2:
                r1 = r20
                goto L_0x026a
            L_0x00a6:
                java.lang.String r2 = "queryPurchasesAsync"
                r22 = r0
                r0 = r19
                r19 = r1
                java.lang.Class[] r1 = new java.lang.Class[]{r11, r0}
                java.lang.reflect.Method r23 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r2, r1)
                r1 = 0
                java.lang.Class[] r2 = new java.lang.Class[r1]
                r24 = r0
                java.lang.String r0 = "newBuilder"
                java.lang.reflect.Method r25 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r11, r0, r2)
                java.lang.Class[] r2 = new java.lang.Class[r1]
                java.lang.String r1 = "build"
                java.lang.reflect.Method r27 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r14, r1, r2)
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                r28 = r11
                java.lang.Class[] r11 = new java.lang.Class[]{r2}
                r29 = r8
                java.lang.String r8 = "setProductType"
                java.lang.reflect.Method r30 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r14, r8, r11)
                r31 = r14
                r11 = 0
                java.lang.Class[] r14 = new java.lang.Class[r11]
                java.lang.String r11 = "getOriginalJson"
                java.lang.reflect.Method r32 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r4, r11, r14)
                java.lang.String r14 = "queryPurchaseHistoryAsync"
                r33 = r4
                r4 = r17
                r17 = r5
                java.lang.Class[] r5 = new java.lang.Class[]{r10, r4}
                java.lang.reflect.Method r34 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r14, r5)
                r5 = 0
                java.lang.Class[] r14 = new java.lang.Class[r5]
                java.lang.reflect.Method r35 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r10, r0, r14)
                java.lang.Class[] r14 = new java.lang.Class[r5]
                java.lang.reflect.Method r36 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r13, r1, r14)
                java.lang.Class[] r14 = new java.lang.Class[]{r2}
                java.lang.reflect.Method r37 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r13, r8, r14)
                java.lang.Class[] r14 = new java.lang.Class[r5]
                java.lang.reflect.Method r38 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r6, r11, r14)
                java.lang.String r11 = "queryProductDetailsAsync"
                r14 = r18
                r18 = r4
                java.lang.Class[] r4 = new java.lang.Class[]{r9, r14}
                java.lang.reflect.Method r39 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r11, r4)
                java.lang.Class[] r4 = new java.lang.Class[r5]
                java.lang.reflect.Method r40 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r9, r0, r4)
                java.lang.Class[] r4 = new java.lang.Class[r5]
                java.lang.reflect.Method r42 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r12, r1, r4)
                java.lang.Class<java.util.List> r4 = java.util.List.class
                java.lang.Class[] r4 = new java.lang.Class[]{r4}
                java.lang.String r11 = "setProductList"
                java.lang.reflect.Method r43 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r12, r11, r4)
                java.lang.Class[] r4 = new java.lang.Class[r5]
                java.lang.reflect.Method r44 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r7, r0, r4)
                java.lang.Class[] r4 = new java.lang.Class[r5]
                java.lang.reflect.Method r45 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r15, r1, r4)
                java.lang.String r4 = "setProductId"
                java.lang.Class[] r11 = new java.lang.Class[]{r2}
                java.lang.reflect.Method r46 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r15, r4, r11)
                java.lang.Class[] r2 = new java.lang.Class[]{r2}
                java.lang.reflect.Method r47 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r15, r8, r2)
                java.lang.String r2 = "toString"
                java.lang.Class[] r4 = new java.lang.Class[r5]
                r8 = r17
                java.lang.reflect.Method r48 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r8, r2, r4)
                java.lang.String r2 = "startConnection"
                java.lang.Class[] r4 = new java.lang.Class[]{r16}
                java.lang.reflect.Method r49 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r2, r4)
                java.lang.String r2 = "getResponseCode"
                java.lang.Class[] r4 = new java.lang.Class[r5]
                r11 = r29
                java.lang.reflect.Method r50 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r11, r2, r4)
                if (r23 == 0) goto L_0x025f
                if (r25 == 0) goto L_0x025f
                if (r27 == 0) goto L_0x025f
                if (r30 == 0) goto L_0x025f
                if (r32 == 0) goto L_0x025f
                if (r34 == 0) goto L_0x025f
                if (r35 == 0) goto L_0x025f
                if (r36 == 0) goto L_0x025f
                if (r37 == 0) goto L_0x025f
                if (r38 == 0) goto L_0x025f
                if (r39 == 0) goto L_0x025f
                if (r40 == 0) goto L_0x025f
                if (r42 == 0) goto L_0x025f
                if (r43 == 0) goto L_0x025f
                if (r44 == 0) goto L_0x025f
                if (r45 == 0) goto L_0x025f
                if (r46 == 0) goto L_0x025f
                if (r47 == 0) goto L_0x025f
                if (r48 == 0) goto L_0x025f
                if (r49 == 0) goto L_0x025f
                if (r50 != 0) goto L_0x019d
                goto L_0x025f
            L_0x019d:
                java.lang.Class<android.content.Context> r2 = android.content.Context.class
                java.lang.Class[] r2 = new java.lang.Class[]{r2}
                java.lang.reflect.Method r0 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r3, r0, r2)
                java.lang.String r2 = "setListener"
                java.lang.Class[] r4 = new java.lang.Class[]{r19}
                r5 = r22
                java.lang.reflect.Method r2 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r5, r2, r4)
                r17 = r14
                r4 = 0
                java.lang.Class[] r14 = new java.lang.Class[r4]
                r22 = r15
                java.lang.String r15 = "enablePendingPurchases"
                java.lang.reflect.Method r14 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r5, r15, r14)
                java.lang.Class[] r15 = new java.lang.Class[r4]
                java.lang.reflect.Method r1 = com.facebook.appevents.iap.InAppPurchaseUtils.getMethod(r5, r1, r15)
                if (r1 == 0) goto L_0x01ce
                if (r2 == 0) goto L_0x01ce
                if (r0 == 0) goto L_0x01ce
                if (r14 != 0) goto L_0x01d3
            L_0x01ce:
                r19 = r13
                r13 = r51
                goto L_0x01f6
            L_0x01d3:
                java.lang.Object[] r4 = new java.lang.Object[]{r52}
                r15 = 0
                java.lang.Object r0 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r3, r0, r15, r4)
                java.lang.ClassLoader r4 = r19.getClassLoader()
                java.lang.Class[] r15 = new java.lang.Class[]{r19}
                r19 = r13
                r13 = r51
                java.lang.Object r4 = java.lang.reflect.Proxy.newProxyInstance(r4, r15, r13)
                java.lang.Object[] r4 = new java.lang.Object[]{r4}
                java.lang.Object r0 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r5, r2, r0, r4)
                if (r0 != 0) goto L_0x01f8
            L_0x01f6:
                r2 = 0
                goto L_0x0206
            L_0x01f8:
                r2 = 0
                java.lang.Object[] r4 = new java.lang.Object[r2]
                java.lang.Object r0 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r5, r14, r0, r4)
                java.lang.Object[] r2 = new java.lang.Object[r2]
                java.lang.Object r0 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r5, r1, r0, r2)
                r2 = r0
            L_0x0206:
                if (r2 != 0) goto L_0x0213
                java.lang.String r0 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7.access$getTAG$cp()
                java.lang.String r1 = "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging"
                android.util.Log.w(r0, r1)
                r0 = 0
                return r0
            L_0x0213:
                com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7 r0 = new com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7
                r1 = r0
                r41 = 0
                r20 = r18
                r18 = r24
                r4 = r33
                r5 = r8
                r8 = r11
                r11 = r28
                r13 = r19
                r14 = r31
                r15 = r22
                r19 = r20
                r20 = r23
                r21 = r25
                r22 = r27
                r23 = r30
                r24 = r32
                r25 = r34
                r26 = r35
                r27 = r36
                r28 = r37
                r29 = r38
                r30 = r39
                r31 = r40
                r32 = r42
                r33 = r43
                r34 = r44
                r35 = r45
                r36 = r46
                r37 = r47
                r38 = r48
                r39 = r49
                r40 = r50
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41)
                com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7.access$setInstance$cp(r0)
                com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7 r0 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7.access$getInstance$cp()
                return r0
            L_0x025f:
                java.lang.String r0 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7.access$getTAG$cp()
                r1 = r20
                android.util.Log.w(r0, r1)
                r0 = 0
                return r0
            L_0x026a:
                java.lang.String r0 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7.access$getTAG$cp()
                android.util.Log.w(r0, r1)
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7.Companion.HISPj7KHQ7(android.content.Context):com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7");
        }

        @NotNull
        public final Map<String, JSONObject> getIapPurchaseDetailsMap() {
            return InAppPurchaseBillingClientWrapperV5V7.access$getIapPurchaseDetailsMap$cp();
        }

        @Nullable
        public final synchronized InAppPurchaseBillingClientWrapperV5V7 getOrCreateInstance(@NotNull Context context) {
            InAppPurchaseBillingClientWrapperV5V7 access$getInstance$cp;
            C8255OooO0o0.OooOOO0(context, "context");
            access$getInstance$cp = InAppPurchaseBillingClientWrapperV5V7.access$getInstance$cp();
            if (access$getInstance$cp == null) {
                access$getInstance$cp = HISPj7KHQ7(context);
            }
            return access$getInstance$cp;
        }

        @NotNull
        public final Map<String, JSONObject> getProductDetailsMap() {
            return InAppPurchaseBillingClientWrapperV5V7.access$getProductDetailsMap$cp();
        }

        @NotNull
        public final Map<String, JSONObject> getSubsPurchaseDetailsMap() {
            return InAppPurchaseBillingClientWrapperV5V7.access$getSubsPurchaseDetailsMap$cp();
        }

        @Nullable
        public Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            C8255OooO0o0.OooOOO0(obj, "proxy");
            C8255OooO0o0.OooOOO0(method, "m");
            return null;
        }

        @NotNull
        public final AtomicBoolean isServiceConnected() {
            return InAppPurchaseBillingClientWrapperV5V7.access$isServiceConnected$cp();
        }
    }

    public final class ListenerWrapper implements InvocationHandler {
        @Nullable
        private Object[] wrapperArgs;

        public ListenerWrapper(@Nullable Object[] objArr) {
            this.wrapperArgs = objArr;
        }

        @Nullable
        public Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) {
            C8255OooO0o0.OooOOO0(obj, "proxy");
            C8255OooO0o0.OooOOO0(method, "m");
            String name = method.getName();
            if (name == null) {
                return null;
            }
            int hashCode = name.hashCode();
            InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7 = InAppPurchaseBillingClientWrapperV5V7.this;
            switch (hashCode) {
                case -1642587947:
                    if (!name.equals(InAppPurchaseConstants.METHOD_ON_PURCHASE_HISTORY_RESPONSE)) {
                        return null;
                    }
                    InAppPurchaseBillingClientWrapperV5V7.access$onPurchaseHistoryResponse(inAppPurchaseBillingClientWrapperV5V7, this.wrapperArgs, objArr);
                    return null;
                case -1599362358:
                    if (!name.equals(InAppPurchaseConstants.METHOD_ON_QUERY_PURCHASES_RESPONSE)) {
                        return null;
                    }
                    InAppPurchaseBillingClientWrapperV5V7.access$onQueryPurchasesResponse(inAppPurchaseBillingClientWrapperV5V7, this.wrapperArgs, objArr);
                    return null;
                case -79406125:
                    if (!name.equals(InAppPurchaseConstants.METHOD_ON_BILLING_SETUP_FINISHED)) {
                        return null;
                    }
                    InAppPurchaseBillingClientWrapperV5V7.access$onBillingSetupFinished(inAppPurchaseBillingClientWrapperV5V7, this.wrapperArgs, objArr);
                    return null;
                case 1227540564:
                    if (!name.equals(InAppPurchaseConstants.METHOD_ON_BILLING_SERVICE_DISCONNECTED)) {
                        return null;
                    }
                    InAppPurchaseBillingClientWrapperV5V7.access$onBillingServiceDisconnected(inAppPurchaseBillingClientWrapperV5V7, this.wrapperArgs, objArr);
                    return null;
                case 1940131955:
                    if (!name.equals(InAppPurchaseConstants.METHOD_ON_PRODUCT_DETAILS_RESPONSE)) {
                        return null;
                    }
                    InAppPurchaseBillingClientWrapperV5V7.access$onProductDetailsResponse(inAppPurchaseBillingClientWrapperV5V7, this.wrapperArgs, objArr);
                    return null;
                default:
                    return null;
            }
        }
    }

    public InAppPurchaseBillingClientWrapperV5V7(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Class cls15, Class cls16, Class cls17, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17, Method method18, Method method19, Method method20, Method method21, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.billingClient = obj;
        this.billingClientClazz = cls;
        this.purchaseClazz = cls2;
        this.productDetailsClazz = cls3;
        this.purchaseHistoryRecordClazz = cls4;
        this.queryProductDetailsParamsProductClazz = cls5;
        this.billingResultClazz = cls6;
        this.queryProductDetailsParamsClazz = cls7;
        this.queryPurchaseHistoryParamsClazz = cls8;
        this.queryPurchasesParamsClazz = cls9;
        this.queryProductDetailsParamsBuilderClazz = cls10;
        this.queryPurchaseHistoryParamsBuilderClazz = cls11;
        this.queryPurchasesParamsBuilderClazz = cls12;
        this.queryProductDetailsParamsProductBuilderClazz = cls13;
        this.billingClientStateListenerClazz = cls14;
        this.productDetailsResponseListenerClazz = cls15;
        this.purchasesResponseListenerClazz = cls16;
        this.purchaseHistoryResponseListenerClazz = cls17;
        this.queryPurchasesAsyncMethod = method;
        this.queryPurchasesParamsNewBuilderMethod = method2;
        this.queryPurchasesParamsBuilderBuildMethod = method3;
        this.queryPurchasesParamsBuilderSetProductTypeMethod = method4;
        this.purchaseGetOriginalJsonMethod = method5;
        this.queryPurchaseHistoryAsyncMethod = method6;
        this.queryPurchaseHistoryParamsNewBuilderMethod = method7;
        this.queryPurchaseHistoryParamsBuilderBuildMethod = method8;
        this.queryPurchaseHistoryParamsBuilderSetProductTypeMethod = method9;
        this.purchaseHistoryRecordGetOriginalJsonMethod = method10;
        this.queryProductDetailsAsyncMethod = method11;
        this.queryProductDetailsParamsNewBuilderMethod = method12;
        this.queryProductDetailsParamsBuilderBuildMethod = method13;
        this.queryProductDetailsParamsBuilderSetProductListMethod = method14;
        this.queryProductDetailsParamsProductNewBuilderMethod = method15;
        this.queryProductDetailsParamsProductBuilderBuildMethod = method16;
        this.queryProductDetailsParamsProductBuilderSetProductIdMethod = method17;
        this.queryProductDetailsParamsProductBuilderSetProductTypeMethod = method18;
        this.productDetailsToStringMethod = method19;
        this.billingClientStartConnectionMethod = method20;
        this.billingResultGetResponseCodeMethod = method21;
    }

    public static void HISPj7KHQ7(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(inAppPurchaseBillingClientWrapperV5V7, "this$0");
                C8255OooO0o0.OooOOO0(iAPProductType, "$productType");
                C8255OooO0o0.OooOOO0(runnable, "$completionHandler");
                InAppPurchaseUtils.invokeMethod(inAppPurchaseBillingClientWrapperV5V7.billingClientClazz, inAppPurchaseBillingClientWrapperV5V7.queryPurchasesAsyncMethod, inAppPurchaseBillingClientWrapperV5V7.getBillingClient(), inAppPurchaseBillingClientWrapperV5V7.cWbN6pumKk(iAPProductType), Proxy.newProxyInstance(inAppPurchaseBillingClientWrapperV5V7.purchasesResponseListenerClazz.getClassLoader(), new Class[]{inAppPurchaseBillingClientWrapperV5V7.purchasesResponseListenerClazz}, new ListenerWrapper(new Object[]{iAPProductType, runnable})));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static void Wja3o2vx62(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, Runnable runnable, InAppPurchaseUtils.IAPProductType iAPProductType, ArrayList arrayList) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(inAppPurchaseBillingClientWrapperV5V7, "this$0");
                C8255OooO0o0.OooOOO0(runnable, "$completionHandler");
                Object newProxyInstance = Proxy.newProxyInstance(inAppPurchaseBillingClientWrapperV5V7.productDetailsResponseListenerClazz.getClassLoader(), new Class[]{inAppPurchaseBillingClientWrapperV5V7.productDetailsResponseListenerClazz}, new ListenerWrapper(new Object[]{runnable}));
                Object BsUTWEAMAI = inAppPurchaseBillingClientWrapperV5V7.BsUTWEAMAI(iAPProductType, arrayList);
                if (BsUTWEAMAI != null) {
                    InAppPurchaseUtils.invokeMethod(inAppPurchaseBillingClientWrapperV5V7.billingClientClazz, inAppPurchaseBillingClientWrapperV5V7.queryProductDetailsAsyncMethod, inAppPurchaseBillingClientWrapperV5V7.getBillingClient(), BsUTWEAMAI, newProxyInstance);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ Map access$getIapPurchaseDetailsMap$cp() {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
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

    public static final /* synthetic */ InAppPurchaseBillingClientWrapperV5V7 access$getInstance$cp() {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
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

    public static final /* synthetic */ Map access$getProductDetailsMap$cp() {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return productDetailsMap;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ Map access$getSubsPurchaseDetailsMap$cp() {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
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
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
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
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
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

    public static final void access$onBillingServiceDisconnected(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, Object[] objArr, Object[] objArr2) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                inAppPurchaseBillingClientWrapperV5V7.getClass();
                if (!CrashShieldHandler.isObjectCrashing(inAppPurchaseBillingClientWrapperV5V7)) {
                    isServiceConnected.set(false);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ void access$onBillingSetupFinished(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, Object[] objArr, Object[] objArr2) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                inAppPurchaseBillingClientWrapperV5V7.SJowARcXwM(objArr, objArr2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ void access$onProductDetailsResponse(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, Object[] objArr, Object[] objArr2) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                inAppPurchaseBillingClientWrapperV5V7.OyIbF7L6XB(objArr, objArr2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ void access$onPurchaseHistoryResponse(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, Object[] objArr, Object[] objArr2) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                inAppPurchaseBillingClientWrapperV5V7.OooO00o(objArr, objArr2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ void access$onQueryPurchasesResponse(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, Object[] objArr, Object[] objArr2) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                inAppPurchaseBillingClientWrapperV5V7.OooO0O0(objArr, objArr2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ void access$setInstance$cp(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                instance = inAppPurchaseBillingClientWrapperV5V7;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static void eyd3OXAZgV(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable) {
        Class<InAppPurchaseBillingClientWrapperV5V7> cls = InAppPurchaseBillingClientWrapperV5V7.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(inAppPurchaseBillingClientWrapperV5V7, "this$0");
                C8255OooO0o0.OooOOO0(iAPProductType, "$productType");
                C8255OooO0o0.OooOOO0(runnable, "$completionHandler");
                InAppPurchaseUtils.invokeMethod(inAppPurchaseBillingClientWrapperV5V7.billingClientClazz, inAppPurchaseBillingClientWrapperV5V7.queryPurchaseHistoryAsyncMethod, inAppPurchaseBillingClientWrapperV5V7.getBillingClient(), inAppPurchaseBillingClientWrapperV5V7.R7N8DF4OVS(iAPProductType), Proxy.newProxyInstance(inAppPurchaseBillingClientWrapperV5V7.purchaseHistoryResponseListenerClazz.getClassLoader(), new Class[]{inAppPurchaseBillingClientWrapperV5V7.purchaseHistoryResponseListenerClazz}, new ListenerWrapper(new Object[]{iAPProductType, runnable})));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @Nullable
    public static final synchronized InAppPurchaseBillingClientWrapperV5V7 getOrCreateInstance(@NotNull Context context) {
        synchronized (InAppPurchaseBillingClientWrapperV5V7.class) {
            if (CrashShieldHandler.isObjectCrashing(InAppPurchaseBillingClientWrapperV5V7.class)) {
                return null;
            }
            try {
                InAppPurchaseBillingClientWrapperV5V7 orCreateInstance = Companion.getOrCreateInstance(context);
                return orCreateInstance;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, InAppPurchaseBillingClientWrapperV5V7.class);
                return null;
            }
        }
    }

    public final Object BsUTWEAMAI(InAppPurchaseUtils.IAPProductType iAPProductType, ArrayList arrayList) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            if (arrayList.isEmpty()) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object invokeMethod = InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsProductBuilderClazz, this.queryProductDetailsParamsProductBuilderBuildMethod, InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsProductBuilderClazz, this.queryProductDetailsParamsProductBuilderSetProductTypeMethod, InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsProductBuilderClazz, this.queryProductDetailsParamsProductBuilderSetProductIdMethod, InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsProductClazz, this.queryProductDetailsParamsProductNewBuilderMethod, (Object) null, new Object[0]), (String) it2.next()), iAPProductType.getType()), new Object[0]);
                if (invokeMethod != null) {
                    arrayList2.add(invokeMethod);
                }
            }
            return InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsBuilderClazz, this.queryProductDetailsParamsBuilderBuildMethod, InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsBuilderClazz, this.queryProductDetailsParamsBuilderSetProductListMethod, InAppPurchaseUtils.invokeMethod(this.queryProductDetailsParamsClazz, this.queryProductDetailsParamsNewBuilderMethod, (Object) null, new Object[0]), arrayList2), new Object[0]);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final void DxDJysLV5r(Runnable runnable) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                if (isServiceConnected.get()) {
                    runnable.run();
                } else {
                    OooO0OO(runnable);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OooO00o(Object[] objArr, Object[] objArr2) {
        Object obj;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            if (objArr != null) {
                try {
                    obj = C8179OooO0oO.o00oO0O(0, objArr);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                    return;
                }
            } else {
                obj = null;
            }
            if (obj == null) {
                return;
            }
            if (obj instanceof InAppPurchaseUtils.IAPProductType) {
                Object o00oO0O = C8179OooO0oO.o00oO0O(1, objArr);
                if (o00oO0O instanceof Runnable) {
                    Object o00oO0O2 = objArr2 != null ? C8179OooO0oO.o00oO0O(1, objArr2) : null;
                    if (o00oO0O2 == null) {
                        return;
                    }
                    if (o00oO0O2 instanceof List) {
                        ArrayList arrayList = new ArrayList();
                        for (Object invokeMethod : (List) o00oO0O2) {
                            try {
                                Object invokeMethod2 = InAppPurchaseUtils.invokeMethod(this.purchaseHistoryRecordClazz, this.purchaseHistoryRecordGetOriginalJsonMethod, invokeMethod, new Object[0]);
                                String str = invokeMethod2 instanceof String ? (String) invokeMethod2 : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String string = jSONObject.getString("productId");
                                        if (!productDetailsMap.containsKey(string)) {
                                            C8255OooO0o0.OooOO0o(string, "productId");
                                            arrayList.add(string);
                                        }
                                        if (obj == InAppPurchaseUtils.IAPProductType.INAPP) {
                                            Map<String, JSONObject> map = iapPurchaseDetailsMap;
                                            C8255OooO0o0.OooOO0o(string, "productId");
                                            map.put(string, jSONObject);
                                        } else {
                                            Map<String, JSONObject> map2 = subsPurchaseDetailsMap;
                                            C8255OooO0o0.OooOO0o(string, "productId");
                                            map2.put(string, jSONObject);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            InAppPurchaseUtils.IAPProductType iAPProductType = (InAppPurchaseUtils.IAPProductType) obj;
                            Runnable runnable = (Runnable) o00oO0O;
                            if (!CrashShieldHandler.isObjectCrashing(this)) {
                                DxDJysLV5r(new C3377HISPj7KHQ7((Object) this, (Object) runnable, (Object) iAPProductType, (Object) arrayList, 15));
                                return;
                            }
                            return;
                        }
                        ((Runnable) o00oO0O).run();
                    }
                }
            }
        }
    }

    public final void OooO0O0(Object[] objArr, Object[] objArr2) {
        Object obj;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            if (objArr != null) {
                try {
                    obj = C8179OooO0oO.o00oO0O(0, objArr);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                    return;
                }
            } else {
                obj = null;
            }
            if (obj == null) {
                return;
            }
            if (obj instanceof InAppPurchaseUtils.IAPProductType) {
                Object o00oO0O = C8179OooO0oO.o00oO0O(1, objArr);
                if (o00oO0O instanceof Runnable) {
                    Object o00oO0O2 = objArr2 != null ? C8179OooO0oO.o00oO0O(1, objArr2) : null;
                    if (o00oO0O2 == null) {
                        return;
                    }
                    if (o00oO0O2 instanceof List) {
                        ArrayList arrayList = new ArrayList();
                        for (Object invokeMethod : (List) o00oO0O2) {
                            Object invokeMethod2 = InAppPurchaseUtils.invokeMethod(this.purchaseClazz, this.purchaseGetOriginalJsonMethod, invokeMethod, new Object[0]);
                            String str = invokeMethod2 instanceof String ? (String) invokeMethod2 : null;
                            if (str != null) {
                                JSONObject jSONObject = new JSONObject(str);
                                if (jSONObject.has("productId")) {
                                    String string = jSONObject.getString("productId");
                                    if (!productDetailsMap.containsKey(string)) {
                                        C8255OooO0o0.OooOO0o(string, "productId");
                                        arrayList.add(string);
                                    }
                                    if (obj == InAppPurchaseUtils.IAPProductType.INAPP) {
                                        Map<String, JSONObject> map = iapPurchaseDetailsMap;
                                        C8255OooO0o0.OooOO0o(string, "productId");
                                        map.put(string, jSONObject);
                                    } else {
                                        Map<String, JSONObject> map2 = subsPurchaseDetailsMap;
                                        C8255OooO0o0.OooOO0o(string, "productId");
                                        map2.put(string, jSONObject);
                                    }
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            InAppPurchaseUtils.IAPProductType iAPProductType = (InAppPurchaseUtils.IAPProductType) obj;
                            Runnable runnable = (Runnable) o00oO0O;
                            if (!CrashShieldHandler.isObjectCrashing(this)) {
                                DxDJysLV5r(new C3377HISPj7KHQ7((Object) this, (Object) runnable, (Object) iAPProductType, (Object) arrayList, 15));
                                return;
                            }
                            return;
                        }
                        ((Runnable) o00oO0O).run();
                    }
                }
            }
        }
    }

    public final void OooO0OO(Runnable runnable) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                InAppPurchaseUtils.invokeMethod(this.billingClientClazz, this.billingClientStartConnectionMethod, getBillingClient(), Proxy.newProxyInstance(this.billingClientStateListenerClazz.getClassLoader(), new Class[]{this.billingClientStateListenerClazz}, new ListenerWrapper(new Object[]{runnable})));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OyIbF7L6XB(Object[] objArr, Object[] objArr2) {
        Object obj;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            if (objArr != null) {
                try {
                    obj = C8179OooO0oO.o00oO0O(0, objArr);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                    return;
                }
            } else {
                obj = null;
            }
            Object o00oO0O = objArr2 != null ? C8179OooO0oO.o00oO0O(1, objArr2) : null;
            if (o00oO0O == null) {
                return;
            }
            if (o00oO0O instanceof List) {
                for (Object invokeMethod : (List) o00oO0O) {
                    try {
                        Object invokeMethod2 = InAppPurchaseUtils.invokeMethod(this.productDetailsClazz, this.productDetailsToStringMethod, invokeMethod, new Object[0]);
                        String str = invokeMethod2 instanceof String ? (String) invokeMethod2 : null;
                        if (str != null) {
                            String originalJson = getOriginalJson(str);
                            if (originalJson != null) {
                                JSONObject jSONObject = new JSONObject(originalJson);
                                if (jSONObject.has("productId")) {
                                    String string = jSONObject.getString("productId");
                                    Map<String, JSONObject> map = productDetailsMap;
                                    C8255OooO0o0.OooOO0o(string, "productId");
                                    map.put(string, jSONObject);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                if (obj == null) {
                    return;
                }
                if (obj instanceof Runnable) {
                    ((Runnable) obj).run();
                }
            }
        }
    }

    public final Object R7N8DF4OVS(InAppPurchaseUtils.IAPProductType iAPProductType) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return InAppPurchaseUtils.invokeMethod(this.queryPurchaseHistoryParamsBuilderClazz, this.queryPurchaseHistoryParamsBuilderBuildMethod, InAppPurchaseUtils.invokeMethod(this.queryPurchaseHistoryParamsBuilderClazz, this.queryPurchaseHistoryParamsBuilderSetProductTypeMethod, InAppPurchaseUtils.invokeMethod(this.queryPurchaseHistoryParamsClazz, this.queryPurchaseHistoryParamsNewBuilderMethod, (Object) null, new Object[0]), iAPProductType.getType()), new Object[0]);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0036: MOVE  (r5v3 java.lang.Runnable) = (r5v2 java.lang.Runnable)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public final void SJowARcXwM(java.lang.Object[] r5, java.lang.Object[] r6) {
        /*
            r4 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r4)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            if (r6 == 0) goto L_0x0044
            int r0 = r6.length     // Catch:{ all -> 0x003e }
            if (r0 != 0) goto L_0x000d
            goto L_0x0044
        L_0x000d:
            r0 = 0
            r6 = r6[r0]     // Catch:{ all -> 0x003e }
            java.lang.Class<?> r1 = r4.billingResultClazz     // Catch:{ all -> 0x003e }
            java.lang.reflect.Method r2 = r4.billingResultGetResponseCodeMethod     // Catch:{ all -> 0x003e }
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch:{ all -> 0x003e }
            java.lang.Object r6 = com.facebook.appevents.iap.InAppPurchaseUtils.invokeMethod(r1, r2, r6, r3)     // Catch:{ all -> 0x003e }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x003e }
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r1)     // Catch:{ all -> 0x003e }
            if (r6 == 0) goto L_0x0040
            java.util.concurrent.atomic.AtomicBoolean r6 = isServiceConnected     // Catch:{ all -> 0x003e }
            r1 = 1
            r6.set(r1)     // Catch:{ all -> 0x003e }
            if (r5 == 0) goto L_0x0040
            int r6 = r5.length     // Catch:{ all -> 0x003e }
            if (r6 != 0) goto L_0x0030
            goto L_0x0040
        L_0x0030:
            r5 = r5[r0]     // Catch:{ all -> 0x003e }
            boolean r6 = r5 instanceof java.lang.Runnable     // Catch:{ all -> 0x003e }
            if (r6 == 0) goto L_0x0040
            java.lang.Runnable r5 = (java.lang.Runnable) r5     // Catch:{ all -> 0x003e }
            if (r5 == 0) goto L_0x0040
            r5.run()     // Catch:{ all -> 0x003e }
            goto L_0x0040
        L_0x003e:
            r5 = move-exception
            goto L_0x0041
        L_0x0040:
            return
        L_0x0041:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r5, r4)
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7.SJowARcXwM(java.lang.Object[], java.lang.Object[]):void");
    }

    public final Object cWbN6pumKk(InAppPurchaseUtils.IAPProductType iAPProductType) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            Object invokeMethod = InAppPurchaseUtils.invokeMethod(this.queryPurchasesParamsClazz, this.queryPurchasesParamsNewBuilderMethod, (Object) null, new Object[0]);
            if (invokeMethod == null) {
                return null;
            }
            return InAppPurchaseUtils.invokeMethod(this.queryPurchasesParamsBuilderClazz, this.queryPurchasesParamsBuilderBuildMethod, InAppPurchaseUtils.invokeMethod(this.queryPurchasesParamsBuilderClazz, this.queryPurchasesParamsBuilderSetProductTypeMethod, invokeMethod, iAPProductType.getType()), new Object[0]);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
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

    @Nullable
    public final String getOriginalJson(@NotNull String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "productDetailsString");
            OooO0OO find$default = Regex.find$default(new Regex("jsonString='(.*?)'"), str, 0, 2, (Object) null);
            if (find$default != null) {
                return (String) OooOO0.o0000O00(1, ((OooO0o) find$default).Wja3o2vx62());
            }
            return null;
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
                DxDJysLV5r(new C3956eyd3OXAZgV(this, iAPProductType, runnable, 1));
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
                DxDJysLV5r(new C3956eyd3OXAZgV(this, iAPProductType, runnable, 0));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
