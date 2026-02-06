package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class r1 {
    @NotNull
    private final n1 a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final LevelPlayAdInfo f5094b;

    public r1(@NotNull n1 n1Var, @Nullable LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(n1Var, "adUnit");
        this.a = n1Var;
        this.f5094b = levelPlayAdInfo;
    }

    @NotNull
    public final n1 a() {
        return this.a;
    }

    @Nullable
    public final LevelPlayAdInfo b() {
        return this.f5094b;
    }

    @Nullable
    public final LevelPlayAdInfo c() {
        return this.f5094b;
    }

    @NotNull
    public final n1 d() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return C8255OooO0o0.OooO0o(this.a, r1Var.a) && C8255OooO0o0.OooO0o(this.f5094b, r1Var.f5094b);
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        LevelPlayAdInfo levelPlayAdInfo = this.f5094b;
        return hashCode + (levelPlayAdInfo == null ? 0 : levelPlayAdInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "AdUnitCallback(adUnit=" + this.a + ", adInfo=" + this.f5094b + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r1(n1 n1Var, LevelPlayAdInfo levelPlayAdInfo, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(n1Var, (i & 2) != 0 ? null : levelPlayAdInfo);
    }

    @NotNull
    public final r1 a(@NotNull n1 n1Var, @Nullable LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(n1Var, "adUnit");
        return new r1(n1Var, levelPlayAdInfo);
    }

    public static /* synthetic */ r1 a(r1 r1Var, n1 n1Var, LevelPlayAdInfo levelPlayAdInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            n1Var = r1Var.a;
        }
        if ((i & 2) != 0) {
            levelPlayAdInfo = r1Var.f5094b;
        }
        return r1Var.a(n1Var, levelPlayAdInfo);
    }
}
