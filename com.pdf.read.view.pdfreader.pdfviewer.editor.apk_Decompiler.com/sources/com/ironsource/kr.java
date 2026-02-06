package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mg;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class kr implements mg, mg.a {
    @NotNull
    private final Map<String, LevelPlayReward> a = new LinkedHashMap();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, LevelPlayReward> f4879b = new LinkedHashMap();

    private final LevelPlayReward a(String str) {
        return this.f4879b.get(str);
    }

    private final LevelPlayReward b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.a.get(str);
    }

    @Nullable
    public LevelPlayReward a(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        LevelPlayReward b2 = b(str);
        return b2 == null ? a(str2) : b2;
    }

    public void b(@NotNull String str, @NotNull String str2, int i) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(str2, IronSourceConstants.EVENTS_REWARD_NAME);
        this.f4879b.put(str, new LevelPlayReward(str2, i));
    }

    public void a(@NotNull String str, @NotNull String str2, int i) {
        C8255OooO0o0.OooOOO0(str, "placement");
        C8255OooO0o0.OooOOO0(str2, IronSourceConstants.EVENTS_REWARD_NAME);
        this.a.put(str, new LevelPlayReward(str2, i));
    }
}
