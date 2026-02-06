package oOOO0O0O.oO00oOO0;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.ironsource.d9;
import com.ironsource.x4;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.ConfigPayload$IABSettings$TcfStatus;
import com.vungle.ads.internal.privacy.COPPA;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager$DeviceIdAllowed;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oOO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7519Wja3o2vx62 {
    @NotNull
    public static final C7519Wja3o2vx62 INSTANCE = new C7519Wja3o2vx62();
    @Nullable
    private static PrivacyConsent ccpaConsent;
    @NotNull
    private static final AtomicReference<Boolean> coppaStatus = new AtomicReference<>();
    @NotNull
    private static final AtomicReference<Boolean> disableAdId = new AtomicReference<>();
    @Nullable
    private static C8033Wja3o2vx62 filePreferences;
    @Nullable
    private static String gdprConsent;
    @Nullable
    private static String gdprConsentMessageVersion;
    @Nullable
    private static String gdprConsentSource;
    @Nullable
    private static Long gdprConsentTimestamp;
    @NotNull
    private static final AtomicBoolean initialized = new AtomicBoolean(false);
    @Nullable
    private static SharedPreferences sharedPreferences;

    private C7519Wja3o2vx62() {
    }

    private final void saveCcpaConsent(PrivacyConsent privacyConsent) {
        C8033Wja3o2vx62 put;
        C8033Wja3o2vx62 wja3o2vx62 = filePreferences;
        if (wja3o2vx62 != null && (put = wja3o2vx62.put("ccpa_status", privacyConsent.getValue())) != null) {
            put.apply();
        }
    }

    private final void saveCoppaConsent(boolean z) {
        C8033Wja3o2vx62 put;
        C8033Wja3o2vx62 wja3o2vx62 = filePreferences;
        if (wja3o2vx62 != null && (put = wja3o2vx62.put("is_coppa", z)) != null) {
            put.apply();
        }
    }

    private final void saveGdprConsent(String str, String str2, String str3, long j) {
        C8033Wja3o2vx62 put;
        C8033Wja3o2vx62 put2;
        C8033Wja3o2vx62 put3;
        C8033Wja3o2vx62 put4;
        C8033Wja3o2vx62 wja3o2vx62 = filePreferences;
        if (wja3o2vx62 != null && (put = wja3o2vx62.put("gdpr_status", str)) != null && (put2 = put.put("gdpr_source", str2)) != null && (put3 = put2.put("gdpr_message_version", str3)) != null && (put4 = put3.put("gdpr_timestamp", j)) != null) {
            put4.apply();
        }
    }

    @NotNull
    public final PrivacyManager$DeviceIdAllowed allowDeviceIDFromTCF() {
        Boolean gdprAppliesFromPreferences = getGdprAppliesFromPreferences();
        if (!C8255OooO0o0.OooO0o(gdprAppliesFromPreferences, Boolean.TRUE)) {
            return gdprAppliesFromPreferences == null ? PrivacyManager$DeviceIdAllowed.FALLBACK : PrivacyManager$DeviceIdAllowed.ALLOW_ID;
        }
        ConfigPayload$IABSettings$TcfStatus tcfStatus = ConfigManager.INSTANCE.getTcfStatus();
        int i = tcfStatus == null ? -1 : C7518HISPj7KHQ7.$EnumSwitchMapping$1[tcfStatus.ordinal()];
        if (i != -1) {
            if (i == 1) {
                return PrivacyManager$DeviceIdAllowed.DISABLE_ID;
            }
            if (i == 2) {
                return PrivacyManager$DeviceIdAllowed.ALLOW_ID;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return PrivacyManager$DeviceIdAllowed.FALLBACK;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getValue();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getCcpaStatus() {
        /*
            r1 = this;
            com.vungle.ads.internal.privacy.PrivacyConsent r0 = ccpaConsent
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getValue()
            if (r0 != 0) goto L_0x0010
        L_0x000a:
            com.vungle.ads.internal.privacy.PrivacyConsent r0 = com.vungle.ads.internal.privacy.PrivacyConsent.OPT_IN
            java.lang.String r0 = r0.getValue()
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oOO0.C7519Wja3o2vx62.getCcpaStatus():java.lang.String");
    }

    @NotNull
    public final String getConsentMessageVersion() {
        String str = gdprConsentMessageVersion;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getConsentSource() {
        String str = gdprConsentSource;
        return str == null ? "no_interaction" : str;
    }

    @NotNull
    public final String getConsentStatus() {
        String str = gdprConsent;
        return str == null ? "unknown" : str;
    }

    public final long getConsentTimestamp() {
        Long l = gdprConsentTimestamp;
        if (l != null) {
            return l.longValue();
        }
        return 0;
    }

    @NotNull
    public final COPPA getCoppaStatus() {
        AtomicReference<Boolean> atomicReference = coppaStatus;
        return atomicReference.get() == null ? COPPA.COPPA_NOTSET : C8255OooO0o0.OooO0o(atomicReference.get(), Boolean.TRUE) ? COPPA.COPPA_ENABLED : C8255OooO0o0.OooO0o(atomicReference.get(), Boolean.FALSE) ? COPPA.COPPA_DISABLED : COPPA.COPPA_NOTSET;
    }

    @Nullable
    public final Boolean getDisableAdId$vungle_ads_release() {
        return disableAdId.get();
    }

    @Nullable
    public final Boolean getGdprAppliesFromPreferences() {
        Object obj;
        Object obj2;
        String string;
        try {
            SharedPreferences sharedPreferences2 = sharedPreferences;
            obj = Result.m4391constructorimpl(sharedPreferences2 != null ? Integer.valueOf(sharedPreferences2.getInt("IABTCF_gdprApplies", -1)) : null);
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        if (Result.m4394exceptionOrNullimpl(obj) != null) {
            try {
                SharedPreferences sharedPreferences3 = sharedPreferences;
                obj2 = Result.m4391constructorimpl((sharedPreferences3 == null || (string = sharedPreferences3.getString("IABTCF_gdprApplies", x4.f)) == null) ? null : Integer.valueOf(Integer.parseInt(string)));
            } catch (Throwable th2) {
                obj2 = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th2));
            }
            obj = obj2;
        }
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            return Boolean.TRUE;
        }
        if (num != null && num.intValue() == 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    @NotNull
    public final String getIABTCFString() {
        SharedPreferences sharedPreferences2 = sharedPreferences;
        String string = sharedPreferences2 != null ? sharedPreferences2.getString("IABTCF_TCString", "") : null;
        return string == null ? "" : string;
    }

    @Nullable
    public final String getPreviousTcfToken() {
        C8033Wja3o2vx62 wja3o2vx62 = filePreferences;
        if (wja3o2vx62 != null) {
            return wja3o2vx62.getString("previous_tcf_token", "");
        }
        return null;
    }

    @Nullable
    public final SharedPreferences getSharedPreferences() {
        return sharedPreferences;
    }

    public final synchronized void init(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        AtomicBoolean atomicBoolean = initialized;
        if (atomicBoolean.get()) {
            OooO.Companion.w("PrivacyManager", "PrivacyManager already initialized");
            return;
        }
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        C8033Wja3o2vx62 wja3o2vx62 = (C8033Wja3o2vx62) C7846OoooO0O.Companion.getInstance(context).getService(C8033Wja3o2vx62.class);
        filePreferences = wja3o2vx62;
        AtomicReference<Boolean> atomicReference = disableAdId;
        Boolean bool = atomicReference.get();
        if (bool != null) {
            saveDisableAdId(bool.booleanValue());
        } else {
            Boolean bool2 = wja3o2vx62.getBoolean("disable_ad_id");
            if (bool2 != null) {
                atomicReference.set(bool2);
            }
        }
        String str = gdprConsent;
        long j = 0;
        if (str != null) {
            String str2 = gdprConsentSource;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = str2;
            String str4 = gdprConsentMessageVersion;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = str4;
            Long l = gdprConsentTimestamp;
            if (l != null) {
                j = l.longValue();
            }
            saveGdprConsent(str, str3, str5, j);
        } else {
            String string = wja3o2vx62.getString("gdpr_status");
            PrivacyConsent privacyConsent = PrivacyConsent.OPT_IN;
            if (C8255OooO0o0.OooO0o(string, privacyConsent.getValue())) {
                string = privacyConsent.getValue();
            } else {
                PrivacyConsent privacyConsent2 = PrivacyConsent.OPT_OUT;
                if (C8255OooO0o0.OooO0o(string, privacyConsent2.getValue())) {
                    string = privacyConsent2.getValue();
                }
            }
            gdprConsent = string;
            gdprConsentSource = wja3o2vx62.getString("gdpr_source");
            gdprConsentMessageVersion = wja3o2vx62.getString("gdpr_message_version");
            gdprConsentTimestamp = Long.valueOf(wja3o2vx62.getLong("gdpr_timestamp", 0));
        }
        PrivacyConsent privacyConsent3 = ccpaConsent;
        if (privacyConsent3 != null) {
            saveCcpaConsent(privacyConsent3);
        } else {
            String string2 = wja3o2vx62.getString("ccpa_status");
            PrivacyConsent privacyConsent4 = PrivacyConsent.OPT_OUT;
            if (!C8255OooO0o0.OooO0o(privacyConsent4.getValue(), string2)) {
                privacyConsent4 = PrivacyConsent.OPT_IN;
            }
            ccpaConsent = privacyConsent4;
        }
        AtomicReference<Boolean> atomicReference2 = coppaStatus;
        Boolean bool3 = atomicReference2.get();
        if (bool3 != null) {
            saveCoppaConsent(bool3.booleanValue());
        } else {
            Boolean bool4 = wja3o2vx62.getBoolean("is_coppa");
            if (bool4 != null) {
                atomicReference2.set(bool4);
            }
        }
        atomicBoolean.set(true);
    }

    public final void saveDisableAdId(boolean z) {
        C8033Wja3o2vx62 put;
        C8033Wja3o2vx62 wja3o2vx62 = filePreferences;
        if (wja3o2vx62 != null && (put = wja3o2vx62.put("disable_ad_id", z)) != null) {
            put.apply();
        }
    }

    public final void setPreviousTcfToken(@Nullable String str) {
        C8033Wja3o2vx62 wja3o2vx62;
        C8033Wja3o2vx62 put;
        if (str != null && str.length() != 0 && (wja3o2vx62 = filePreferences) != null && (put = wja3o2vx62.put("previous_tcf_token", str)) != null) {
            put.apply();
        }
    }

    public final void setSharedPreferences(@Nullable SharedPreferences sharedPreferences2) {
        sharedPreferences = sharedPreferences2;
    }

    public final boolean shouldReturnTrueForLegacy$vungle_ads_release() {
        String iABTCFString = getIABTCFString();
        if (C8255OooO0o0.OooO0o(getPreviousTcfToken(), iABTCFString)) {
            return false;
        }
        setPreviousTcfToken(iABTCFString);
        return true;
    }

    public final boolean shouldSendAdIds() {
        int i = C7518HISPj7KHQ7.$EnumSwitchMapping$0[allowDeviceIDFromTCF().ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2 || i == 3) {
            Boolean disableAdId$vungle_ads_release = getDisableAdId$vungle_ads_release();
            return disableAdId$vungle_ads_release != null && !disableAdId$vungle_ads_release.booleanValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean shouldSendTCFString() {
        if (!C8255OooO0o0.OooO0o(getGdprAppliesFromPreferences(), Boolean.TRUE)) {
            return false;
        }
        ConfigPayload$IABSettings$TcfStatus tcfStatus = ConfigManager.INSTANCE.getTcfStatus();
        int i = tcfStatus == null ? -1 : C7518HISPj7KHQ7.$EnumSwitchMapping$1[tcfStatus.ordinal()];
        if (i != -1) {
            if (i == 1 || i == 2) {
                return true;
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return shouldReturnTrueForLegacy$vungle_ads_release();
    }

    public final void updateCcpaConsent(@NotNull PrivacyConsent privacyConsent) {
        C8255OooO0o0.OooOOO0(privacyConsent, d9.i.b0);
        ccpaConsent = privacyConsent;
        saveCcpaConsent(privacyConsent);
    }

    public final void updateCoppaConsent(boolean z) {
        coppaStatus.set(Boolean.valueOf(z));
        saveCoppaConsent(z);
    }

    public final void updateDisableAdId(boolean z) {
        disableAdId.set(Boolean.valueOf(z));
        saveDisableAdId(z);
    }

    public final void updateGdprConsent(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        C8255OooO0o0.OooOOO0(str, d9.i.b0);
        C8255OooO0o0.OooOOO0(str2, "source");
        gdprConsent = str;
        gdprConsentSource = str2;
        gdprConsentMessageVersion = str3;
        long currentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        gdprConsentTimestamp = Long.valueOf(currentTimeMillis);
        String str4 = gdprConsentMessageVersion;
        if (str4 == null) {
            str4 = "";
        }
        saveGdprConsent(str, str2, str4, currentTimeMillis);
    }
}
