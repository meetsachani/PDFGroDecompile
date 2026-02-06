package com.facebook.appevents.integrity;

import com.facebook.FacebookSdk;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.ironsource.d9;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class BlocklistEventsManager {
    @NotNull
    public static final BlocklistEventsManager INSTANCE = new Object();
    @NotNull
    private static Set<String> blocklist = new HashSet();
    private static boolean enabled;

    public static final void disable() {
        Class<BlocklistEventsManager> cls = BlocklistEventsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                enabled = false;
                blocklist = new HashSet();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void enable() {
        BlocklistEventsManager blocklistEventsManager;
        Class<BlocklistEventsManager> cls = BlocklistEventsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                blocklistEventsManager = INSTANCE;
                blocklistEventsManager.getClass();
                if (!CrashShieldHandler.isObjectCrashing(blocklistEventsManager)) {
                    FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
                    if (queryAppSettings != null) {
                        HashSet<String> convertJSONArrayToHashSet = Utility.convertJSONArrayToHashSet(queryAppSettings.getBlocklistEvents());
                        if (convertJSONArrayToHashSet != null) {
                            blocklist = convertJSONArrayToHashSet;
                        }
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
                return;
            }
            Collection collection = blocklist;
            if (collection == null) {
                return;
            }
            if (!collection.isEmpty()) {
                enabled = true;
            }
        }
    }

    public static final boolean isInBlocklist(@NotNull String str) {
        Class<BlocklistEventsManager> cls = BlocklistEventsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(str, d9.h.j0);
            if (!enabled) {
                return false;
            }
            return blocklist.contains(str);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }
}
