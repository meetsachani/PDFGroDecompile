package com.facebook.appevents.integrity;

import android.os.Bundle;
import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

public final class ProtectedModeManager {
    @NotNull
    public static final ProtectedModeManager INSTANCE = new Object();
    @NotNull
    private static final String PROTECTED_MODE_IS_APPLIED_KEY = "pm";
    @NotNull
    private static final String PROTECTED_MODE_IS_APPLIED_VALUE = "1";
    @NotNull
    private static final C8218SJowARcXwM defaultStandardParameterNames$delegate = HISPj7KHQ7.Wja3o2vx62(ProtectedModeManager$defaultStandardParameterNames$2.INSTANCE);
    private static boolean enabled;
    @Nullable
    private static HashSet<String> standardParams;

    public static final void disable() {
        Class<ProtectedModeManager> cls = ProtectedModeManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = false;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void enable() {
        Class<ProtectedModeManager> cls = ProtectedModeManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = true;
                INSTANCE.HISPj7KHQ7();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final boolean isEnabled() {
        Class<ProtectedModeManager> cls = ProtectedModeManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            return enabled;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final void processParametersForProtectedMode(@Nullable Bundle bundle) {
        Class<ProtectedModeManager> cls = ProtectedModeManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (enabled && bundle != null && !bundle.isEmpty()) {
                    if (standardParams != null) {
                        ArrayList<String> arrayList = new ArrayList<>();
                        Set<String> keySet = bundle.keySet();
                        C8255OooO0o0.OooOO0o(keySet, "parameters.keySet()");
                        for (String str : keySet) {
                            HashSet<String> hashSet = standardParams;
                            C8255OooO0o0.OooOO0(hashSet);
                            if (!hashSet.contains(str)) {
                                C8255OooO0o0.OooOO0o(str, "param");
                                arrayList.add(str);
                            }
                        }
                        for (String remove : arrayList) {
                            bundle.remove(remove);
                        }
                        bundle.putString(PROTECTED_MODE_IS_APPLIED_KEY, "1");
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final void HISPj7KHQ7() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
                if (queryAppSettings != null) {
                    JSONArray protectedModeStandardParamsSetting = queryAppSettings.getProtectedModeStandardParamsSetting();
                    HashSet<String> hashSet = null;
                    if (!CrashShieldHandler.isObjectCrashing(this) && protectedModeStandardParamsSetting != null) {
                        if (protectedModeStandardParamsSetting.length() != 0) {
                            HashSet<String> hashSet2 = new HashSet<>();
                            int length = protectedModeStandardParamsSetting.length();
                            for (int i = 0; i < length; i++) {
                                String string = protectedModeStandardParamsSetting.getString(i);
                                C8255OooO0o0.OooOO0o(string, "jsonArray.getString(i)");
                                hashSet2.add(string);
                            }
                            hashSet = hashSet2;
                        }
                    }
                    if (hashSet == null) {
                        hashSet = getDefaultStandardParameterNames();
                    }
                    standardParams = hashSet;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    @NotNull
    public final HashSet<String> getDefaultStandardParameterNames() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return (HashSet) defaultStandardParameterNames$delegate.getValue();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final boolean protectedModeIsApplied(@Nullable Bundle bundle) {
        if (CrashShieldHandler.isObjectCrashing(this) || bundle == null) {
            return false;
        }
        try {
            return bundle.containsKey(PROTECTED_MODE_IS_APPLIED_KEY) && C8255OooO0o0.OooO0o(bundle.get(PROTECTED_MODE_IS_APPLIED_KEY), "1");
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }
}
