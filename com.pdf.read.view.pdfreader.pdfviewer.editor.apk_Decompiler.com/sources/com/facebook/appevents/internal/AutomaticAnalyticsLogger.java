package com.facebook.appevents.internal;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.appevents.OperationalData;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.iap.InAppPurchase;
import com.facebook.appevents.iap.InAppPurchaseManager;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.ironsource.d9;
import com.itextpdf.text.pdf.PdfBoolean;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.List;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class AutomaticAnalyticsLogger {
    @NotNull
    private static final String APP_EVENTS_IF_AUTO_LOG_SUBS = "app_events_if_auto_log_subs";
    @NotNull
    public static final AutomaticAnalyticsLogger INSTANCE = new Object();
    private static final String TAG = "com.facebook.appevents.internal.AutomaticAnalyticsLogger";
    @NotNull
    private static final InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(FacebookSdk.getApplicationContext());

    public static final class PurchaseLoggingParameters {
        @NotNull
        private Currency currency;
        @NotNull
        private OperationalData operationalData;
        @NotNull
        private Bundle param;
        @NotNull
        private BigDecimal purchaseAmount;

        public PurchaseLoggingParameters(@NotNull BigDecimal bigDecimal, @NotNull Currency currency2, @NotNull Bundle bundle, @NotNull OperationalData operationalData2) {
            C8255OooO0o0.OooOOO0(bigDecimal, "purchaseAmount");
            C8255OooO0o0.OooOOO0(currency2, "currency");
            C8255OooO0o0.OooOOO0(bundle, "param");
            C8255OooO0o0.OooOOO0(operationalData2, "operationalData");
            this.purchaseAmount = bigDecimal;
            this.currency = currency2;
            this.param = bundle;
            this.operationalData = operationalData2;
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        @NotNull
        public final OperationalData getOperationalData() {
            return this.operationalData;
        }

        @NotNull
        public final Bundle getParam() {
            return this.param;
        }

        @NotNull
        public final BigDecimal getPurchaseAmount() {
            return this.purchaseAmount;
        }

        public final void setCurrency(@NotNull Currency currency2) {
            C8255OooO0o0.OooOOO0(currency2, "<set-?>");
            this.currency = currency2;
        }

        public final void setOperationalData(@NotNull OperationalData operationalData2) {
            C8255OooO0o0.OooOOO0(operationalData2, "<set-?>");
            this.operationalData = operationalData2;
        }

        public final void setParam(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "<set-?>");
            this.param = bundle;
        }

        public final void setPurchaseAmount(@NotNull BigDecimal bigDecimal) {
            C8255OooO0o0.OooOOO0(bigDecimal, "<set-?>");
            this.purchaseAmount = bigDecimal;
        }
    }

    public static PurchaseLoggingParameters HISPj7KHQ7(String str, Bundle bundle, OperationalData operationalData, JSONObject jSONObject, JSONObject jSONObject2) {
        if (str.equals(InAppPurchaseUtils.IAPProductType.SUBS.getType())) {
            OperationalData.Companion companion = OperationalData.Companion;
            OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
            String bool = Boolean.toString(jSONObject.optBoolean(Constants.GP_IAP_AUTORENEWING, false));
            C8255OooO0o0.OooOO0o(bool, "toString(\n              …      )\n                )");
            OperationalData.Companion companion2 = companion;
            OperationalDataEnum operationalDataEnum2 = operationalDataEnum;
            Bundle bundle2 = bundle;
            OperationalData operationalData2 = operationalData;
            companion2.addParameter(operationalDataEnum2, Constants.IAP_SUBSCRIPTION_AUTORENEWING, bool, bundle2, operationalData2);
            String optString = jSONObject2.optString(Constants.GP_IAP_SUBSCRIPTION_PERIOD);
            C8255OooO0o0.OooOO0o(optString, "skuDetailsJSON.optString…_IAP_SUBSCRIPTION_PERIOD)");
            companion2.addParameter(operationalDataEnum2, Constants.IAP_SUBSCRIPTION_PERIOD, optString, bundle2, operationalData2);
            String optString2 = jSONObject2.optString(Constants.GP_IAP_FREE_TRIAL_PERIOD);
            C8255OooO0o0.OooOO0o(optString2, "skuDetailsJSON.optString…GP_IAP_FREE_TRIAL_PERIOD)");
            companion2.addParameter(operationalDataEnum2, Constants.IAP_FREE_TRIAL_PERIOD, optString2, bundle2, operationalData2);
            String optString3 = jSONObject2.optString(Constants.GP_IAP_INTRODUCTORY_PRICE_CYCLES);
            C8255OooO0o0.OooOO0o(optString3, Constants.GP_IAP_INTRODUCTORY_PRICE_CYCLES);
            if (optString3.length() > 0) {
                companion.addParameter(operationalDataEnum, Constants.IAP_INTRO_PRICE_CYCLES, optString3, bundle, operationalData);
            }
            String optString4 = jSONObject2.optString(Constants.GP_IAP_INTRODUCTORY_PRICE_PERIOD);
            C8255OooO0o0.OooOO0o(optString4, Constants.GP_IAP_INTRODUCTORY_PRICE_PERIOD);
            if (optString4.length() > 0) {
                companion.addParameter(operationalDataEnum, Constants.IAP_INTRO_PERIOD, optString4, bundle, operationalData);
            }
            String optString5 = jSONObject2.optString(Constants.GP_IAP_INTRODUCTORY_PRICE_AMOUNT_MICROS);
            C8255OooO0o0.OooOO0o(optString5, Constants.GP_IAP_INTRODUCTORY_PRICE_AMOUNT_MICROS);
            if (optString5.length() > 0) {
                companion.addParameter(operationalDataEnum, Constants.IAP_INTRO_PRICE_AMOUNT_MICROS, optString5, bundle, operationalData);
            }
        }
        BigDecimal bigDecimal = new BigDecimal(((double) jSONObject2.getLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V2V4)) / 1000000.0d);
        Currency instance = Currency.getInstance(jSONObject2.getString(Constants.GP_IAP_PRICE_CURRENCY_CODE_V2V4));
        C8255OooO0o0.OooOO0o(instance, "getInstance(skuDetailsJS…RICE_CURRENCY_CODE_V2V4))");
        return new PurchaseLoggingParameters(bigDecimal, instance, bundle, operationalData);
    }

    public static ArrayList Wja3o2vx62(String str, Bundle bundle, OperationalData operationalData, JSONObject jSONObject) {
        Bundle bundle2 = bundle;
        JSONObject jSONObject2 = jSONObject;
        if (str.equals(InAppPurchaseUtils.IAPProductType.SUBS.getType())) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject2.getJSONArray(Constants.GP_IAP_SUBSCRIPTION_OFFER_DETAILS);
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject3 = jSONObject2.getJSONArray(Constants.GP_IAP_SUBSCRIPTION_OFFER_DETAILS).getJSONObject(i);
                if (jSONObject3 == null) {
                    return null;
                }
                Bundle bundle3 = new Bundle(bundle2);
                OperationalData copy = operationalData.copy();
                String string = jSONObject3.getString(Constants.GP_IAP_BASE_PLAN_ID);
                OperationalData.Companion companion = OperationalData.Companion;
                OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
                C8255OooO0o0.OooOO0o(string, Constants.GP_IAP_BASE_PLAN_ID);
                OperationalData operationalData2 = copy;
                Bundle bundle4 = bundle3;
                companion.addParameter(operationalDataEnum, Constants.IAP_BASE_PLAN, string, bundle4, operationalData2);
                JSONArray jSONArray2 = jSONObject3.getJSONArray(Constants.GP_IAP_SUBSCRIPTION_PRICING_PHASES);
                JSONObject jSONObject4 = jSONArray2.getJSONObject(jSONArray2.length() - 1);
                if (jSONObject4 == null) {
                    return null;
                }
                String optString = jSONObject4.optString(Constants.GP_IAP_BILLING_PERIOD);
                C8255OooO0o0.OooOO0o(optString, "subscriptionJSON.optStri…IOD\n                    )");
                companion.addParameter(operationalDataEnum, Constants.IAP_SUBSCRIPTION_PERIOD, optString, bundle4, operationalData2);
                if (!jSONObject4.has(Constants.GP_IAP_RECURRENCE_MODE) || jSONObject4.getInt(Constants.GP_IAP_RECURRENCE_MODE) == 3) {
                    companion.addParameter(operationalDataEnum, Constants.IAP_SUBSCRIPTION_AUTORENEWING, PdfBoolean.FALSE, bundle4, operationalData2);
                } else {
                    companion.addParameter(operationalDataEnum, Constants.IAP_SUBSCRIPTION_AUTORENEWING, "true", bundle4, operationalData2);
                }
                BigDecimal bigDecimal = new BigDecimal(((double) jSONObject4.getLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7)) / 1000000.0d);
                Currency instance = Currency.getInstance(jSONObject4.getString(Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7));
                C8255OooO0o0.OooOO0o(instance, "getInstance(subscription…RICE_CURRENCY_CODE_V5V7))");
                arrayList.add(new PurchaseLoggingParameters(bigDecimal, instance, bundle4, operationalData2));
            }
            return arrayList;
        }
        JSONObject jSONObject5 = jSONObject2.getJSONObject(Constants.GP_IAP_ONE_TIME_PURCHASE_OFFER_DETAILS);
        if (jSONObject5 == null) {
            return null;
        }
        BigDecimal bigDecimal2 = new BigDecimal(((double) jSONObject5.getLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7)) / 1000000.0d);
        Currency instance2 = Currency.getInstance(jSONObject5.getString(Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7));
        C8255OooO0o0.OooOO0o(instance2, "getInstance(oneTimePurch…RICE_CURRENCY_CODE_V5V7))");
        return OooOO0O.o00o0O(new PurchaseLoggingParameters(bigDecimal2, instance2, bundle2, operationalData));
    }

    @Nullable
    public static final synchronized Bundle getPurchaseDedupeParameters(@NotNull List<PurchaseLoggingParameters> list) {
        Bundle performDedupe;
        synchronized (AutomaticAnalyticsLogger.class) {
            C8255OooO0o0.OooOOO0(list, "purchaseLoggingParametersList");
            PurchaseLoggingParameters purchaseLoggingParameters = list.get(0);
            performDedupe = InAppPurchaseManager.performDedupe(C8368OooOo0o.Oooo0o0(new InAppPurchase(AppEventsConstants.EVENT_NAME_PURCHASED, purchaseLoggingParameters.getPurchaseAmount().doubleValue(), purchaseLoggingParameters.getCurrency())), System.currentTimeMillis(), true, C8368OooOo0o.Oooo0o0(new Pair(purchaseLoggingParameters.getParam(), purchaseLoggingParameters.getOperationalData())));
        }
        return performDedupe;
    }

    @Nullable
    public static final synchronized Bundle getSubscriptionDedupeParameters(@NotNull List<PurchaseLoggingParameters> list, @NotNull String str) {
        Bundle performDedupe;
        synchronized (AutomaticAnalyticsLogger.class) {
            try {
                C8255OooO0o0.OooOOO0(list, "purchaseLoggingParametersList");
                C8255OooO0o0.OooOOO0(str, d9.h.j0);
                ArrayList arrayList = new ArrayList();
                for (PurchaseLoggingParameters next : list) {
                    arrayList.add(new InAppPurchase(str, next.getPurchaseAmount().doubleValue(), next.getCurrency()));
                }
                long currentTimeMillis = System.currentTimeMillis();
                Iterable<PurchaseLoggingParameters> iterable = list;
                ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
                for (PurchaseLoggingParameters purchaseLoggingParameters : iterable) {
                    arrayList2.add(new Pair(purchaseLoggingParameters.getParam(), purchaseLoggingParameters.getOperationalData()));
                }
                performDedupe = InAppPurchaseManager.performDedupe(arrayList, currentTimeMillis, true, arrayList2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return performDedupe;
    }

    public static final boolean isImplicitPurchaseLoggingEnabled() {
        FetchedAppSettings appSettingsWithoutQuery = FetchedAppSettingsManager.getAppSettingsWithoutQuery(FacebookSdk.getApplicationId());
        return appSettingsWithoutQuery != null && FacebookSdk.getAutoLogAppEventsEnabled() && appSettingsWithoutQuery.getIAPAutomaticLoggingEnabled();
    }

    public static final void logActivateAppEvent() {
        Context applicationContext = FacebookSdk.getApplicationContext();
        String applicationId = FacebookSdk.getApplicationId();
        if (!FacebookSdk.getAutoLogAppEventsEnabled()) {
            return;
        }
        if (applicationContext instanceof Application) {
            AppEventsLogger.Companion.activateApp((Application) applicationContext, applicationId);
        } else {
            Log.w(TAG, "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
        }
    }

    public static final void logActivityTimeSpentEvent(@Nullable String str, long j) {
        Context applicationContext = FacebookSdk.getApplicationContext();
        FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
        if (queryAppSettings != null && queryAppSettings.getAutomaticLoggingEnabled() && j > 0) {
            InternalAppEventsLogger internalAppEventsLogger2 = new InternalAppEventsLogger(applicationContext);
            Bundle bundle = new Bundle(1);
            bundle.putCharSequence(Constants.AA_TIME_SPENT_SCREEN_PARAMETER_NAME, str);
            internalAppEventsLogger2.logEvent(Constants.AA_TIME_SPENT_EVENT_NAME, (double) j, bundle);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x01c0  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01c5 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0220  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void logPurchase(@org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.NotNull java.lang.String r19, boolean r20, @org.jetbrains.annotations.Nullable com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion r21, boolean r22) {
        /*
            r0 = r18
            r1 = r19
            java.lang.String r2 = "purchase"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            java.lang.String r2 = "skuDetails"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            boolean r2 = isImplicitPurchaseLoggingEnabled()
            if (r2 != 0) goto L_0x0015
            return
        L_0x0015:
            com.facebook.appevents.internal.AutomaticAnalyticsLogger r2 = INSTANCE
            r2.getClass()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "type"
            java.lang.String r4 = "purchaseJSON.getString(C…stants.GP_IAP_PRODUCT_ID)"
            java.lang.String r5 = "productId"
            r6 = 0
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r0.<init>(r1)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            android.os.Bundle r14 = new android.os.Bundle     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = 1
            r14.<init>(r8)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            com.facebook.appevents.OperationalData r15 = new com.facebook.appevents.OperationalData     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r15.<init>()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            if (r21 == 0) goto L_0x0053
            com.facebook.appevents.OperationalData$Companion r8 = com.facebook.appevents.OperationalData.Companion     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            com.facebook.appevents.OperationalDataEnum r9 = com.facebook.appevents.OperationalDataEnum.IAPParameters     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_iap_sdk_supported_library_versions"
            java.lang.String r11 = r21.getType()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            goto L_0x0053
        L_0x004d:
            r0 = move-exception
            goto L_0x0170
        L_0x0050:
            r0 = move-exception
            goto L_0x0179
        L_0x0053:
            com.facebook.appevents.OperationalData$Companion r16 = com.facebook.appevents.OperationalData.Companion     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            com.facebook.appevents.OperationalDataEnum r17 = com.facebook.appevents.OperationalDataEnum.IAPParameters     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_iap_product_id"
            java.lang.String r11 = r7.getString(r5)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_content_id"
            java.lang.String r11 = r7.getString(r5)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "android_dynamic_ads_content_id"
            java.lang.String r11 = "client_implicit"
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_iap_purchase_time"
            java.lang.String r4 = "purchaseTime"
            java.lang.String r11 = r7.getString(r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r4 = "purchaseJSON.getString(C…nts.GP_IAP_PURCHASE_TIME)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_iap_purchase_token"
            java.lang.String r4 = "purchaseToken"
            java.lang.String r11 = r7.getString(r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r4 = "purchaseJSON.getString(C…ts.GP_IAP_PURCHASE_TOKEN)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_iap_package_name"
            java.lang.String r4 = "packageName"
            java.lang.String r11 = r7.optString(r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r4 = "purchaseJSON.optString(C…ants.GP_IAP_PACKAGE_NAME)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_iap_product_title"
            java.lang.String r4 = "title"
            java.lang.String r11 = r0.optString(r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r4 = "skuDetailsJSON.optString(Constants.GP_IAP_TITLE)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_iap_product_description"
            java.lang.String r4 = "description"
            java.lang.String r11 = r0.optString(r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r4 = "skuDetailsJSON.optString…tants.GP_IAP_DESCRIPTION)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r4)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r4 = r0.optString(r3)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r10 = "fb_iap_product_type"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r3)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r8 = r16
            r9 = r17
            r11 = r4
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.String r11 = com.facebook.appevents.iap.InAppPurchaseManager.getSpecificBillingLibraryVersion()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            if (r11 == 0) goto L_0x011a
            java.lang.String r10 = "fb_iap_client_library_version"
            r8 = r16
            r9 = r17
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
        L_0x011a:
            java.util.Set r2 = r2.entrySet()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
        L_0x0122:
            boolean r3 = r2.hasNext()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            if (r3 == 0) goto L_0x0146
            java.lang.Object r3 = r2.next()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.Object r5 = r3.getKey()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r10 = r5
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.lang.Object r3 = r3.getValue()     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r11 = r3
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            com.facebook.appevents.OperationalData$Companion r8 = com.facebook.appevents.OperationalData.Companion     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            com.facebook.appevents.OperationalDataEnum r9 = com.facebook.appevents.OperationalDataEnum.IAPParameters     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            r12 = r14
            r13 = r15
            r8.addParameter(r9, r10, r11, r12, r13)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            goto L_0x0122
        L_0x0146:
            java.lang.String r2 = "price_amount_micros"
            boolean r2 = r0.has(r2)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            if (r2 == 0) goto L_0x015b
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r0 = HISPj7KHQ7(r4, r14, r15, r7, r0)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters[] r0 = new com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters[]{r0}     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            java.util.ArrayList r0 = oOOO0O0O.oO0oO0.OooOO0O.o00o0O(r0)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            goto L_0x0181
        L_0x015b:
            java.lang.String r2 = "subscriptionOfferDetails"
            boolean r2 = r0.has(r2)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            if (r2 != 0) goto L_0x016b
            java.lang.String r2 = "oneTimePurchaseOfferDetails"
            boolean r2 = r0.has(r2)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            if (r2 == 0) goto L_0x0177
        L_0x016b:
            java.util.ArrayList r0 = Wja3o2vx62(r4, r14, r15, r0)     // Catch:{ JSONException -> 0x0050, Exception -> 0x004d }
            goto L_0x0181
        L_0x0170:
            java.lang.String r2 = TAG
            java.lang.String r3 = "Failed to get purchase logging parameters,"
            android.util.Log.e(r2, r3, r0)
        L_0x0177:
            r0 = r6
            goto L_0x0181
        L_0x0179:
            java.lang.String r2 = TAG
            java.lang.String r3 = "Error parsing in-app purchase/subscription data."
            android.util.Log.e(r2, r3, r0)
            goto L_0x0177
        L_0x0181:
            if (r0 != 0) goto L_0x0184
            return
        L_0x0184:
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x018b
            return
        L_0x018b:
            java.lang.String r2 = "fb_mobile_purchase"
            r3 = 0
            if (r20 == 0) goto L_0x01b0
            java.lang.String r4 = "app_events_if_auto_log_subs"
            java.lang.String r5 = com.facebook.FacebookSdk.getApplicationId()
            boolean r4 = com.facebook.internal.FetchedAppGateKeepersManager.getGateKeeperForKey(r4, r5, r3)
            if (r4 == 0) goto L_0x01b0
            if (r22 == 0) goto L_0x01a2
            java.lang.String r1 = "SubscriptionRestore"
        L_0x01a0:
            r8 = r1
            goto L_0x01b6
        L_0x01a2:
            com.facebook.appevents.iap.InAppPurchaseEventManager r4 = com.facebook.appevents.iap.InAppPurchaseEventManager.INSTANCE
            boolean r1 = r4.hasFreeTrialPeirod(r1)
            if (r1 == 0) goto L_0x01ad
            java.lang.String r1 = "StartTrial"
            goto L_0x01a0
        L_0x01ad:
            java.lang.String r1 = "Subscribe"
            goto L_0x01a0
        L_0x01b0:
            if (r22 == 0) goto L_0x01b5
            java.lang.String r1 = "fb_mobile_purchase_restored"
            goto L_0x01a0
        L_0x01b5:
            r8 = r2
        L_0x01b6:
            if (r20 == 0) goto L_0x01c5
            com.facebook.internal.FeatureManager$Feature r1 = com.facebook.internal.FeatureManager.Feature.AndroidManualImplicitSubsDedupe
            boolean r1 = com.facebook.internal.FeatureManager.isEnabled(r1)
            if (r1 == 0) goto L_0x01c5
            android.os.Bundle r6 = getSubscriptionDedupeParameters(r0, r8)
            goto L_0x01d3
        L_0x01c5:
            if (r20 != 0) goto L_0x01d3
            com.facebook.internal.FeatureManager$Feature r1 = com.facebook.internal.FeatureManager.Feature.AndroidManualImplicitPurchaseDedupe
            boolean r1 = com.facebook.internal.FeatureManager.isEnabled(r1)
            if (r1 == 0) goto L_0x01d3
            android.os.Bundle r6 = getPurchaseDedupeParameters(r0)
        L_0x01d3:
            com.facebook.appevents.iap.InAppPurchaseDedupeConfig r1 = com.facebook.appevents.iap.InAppPurchaseDedupeConfig.INSTANCE
            java.lang.Object r4 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r4 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r4
            android.os.Bundle r4 = r4.getParam()
            java.lang.Object r5 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r5 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r5
            com.facebook.appevents.OperationalData r5 = r5.getOperationalData()
            r1.addDedupeParameters(r6, r4, r5)
            boolean r1 = r8.equals(r2)
            if (r1 != 0) goto L_0x0220
            com.facebook.appevents.InternalAppEventsLogger r7 = internalAppEventsLogger
            java.lang.Object r1 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r1 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r1
            java.math.BigDecimal r9 = r1.getPurchaseAmount()
            java.lang.Object r1 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r1 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r1
            java.util.Currency r10 = r1.getCurrency()
            java.lang.Object r1 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r1 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r1
            android.os.Bundle r11 = r1.getParam()
            java.lang.Object r0 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r0 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r0
            com.facebook.appevents.OperationalData r12 = r0.getOperationalData()
            r7.logEventImplicitly(r8, r9, r10, r11, r12)
            goto L_0x024d
        L_0x0220:
            com.facebook.appevents.InternalAppEventsLogger r1 = internalAppEventsLogger
            java.lang.Object r2 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r2 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r2
            java.math.BigDecimal r2 = r2.getPurchaseAmount()
            java.lang.Object r4 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r4 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r4
            java.util.Currency r4 = r4.getCurrency()
            java.lang.Object r5 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r5 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r5
            android.os.Bundle r5 = r5.getParam()
            java.lang.Object r0 = r0.get(r3)
            com.facebook.appevents.internal.AutomaticAnalyticsLogger$PurchaseLoggingParameters r0 = (com.facebook.appevents.internal.AutomaticAnalyticsLogger.PurchaseLoggingParameters) r0
            com.facebook.appevents.OperationalData r0 = r0.getOperationalData()
            r1.logPurchaseImplicitly(r2, r4, r5, r0)
        L_0x024d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.internal.AutomaticAnalyticsLogger.logPurchase(java.lang.String, java.lang.String, boolean, com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion, boolean):void");
    }

    public static /* synthetic */ void logPurchase$default(String str, String str2, boolean z, InAppPurchaseUtils.BillingClientVersion billingClientVersion, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        logPurchase(str, str2, z, billingClientVersion, z2);
    }
}
