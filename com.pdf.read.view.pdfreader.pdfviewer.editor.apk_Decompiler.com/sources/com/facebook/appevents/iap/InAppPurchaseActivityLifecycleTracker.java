package com.facebook.appevents.iap;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.FacebookSdk;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.internal.AutomaticAnalyticsLogger;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class InAppPurchaseActivityLifecycleTracker {
    @NotNull
    private static final String BILLING_ACTIVITY_NAME = "com.android.billingclient.api.ProxyBillingActivity";
    @NotNull
    public static final InAppPurchaseActivityLifecycleTracker INSTANCE = new Object();
    @NotNull
    private static final String SERVICE_INTERFACE_NAME = "com.android.vending.billing.IInAppBillingService$Stub";
    private static final String TAG = "com.facebook.appevents.iap.InAppPurchaseActivityLifecycleTracker";
    @Nullable
    private static InAppPurchaseUtils.BillingClientVersion billingClientVersion;
    private static Application.ActivityLifecycleCallbacks callbacks;
    /* access modifiers changed from: private */
    @Nullable
    public static Boolean hasBillingActivity;
    @Nullable
    private static Boolean hasBillingService;
    /* access modifiers changed from: private */
    @Nullable
    public static Object inAppBillingObj;
    private static Intent intent;
    @NotNull
    private static final AtomicBoolean isTracking = new AtomicBoolean(false);
    private static ServiceConnection serviceConnection;

    public static final void access$logPurchase(InAppPurchaseActivityLifecycleTracker inAppPurchaseActivityLifecycleTracker, Context context, ArrayList arrayList, boolean z) {
        inAppPurchaseActivityLifecycleTracker.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                try {
                    String string = new JSONObject(str).getString("productId");
                    C8255OooO0o0.OooOO0o(string, AppLovinEventParameters.PRODUCT_IDENTIFIER);
                    C8255OooO0o0.OooOO0o(str, FirebaseAnalytics.Event.PURCHASE);
                    hashMap.put(string, str);
                    arrayList2.add(string);
                } catch (JSONException e) {
                    Log.e(TAG, "Error parsing in-app purchase data.", e);
                }
            }
            for (Map.Entry next : InAppPurchaseEventManager.getSkuDetails(context, arrayList2, inAppBillingObj, z).entrySet()) {
                String str2 = (String) next.getValue();
                String str3 = (String) hashMap.get((String) next.getKey());
                if (str3 != null) {
                    AutomaticAnalyticsLogger.logPurchase$default(str3, str2, z, billingClientVersion, false, 16, (Object) null);
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v17, types: [android.content.ServiceConnection, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v18, types: [android.app.Application$ActivityLifecycleCallbacks, java.lang.Object] */
    public static final void startIapLogging(@NotNull InAppPurchaseUtils.BillingClientVersion billingClientVersion2) {
        C8255OooO0o0.OooOOO0(billingClientVersion2, "billingClientVersion");
        InAppPurchaseActivityLifecycleTracker inAppPurchaseActivityLifecycleTracker = INSTANCE;
        inAppPurchaseActivityLifecycleTracker.getClass();
        if (hasBillingService == null) {
            Boolean valueOf = Boolean.valueOf(InAppPurchaseUtils.getClass(SERVICE_INTERFACE_NAME) != null);
            hasBillingService = valueOf;
            if (!C8255OooO0o0.OooO0o(valueOf, Boolean.FALSE)) {
                hasBillingActivity = Boolean.valueOf(InAppPurchaseUtils.getClass(BILLING_ACTIVITY_NAME) != null);
                InAppPurchaseEventManager.clearSkuDetailsCache();
                Intent intent2 = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                C8255OooO0o0.OooOO0o(intent2, "Intent(\"com.android.vend…ge(\"com.android.vending\")");
                intent = intent2;
                serviceConnection = new Object();
                callbacks = new Object();
            }
        }
        if (!C8255OooO0o0.OooO0o(hasBillingService, Boolean.FALSE) && AutomaticAnalyticsLogger.isImplicitPurchaseLoggingEnabled()) {
            billingClientVersion = billingClientVersion2;
            inAppPurchaseActivityLifecycleTracker.getClass();
            if (isTracking.compareAndSet(false, true)) {
                Context applicationContext = FacebookSdk.getApplicationContext();
                if (applicationContext instanceof Application) {
                    Application application = (Application) applicationContext;
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = callbacks;
                    if (activityLifecycleCallbacks != null) {
                        application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                        Intent intent3 = intent;
                        if (intent3 != null) {
                            ServiceConnection serviceConnection2 = serviceConnection;
                            if (serviceConnection2 != null) {
                                applicationContext.bindService(intent3, serviceConnection2, 1);
                            } else {
                                C8255OooO0o0.Ooooo00("serviceConnection");
                                throw null;
                            }
                        } else {
                            C8255OooO0o0.Ooooo00(SDKConstants.PARAM_INTENT);
                            throw null;
                        }
                    } else {
                        C8255OooO0o0.Ooooo00("callbacks");
                        throw null;
                    }
                }
            }
        }
    }
}
