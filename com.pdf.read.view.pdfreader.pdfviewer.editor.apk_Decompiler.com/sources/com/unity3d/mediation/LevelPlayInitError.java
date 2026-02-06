package com.unity3d.mediation;

import com.ironsource.ps;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class LevelPlayInitError {
    private final int a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f6901b;

    public LevelPlayInitError(int i, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "errorMessage");
        this.a = i;
        this.f6901b = str;
    }

    public final int getErrorCode() {
        return this.a;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.f6901b;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LevelPlayError(errorCode=");
        sb.append(this.a);
        sb.append(", errorMessage='");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.f6901b, "')");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LevelPlayInitError(@NotNull ps psVar) {
        this(psVar.c(), psVar.d());
        C8255OooO0o0.OooOOO0(psVar, "sdkError");
    }
}
