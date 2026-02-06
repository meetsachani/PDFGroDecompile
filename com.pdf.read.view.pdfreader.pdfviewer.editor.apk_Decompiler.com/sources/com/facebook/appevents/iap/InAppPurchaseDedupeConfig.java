package com.facebook.appevents.iap;

import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.OperationalData;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.internal.Constants;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InAppPurchaseDedupeConfig {
    @NotNull
    public static final InAppPurchaseDedupeConfig INSTANCE = new Object();
    @NotNull
    private static final List<String> defaultCurrencyParameterEquivalents = C8368OooOo0o.Oooo0o0(AppEventsConstants.EVENT_PARAM_CURRENCY);
    @NotNull
    private static final List<Pair<String, List<String>>> defaultDedupeParameters = OooOO0O.o00Ooo(new Pair(Constants.IAP_PRODUCT_ID, C8368OooOo0o.Oooo0o0(Constants.IAP_PRODUCT_ID)), new Pair(Constants.IAP_PRODUCT_DESCRIPTION, C8368OooOo0o.Oooo0o0(Constants.IAP_PRODUCT_DESCRIPTION)), new Pair(Constants.IAP_PRODUCT_TITLE, C8368OooOo0o.Oooo0o0(Constants.IAP_PRODUCT_TITLE)), new Pair(Constants.IAP_PURCHASE_TOKEN, C8368OooOo0o.Oooo0o0(Constants.IAP_PURCHASE_TOKEN)));
    private static final long defaultDedupeWindow = TimeUnit.MINUTES.toMillis(1);
    @NotNull
    private static final List<String> defaultValueParameterEquivalents = C8368OooOo0o.Oooo0o0(AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM);

    @NotNull
    public final Pair<Bundle, OperationalData> addDedupeParameters(@Nullable Bundle bundle, @Nullable Bundle bundle2, @Nullable OperationalData operationalData) {
        if (bundle == null) {
            return new Pair<>(bundle2, operationalData);
        }
        try {
            for (String next : bundle.keySet()) {
                String string = bundle.getString(next);
                if (string != null) {
                    OperationalData.Companion companion = OperationalData.Companion;
                    OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
                    C8255OooO0o0.OooOO0o(next, "key");
                    Pair<Bundle, OperationalData> addParameterAndReturn = companion.addParameterAndReturn(operationalDataEnum, next, string, bundle2, operationalData);
                    Bundle component1 = addParameterAndReturn.component1();
                    operationalData = addParameterAndReturn.component2();
                    bundle2 = component1;
                }
            }
        } catch (Exception unused) {
        }
        return new Pair<>(bundle2, operationalData);
    }

    @Nullable
    public final Currency getCurrencyOfManualEvent(@Nullable Bundle bundle) {
        Iterator<String> it2 = getCurrencyParameterEquivalents().iterator();
        while (true) {
            String str = null;
            if (!it2.hasNext()) {
                return null;
            }
            String next = it2.next();
            if (bundle != null) {
                try {
                    str = bundle.getString(next);
                } catch (Exception unused) {
                    continue;
                }
            }
            if (str == null) {
                continue;
            } else if (str.length() != 0) {
                return Currency.getInstance(str);
            }
        }
    }

    @NotNull
    public final List<String> getCurrencyParameterEquivalents() {
        FetchedAppSettings appSettingsWithoutQuery = FetchedAppSettingsManager.getAppSettingsWithoutQuery(FacebookSdk.getApplicationId());
        return ((appSettingsWithoutQuery != null ? appSettingsWithoutQuery.getCurrencyDedupeParameters() : null) == null || appSettingsWithoutQuery.getCurrencyDedupeParameters().isEmpty()) ? defaultCurrencyParameterEquivalents : appSettingsWithoutQuery.getCurrencyDedupeParameters();
    }

    @NotNull
    public final List<Pair<String, List<String>>> getDedupeParameters(boolean z) {
        FetchedAppSettings appSettingsWithoutQuery = FetchedAppSettingsManager.getAppSettingsWithoutQuery(FacebookSdk.getApplicationId());
        if ((appSettingsWithoutQuery != null ? appSettingsWithoutQuery.getProdDedupeParameters() : null) == null || appSettingsWithoutQuery.getProdDedupeParameters().isEmpty()) {
            return defaultDedupeParameters;
        }
        if (!z) {
            return appSettingsWithoutQuery.getProdDedupeParameters();
        }
        ArrayList arrayList = new ArrayList();
        for (Pair next : appSettingsWithoutQuery.getProdDedupeParameters()) {
            for (String pair : (List) next.getSecond()) {
                arrayList.add(new Pair(pair, C8368OooOo0o.Oooo0o0(next.getFirst())));
            }
        }
        return arrayList;
    }

    public final long getDedupeWindow() {
        Long dedupeWindow;
        FetchedAppSettings appSettingsWithoutQuery = FetchedAppSettingsManager.getAppSettingsWithoutQuery(FacebookSdk.getApplicationId());
        return ((appSettingsWithoutQuery != null ? appSettingsWithoutQuery.getDedupeWindow() : null) == null || ((dedupeWindow = appSettingsWithoutQuery.getDedupeWindow()) != null && dedupeWindow.longValue() == 0)) ? defaultDedupeWindow : appSettingsWithoutQuery.getDedupeWindow().longValue();
    }

    @Nullable
    public final List<Pair<String, List<String>>> getTestDedupeParameters(boolean z) {
        Collection testDedupeParameters;
        FetchedAppSettings appSettingsWithoutQuery = FetchedAppSettingsManager.getAppSettingsWithoutQuery(FacebookSdk.getApplicationId());
        if (appSettingsWithoutQuery == null || (testDedupeParameters = appSettingsWithoutQuery.getTestDedupeParameters()) == null || testDedupeParameters.isEmpty()) {
            return null;
        }
        if (!z) {
            return appSettingsWithoutQuery.getTestDedupeParameters();
        }
        ArrayList arrayList = new ArrayList();
        for (Pair next : appSettingsWithoutQuery.getTestDedupeParameters()) {
            for (String pair : (List) next.getSecond()) {
                arrayList.add(new Pair(pair, C8368OooOo0o.Oooo0o0(next.getFirst())));
            }
        }
        return arrayList;
    }

    @Nullable
    public final Double getValueOfManualEvent(@Nullable Double d, @Nullable Bundle bundle) {
        if (d != null) {
            return d;
        }
        for (String next : getValueParameterEquivalents()) {
            if (bundle != null) {
                try {
                    return Double.valueOf(bundle.getDouble(next));
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    @NotNull
    public final List<String> getValueParameterEquivalents() {
        FetchedAppSettings appSettingsWithoutQuery = FetchedAppSettingsManager.getAppSettingsWithoutQuery(FacebookSdk.getApplicationId());
        return ((appSettingsWithoutQuery != null ? appSettingsWithoutQuery.getPurchaseValueDedupeParameters() : null) == null || appSettingsWithoutQuery.getPurchaseValueDedupeParameters().isEmpty()) ? defaultValueParameterEquivalents : appSettingsWithoutQuery.getPurchaseValueDedupeParameters();
    }
}
