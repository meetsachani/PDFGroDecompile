package com.mbridge.msdk.reward.adapter;

import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.system.NoProGuard;
import com.mbridge.msdk.videocommon.setting.c;
import java.util.concurrent.ConcurrentHashMap;

public final class RewardUnitCacheManager implements NoProGuard {
    private static final String TAG = "RewardUnitCacheManager";
    private ConcurrentHashMap<String, c> rewardUnitSettings;

    public static final class b {
        /* access modifiers changed from: private */
        public static final RewardUnitCacheManager a = new RewardUnitCacheManager();
    }

    public static RewardUnitCacheManager getInstance() {
        return b.a;
    }

    public void add(String str, String str2, c cVar) {
        try {
            String str3 = str + "_" + str2;
            if (cVar != null && this.rewardUnitSettings.containsKey(str3)) {
                this.rewardUnitSettings.remove(str3);
            }
            this.rewardUnitSettings.put(str3, cVar);
        } catch (Exception e) {
            o0.b(TAG, e.getMessage());
        }
    }

    public c get(String str, String str2) {
        try {
            return this.rewardUnitSettings.remove(str + "_" + str2);
        } catch (Exception e) {
            o0.b(TAG, e.getMessage());
        } catch (Throwable unused) {
        }
        return null;
    }

    private RewardUnitCacheManager() {
        this.rewardUnitSettings = new ConcurrentHashMap<>();
    }
}
