package com.facebook.appevents;

import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.appevents.internal.Constants;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class OperationalData {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final Set<String> iapOperationalAndCustomParameters;
    @NotNull
    private static final Set<String> iapOperationalParameters;
    /* access modifiers changed from: private */
    @NotNull
    public static final Map<OperationalDataEnum, Pair<Set<String>, Set<String>>> parameterClassifications;
    @NotNull
    private final Map<OperationalDataEnum, Map<String, Object>> operationalData = new LinkedHashMap();

    public static final class Companion {

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    com.facebook.appevents.ParameterClassification[] r0 = com.facebook.appevents.ParameterClassification.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.facebook.appevents.ParameterClassification r1 = com.facebook.appevents.ParameterClassification.CustomData     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.facebook.appevents.ParameterClassification r1 = com.facebook.appevents.ParameterClassification.OperationalData     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.facebook.appevents.ParameterClassification r1 = com.facebook.appevents.ParameterClassification.CustomAndOperationalData     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    $EnumSwitchMapping$0 = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.OperationalData.Companion.WhenMappings.<clinit>():void");
            }
        }

        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public final void addParameter(@NotNull OperationalDataEnum operationalDataEnum, @NotNull String str, @NotNull String str2, @NotNull Bundle bundle, @NotNull OperationalData operationalData) {
            C8255OooO0o0.OooOOO0(operationalDataEnum, "typeOfParameter");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(str2, "value");
            C8255OooO0o0.OooOOO0(bundle, "customEventsParams");
            C8255OooO0o0.OooOOO0(operationalData, "operationalData");
            int i = WhenMappings.$EnumSwitchMapping$0[getParameterClassification(operationalDataEnum, str).ordinal()];
            if (i == 1) {
                bundle.putCharSequence(str, str2);
            } else if (i == 2) {
                operationalData.addParameter(operationalDataEnum, str, str2);
            } else if (i == 3) {
                operationalData.addParameter(operationalDataEnum, str, str2);
                bundle.putCharSequence(str, str2);
            }
        }

        @NotNull
        public final Pair<Bundle, OperationalData> addParameterAndReturn(@NotNull OperationalDataEnum operationalDataEnum, @NotNull String str, @NotNull String str2, @Nullable Bundle bundle, @Nullable OperationalData operationalData) {
            C8255OooO0o0.OooOOO0(operationalDataEnum, "typeOfParameter");
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(str2, "value");
            int i = WhenMappings.$EnumSwitchMapping$0[getParameterClassification(operationalDataEnum, str).ordinal()];
            if (i == 1) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putCharSequence(str, str2);
            } else if (i == 2) {
                if (operationalData == null) {
                    operationalData = new OperationalData();
                }
                operationalData.addParameter(operationalDataEnum, str, str2);
            } else if (i == 3) {
                if (operationalData == null) {
                    operationalData = new OperationalData();
                }
                if (bundle == null) {
                    bundle = new Bundle();
                }
                operationalData.addParameter(operationalDataEnum, str, str2);
                bundle.putCharSequence(str, str2);
            }
            return new Pair<>(bundle, operationalData);
        }

        @Nullable
        public final Object getParameter(@NotNull OperationalDataEnum operationalDataEnum, @NotNull String str, @Nullable Bundle bundle, @Nullable OperationalData operationalData) {
            C8255OooO0o0.OooOOO0(operationalDataEnum, "typeOfParameter");
            C8255OooO0o0.OooOOO0(str, "key");
            CharSequence charSequence = null;
            Object parameter = operationalData != null ? operationalData.getParameter(operationalDataEnum, str) : null;
            if (bundle != null) {
                charSequence = bundle.getCharSequence(str);
            }
            return parameter == null ? charSequence : parameter;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.util.Set} */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.facebook.appevents.ParameterClassification getParameterClassification(@org.jetbrains.annotations.NotNull com.facebook.appevents.OperationalDataEnum r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
            /*
                r3 = this;
                java.lang.String r0 = "typeOfParameter"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
                java.lang.String r0 = "parameter"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
                java.util.Map r0 = com.facebook.appevents.OperationalData.parameterClassifications
                java.lang.Object r0 = r0.get(r4)
                kotlin.Pair r0 = (kotlin.Pair) r0
                r1 = 0
                if (r0 == 0) goto L_0x001e
                java.lang.Object r0 = r0.getFirst()
                java.util.Set r0 = (java.util.Set) r0
                goto L_0x001f
            L_0x001e:
                r0 = r1
            L_0x001f:
                java.util.Map r2 = com.facebook.appevents.OperationalData.parameterClassifications
                java.lang.Object r4 = r2.get(r4)
                kotlin.Pair r4 = (kotlin.Pair) r4
                if (r4 == 0) goto L_0x0032
                java.lang.Object r4 = r4.getSecond()
                r1 = r4
                java.util.Set r1 = (java.util.Set) r1
            L_0x0032:
                if (r0 == 0) goto L_0x003d
                boolean r4 = r0.contains(r5)
                if (r4 == 0) goto L_0x003d
                com.facebook.appevents.ParameterClassification r4 = com.facebook.appevents.ParameterClassification.OperationalData
                return r4
            L_0x003d:
                if (r1 == 0) goto L_0x0048
                boolean r4 = r1.contains(r5)
                if (r4 == 0) goto L_0x0048
                com.facebook.appevents.ParameterClassification r4 = com.facebook.appevents.ParameterClassification.CustomAndOperationalData
                return r4
            L_0x0048:
                com.facebook.appevents.ParameterClassification r4 = com.facebook.appevents.ParameterClassification.CustomData
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.OperationalData.Companion.getParameterClassification(com.facebook.appevents.OperationalDataEnum, java.lang.String):com.facebook.appevents.ParameterClassification");
        }
    }

    static {
        Set<String> o00000O0 = C8179OooO0oO.o00000O0(new String[]{Constants.IAP_PACKAGE_NAME, Constants.IAP_SUBSCRIPTION_AUTORENEWING, Constants.IAP_FREE_TRIAL_PERIOD, Constants.IAP_INTRO_PRICE_AMOUNT_MICROS, Constants.IAP_INTRO_PRICE_CYCLES, Constants.IAP_BASE_PLAN, Constants.EVENT_PARAM_IS_IMPLICIT_PURCHASE_LOGGING_ENABLED, Constants.IAP_AUTOLOG_IMPLEMENTATION, Constants.EVENT_PARAM_IS_AUTOLOG_APP_EVENTS_ENABLED, Constants.IAP_BILLING_LIBRARY_VERSION, Constants.IAP_SUBSCRIPTION_PERIOD, Constants.IAP_PURCHASE_TOKEN, Constants.IAP_NON_DEDUPED_EVENT_TIME, Constants.IAP_ACTUAL_DEDUP_RESULT, Constants.IAP_ACTUAL_DEDUP_KEY_USED, Constants.IAP_TEST_DEDUP_RESULT, Constants.IAP_TEST_DEDUP_KEY_USED});
        iapOperationalParameters = o00000O0;
        Set<String> o00000O02 = C8179OooO0oO.o00000O0(new String[]{Constants.IAP_PRODUCT_ID, Constants.IAP_PRODUCT_TYPE, Constants.IAP_PURCHASE_TIME});
        iapOperationalAndCustomParameters = o00000O02;
        parameterClassifications = C8190OooOoO0.eyd3OXAZgV(new Pair(OperationalDataEnum.IAPParameters, new Pair(o00000O0, o00000O02)));
    }

    public final void addParameter(@NotNull OperationalDataEnum operationalDataEnum, @NotNull String str, @NotNull Object obj) {
        C8255OooO0o0.OooOOO0(operationalDataEnum, "type");
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(obj, "value");
        try {
            AppEvent.Companion.validateIdentifier(str);
            if (!(obj instanceof String)) {
                if (!(obj instanceof Number)) {
                    throw new FacebookException(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{obj, str}, 2)));
                }
            }
            if (!this.operationalData.containsKey(operationalDataEnum)) {
                this.operationalData.put(operationalDataEnum, new LinkedHashMap());
            }
            Map map = this.operationalData.get(operationalDataEnum);
            if (map != null) {
                map.put(str, obj);
            }
        } catch (Exception unused) {
        }
    }

    @NotNull
    public final OperationalData copy() {
        OperationalData operationalData2 = new OperationalData();
        for (OperationalDataEnum next : this.operationalData.keySet()) {
            Map map = this.operationalData.get(next);
            if (map != null) {
                for (String str : map.keySet()) {
                    Object obj = map.get(str);
                    if (obj != null) {
                        operationalData2.addParameter(next, str, obj);
                    }
                }
            }
        }
        return operationalData2;
    }

    @Nullable
    public final Object getParameter(@NotNull OperationalDataEnum operationalDataEnum, @NotNull String str) {
        Map map;
        C8255OooO0o0.OooOOO0(operationalDataEnum, "type");
        C8255OooO0o0.OooOOO0(str, "key");
        if (this.operationalData.containsKey(operationalDataEnum) && (map = this.operationalData.get(operationalDataEnum)) != null) {
            return map.get(str);
        }
        return null;
    }

    @NotNull
    public final JSONObject toJSON() {
        JSONObject jSONObject;
        try {
            Map<OperationalDataEnum, Map<String, Object>> map = this.operationalData;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(map.size()));
            for (Object next : map.entrySet()) {
                linkedHashMap.put(((OperationalDataEnum) ((Map.Entry) next).getKey()).getValue(), ((Map.Entry) next).getValue());
            }
            jSONObject = new JSONObject(HISPj7KHQ7.OooO0Oo(linkedHashMap));
        } catch (Exception unused) {
            jSONObject = null;
        }
        return jSONObject == null ? new JSONObject() : jSONObject;
    }
}
