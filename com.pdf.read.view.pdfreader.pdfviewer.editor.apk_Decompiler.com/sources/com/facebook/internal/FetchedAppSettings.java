package com.facebook.internal;

import android.net.Uri;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class FetchedAppSettings {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final JSONArray MACARuleMatchingSetting;
    private final boolean automaticLoggingEnabled;
    @Nullable
    private final JSONArray bannedParams;
    @Nullable
    private final JSONArray blocklistEvents;
    private final boolean codelessEventsEnabled;
    @Nullable
    private final List<String> currencyDedupeParameters;
    @Nullable
    private final Long dedupeWindow;
    @NotNull
    private final Map<String, Map<String, DialogFeatureConfig>> dialogConfigurations;
    @NotNull
    private final FacebookRequestErrorClassification errorClassification;
    @Nullable
    private final JSONArray eventBindings;
    private final boolean iAPAutomaticLoggingEnabled;
    @Nullable
    private final Map<String, Boolean> migratedAutoLogValues;
    private final boolean monitorViaDialogEnabled;
    @NotNull
    private final String nuxContent;
    private final boolean nuxEnabled;
    @Nullable
    private final List<Pair<String, List<String>>> prodDedupeParameters;
    @Nullable
    private final JSONArray protectedModeStandardParamsSetting;
    @Nullable
    private final List<String> purchaseValueDedupeParameters;
    @Nullable
    private final String rawAamRules;
    @Nullable
    private final JSONArray redactedEvents;
    @Nullable
    private final String restrictiveDataSetting;
    @Nullable
    private final JSONArray schemaRestrictions;
    @NotNull
    private final String sdkUpdateMessage;
    @Nullable
    private final JSONArray sensitiveParams;
    private final int sessionTimeoutInSeconds;
    @NotNull
    private final String smartLoginBookmarkIconURL;
    @NotNull
    private final String smartLoginMenuIconURL;
    @NotNull
    private final EnumSet<SmartLoginOption> smartLoginOptions;
    @Nullable
    private final String suggestedEventsSetting;
    private final boolean supportsImplicitLogging;
    @Nullable
    private final List<Pair<String, List<String>>> testDedupeParameters;
    private final boolean trackUninstallEnabled;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0024, code lost:
            r3 = r3.getDialogConfigurations();
         */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.facebook.internal.FetchedAppSettings.DialogFeatureConfig getDialogFeatureConfig(@org.jetbrains.annotations.NotNull java.lang.String r3, @org.jetbrains.annotations.NotNull java.lang.String r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
            /*
                r2 = this;
                java.lang.String r0 = "applicationId"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
                java.lang.String r0 = "actionName"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
                java.lang.String r0 = "featureName"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
                int r0 = r4.length()
                r1 = 0
                if (r0 != 0) goto L_0x0017
                goto L_0x001d
            L_0x0017:
                int r0 = r5.length()
                if (r0 != 0) goto L_0x001e
            L_0x001d:
                return r1
            L_0x001e:
                com.facebook.internal.FetchedAppSettings r3 = com.facebook.internal.FetchedAppSettingsManager.getAppSettingsWithoutQuery(r3)
                if (r3 == 0) goto L_0x0031
                java.util.Map r3 = r3.getDialogConfigurations()
                if (r3 == 0) goto L_0x0031
                java.lang.Object r3 = r3.get(r4)
                java.util.Map r3 = (java.util.Map) r3
                goto L_0x0032
            L_0x0031:
                r3 = r1
            L_0x0032:
                if (r3 == 0) goto L_0x003b
                java.lang.Object r3 = r3.get(r5)
                com.facebook.internal.FetchedAppSettings$DialogFeatureConfig r3 = (com.facebook.internal.FetchedAppSettings.DialogFeatureConfig) r3
                return r3
            L_0x003b:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FetchedAppSettings.Companion.getDialogFeatureConfig(java.lang.String, java.lang.String, java.lang.String):com.facebook.internal.FetchedAppSettings$DialogFeatureConfig");
        }
    }

    public static final class DialogFeatureConfig {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @NotNull
        private static final String DIALOG_CONFIG_DIALOG_NAME_FEATURE_NAME_SEPARATOR = "|";
        @NotNull
        private static final String DIALOG_CONFIG_NAME_KEY = "name";
        @NotNull
        private static final String DIALOG_CONFIG_URL_KEY = "url";
        @NotNull
        private static final String DIALOG_CONFIG_VERSIONS_KEY = "versions";
        @NotNull
        private final String dialogName;
        @Nullable
        private final Uri fallbackUrl;
        @NotNull
        private final String featureName;
        @Nullable
        private final int[] versionSpec;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            @Nullable
            public final DialogFeatureConfig parseDialogConfig(@NotNull JSONObject jSONObject) {
                C8255OooO0o0.OooOOO0(jSONObject, "dialogConfigJSON");
                String optString = jSONObject.optString("name");
                int[] iArr = null;
                if (Utility.isNullOrEmpty(optString)) {
                    return null;
                }
                C8255OooO0o0.OooOO0o(optString, "dialogNameWithFeature");
                List o0000OO = OooOO0.o0000OO(optString, new String[]{DialogFeatureConfig.DIALOG_CONFIG_DIALOG_NAME_FEATURE_NAME_SEPARATOR}, 0, 6);
                if (o0000OO.size() != 2) {
                    return null;
                }
                String str = (String) oOOO0O0O.oO0oO0.OooOO0.o00000oO(o0000OO);
                String str2 = (String) oOOO0O0O.oO0oO0.OooOO0.o000OO(o0000OO);
                if (Utility.isNullOrEmpty(str) || Utility.isNullOrEmpty(str2)) {
                    return null;
                }
                String optString2 = jSONObject.optString("url");
                Uri parse = !Utility.isNullOrEmpty(optString2) ? Uri.parse(optString2) : null;
                JSONArray optJSONArray = jSONObject.optJSONArray(DialogFeatureConfig.DIALOG_CONFIG_VERSIONS_KEY);
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    iArr = new int[length];
                    for (int i = 0; i < length; i++) {
                        int i2 = -1;
                        int optInt = optJSONArray.optInt(i, -1);
                        if (optInt == -1) {
                            String optString3 = optJSONArray.optString(i);
                            if (!Utility.isNullOrEmpty(optString3)) {
                                try {
                                    C8255OooO0o0.OooOO0o(optString3, "versionString");
                                    i2 = Integer.parseInt(optString3);
                                } catch (NumberFormatException e) {
                                    Utility.logd(Utility.LOG_TAG, (Exception) e);
                                }
                                optInt = i2;
                            }
                        }
                        iArr[i] = optInt;
                    }
                }
                return new DialogFeatureConfig(str, str2, parse, iArr, (C8263OyIbF7L6XB) null);
            }
        }

        public DialogFeatureConfig(String str, String str2, Uri uri, int[] iArr, C8263OyIbF7L6XB oyIbF7L6XB) {
            this.dialogName = str;
            this.featureName = str2;
            this.fallbackUrl = uri;
            this.versionSpec = iArr;
        }

        @NotNull
        public final String getDialogName() {
            return this.dialogName;
        }

        @Nullable
        public final Uri getFallbackUrl() {
            return this.fallbackUrl;
        }

        @NotNull
        public final String getFeatureName() {
            return this.featureName;
        }

        @Nullable
        public final int[] getVersionSpec() {
            return this.versionSpec;
        }
    }

    public FetchedAppSettings(boolean z, @NotNull String str, boolean z2, int i, @NotNull EnumSet<SmartLoginOption> enumSet, @NotNull Map<String, ? extends Map<String, DialogFeatureConfig>> map, boolean z3, @NotNull FacebookRequestErrorClassification facebookRequestErrorClassification, @NotNull String str2, @NotNull String str3, boolean z4, boolean z5, @Nullable JSONArray jSONArray, @NotNull String str4, boolean z6, boolean z7, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable JSONArray jSONArray2, @Nullable JSONArray jSONArray3, @Nullable Map<String, Boolean> map2, @Nullable JSONArray jSONArray4, @Nullable JSONArray jSONArray5, @Nullable JSONArray jSONArray6, @Nullable JSONArray jSONArray7, @Nullable JSONArray jSONArray8, @Nullable List<String> list, @Nullable List<String> list2, @Nullable List<? extends Pair<String, ? extends List<String>>> list3, @Nullable List<? extends Pair<String, ? extends List<String>>> list4, @Nullable Long l) {
        FacebookRequestErrorClassification facebookRequestErrorClassification2 = facebookRequestErrorClassification;
        String str8 = str2;
        String str9 = str3;
        String str10 = str4;
        C8255OooO0o0.OooOOO0(str, "nuxContent");
        C8255OooO0o0.OooOOO0(enumSet, "smartLoginOptions");
        C8255OooO0o0.OooOOO0(map, "dialogConfigurations");
        C8255OooO0o0.OooOOO0(facebookRequestErrorClassification2, "errorClassification");
        C8255OooO0o0.OooOOO0(str8, "smartLoginBookmarkIconURL");
        C8255OooO0o0.OooOOO0(str9, "smartLoginMenuIconURL");
        C8255OooO0o0.OooOOO0(str10, "sdkUpdateMessage");
        this.supportsImplicitLogging = z;
        this.nuxContent = str;
        this.nuxEnabled = z2;
        this.sessionTimeoutInSeconds = i;
        this.smartLoginOptions = enumSet;
        this.dialogConfigurations = map;
        this.automaticLoggingEnabled = z3;
        this.errorClassification = facebookRequestErrorClassification2;
        this.smartLoginBookmarkIconURL = str8;
        this.smartLoginMenuIconURL = str9;
        this.iAPAutomaticLoggingEnabled = z4;
        this.codelessEventsEnabled = z5;
        this.eventBindings = jSONArray;
        this.sdkUpdateMessage = str10;
        this.trackUninstallEnabled = z6;
        this.monitorViaDialogEnabled = z7;
        this.rawAamRules = str5;
        this.suggestedEventsSetting = str6;
        this.restrictiveDataSetting = str7;
        this.protectedModeStandardParamsSetting = jSONArray2;
        this.MACARuleMatchingSetting = jSONArray3;
        this.migratedAutoLogValues = map2;
        this.blocklistEvents = jSONArray4;
        this.redactedEvents = jSONArray5;
        this.sensitiveParams = jSONArray6;
        this.schemaRestrictions = jSONArray7;
        this.bannedParams = jSONArray8;
        this.currencyDedupeParameters = list;
        this.purchaseValueDedupeParameters = list2;
        this.prodDedupeParameters = list3;
        this.testDedupeParameters = list4;
        this.dedupeWindow = l;
    }

    @Nullable
    public static final DialogFeatureConfig getDialogFeatureConfig(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        return Companion.getDialogFeatureConfig(str, str2, str3);
    }

    public final boolean getAutomaticLoggingEnabled() {
        return this.automaticLoggingEnabled;
    }

    @Nullable
    public final JSONArray getBannedParams() {
        return this.bannedParams;
    }

    @Nullable
    public final JSONArray getBlocklistEvents() {
        return this.blocklistEvents;
    }

    public final boolean getCodelessEventsEnabled() {
        return this.codelessEventsEnabled;
    }

    @Nullable
    public final List<String> getCurrencyDedupeParameters() {
        return this.currencyDedupeParameters;
    }

    @Nullable
    public final Long getDedupeWindow() {
        return this.dedupeWindow;
    }

    @NotNull
    public final Map<String, Map<String, DialogFeatureConfig>> getDialogConfigurations() {
        return this.dialogConfigurations;
    }

    @NotNull
    public final FacebookRequestErrorClassification getErrorClassification() {
        return this.errorClassification;
    }

    @Nullable
    public final JSONArray getEventBindings() {
        return this.eventBindings;
    }

    public final boolean getIAPAutomaticLoggingEnabled() {
        return this.iAPAutomaticLoggingEnabled;
    }

    @Nullable
    public final JSONArray getMACARuleMatchingSetting() {
        return this.MACARuleMatchingSetting;
    }

    @Nullable
    public final Map<String, Boolean> getMigratedAutoLogValues() {
        return this.migratedAutoLogValues;
    }

    public final boolean getMonitorViaDialogEnabled() {
        return this.monitorViaDialogEnabled;
    }

    @NotNull
    public final String getNuxContent() {
        return this.nuxContent;
    }

    public final boolean getNuxEnabled() {
        return this.nuxEnabled;
    }

    @Nullable
    public final List<Pair<String, List<String>>> getProdDedupeParameters() {
        return this.prodDedupeParameters;
    }

    @Nullable
    public final JSONArray getProtectedModeStandardParamsSetting() {
        return this.protectedModeStandardParamsSetting;
    }

    @Nullable
    public final List<String> getPurchaseValueDedupeParameters() {
        return this.purchaseValueDedupeParameters;
    }

    @Nullable
    public final String getRawAamRules() {
        return this.rawAamRules;
    }

    @Nullable
    public final JSONArray getRedactedEvents() {
        return this.redactedEvents;
    }

    @Nullable
    public final String getRestrictiveDataSetting() {
        return this.restrictiveDataSetting;
    }

    @Nullable
    public final JSONArray getSchemaRestrictions() {
        return this.schemaRestrictions;
    }

    @NotNull
    public final String getSdkUpdateMessage() {
        return this.sdkUpdateMessage;
    }

    @Nullable
    public final JSONArray getSensitiveParams() {
        return this.sensitiveParams;
    }

    public final int getSessionTimeoutInSeconds() {
        return this.sessionTimeoutInSeconds;
    }

    @NotNull
    public final String getSmartLoginBookmarkIconURL() {
        return this.smartLoginBookmarkIconURL;
    }

    @NotNull
    public final String getSmartLoginMenuIconURL() {
        return this.smartLoginMenuIconURL;
    }

    @NotNull
    public final EnumSet<SmartLoginOption> getSmartLoginOptions() {
        return this.smartLoginOptions;
    }

    @Nullable
    public final String getSuggestedEventsSetting() {
        return this.suggestedEventsSetting;
    }

    @Nullable
    public final List<Pair<String, List<String>>> getTestDedupeParameters() {
        return this.testDedupeParameters;
    }

    public final boolean getTrackUninstallEnabled() {
        return this.trackUninstallEnabled;
    }

    public final boolean supportsImplicitLogging() {
        return this.supportsImplicitLogging;
    }
}
