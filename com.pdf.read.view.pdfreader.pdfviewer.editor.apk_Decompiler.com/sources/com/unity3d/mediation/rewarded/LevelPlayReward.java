package com.unity3d.mediation.rewarded;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayReward {
    @NotNull
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6908b;

    public LevelPlayReward(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.a = str;
        this.f6908b = i;
    }

    public static /* synthetic */ LevelPlayReward copy$default(LevelPlayReward levelPlayReward, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = levelPlayReward.a;
        }
        if ((i2 & 2) != 0) {
            i = levelPlayReward.f6908b;
        }
        return levelPlayReward.copy(str, i);
    }

    @NotNull
    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.f6908b;
    }

    @NotNull
    public final LevelPlayReward copy(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "name");
        return new LevelPlayReward(str, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelPlayReward)) {
            return false;
        }
        LevelPlayReward levelPlayReward = (LevelPlayReward) obj;
        return C8255OooO0o0.OooO0o(this.a, levelPlayReward.a) && this.f6908b == levelPlayReward.f6908b;
    }

    public final int getAmount() {
        return this.f6908b;
    }

    @NotNull
    public final String getName() {
        return this.a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f6908b) + (this.a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LevelPlayReward(name=");
        sb.append(this.a);
        sb.append(", amount=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.f6908b, ')');
    }
}
