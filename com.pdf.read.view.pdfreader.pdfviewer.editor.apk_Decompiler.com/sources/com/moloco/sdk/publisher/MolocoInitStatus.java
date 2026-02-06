package com.moloco.sdk.publisher;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoInitStatus {
    public static final int $stable = 0;
    @NotNull
    private final String description;
    @NotNull
    private final Initialization initialization;

    public MolocoInitStatus(@NotNull Initialization initialization2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(initialization2, "initialization");
        C8255OooO0o0.OooOOO0(str, "description");
        this.initialization = initialization2;
        this.description = str;
    }

    public static /* synthetic */ MolocoInitStatus copy$default(MolocoInitStatus molocoInitStatus, Initialization initialization2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            initialization2 = molocoInitStatus.initialization;
        }
        if ((i & 2) != 0) {
            str = molocoInitStatus.description;
        }
        return molocoInitStatus.copy(initialization2, str);
    }

    @NotNull
    public final Initialization component1() {
        return this.initialization;
    }

    @NotNull
    public final String component2() {
        return this.description;
    }

    @NotNull
    public final MolocoInitStatus copy(@NotNull Initialization initialization2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(initialization2, "initialization");
        C8255OooO0o0.OooOOO0(str, "description");
        return new MolocoInitStatus(initialization2, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MolocoInitStatus)) {
            return false;
        }
        MolocoInitStatus molocoInitStatus = (MolocoInitStatus) obj;
        return this.initialization == molocoInitStatus.initialization && C8255OooO0o0.OooO0o(this.description, molocoInitStatus.description);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final Initialization getInitialization() {
        return this.initialization;
    }

    public int hashCode() {
        return this.description.hashCode() + (this.initialization.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("MolocoInitStatus(initialization=");
        sb.append(this.initialization);
        sb.append(", description=");
        return OooOOO0.OooO0OO(sb, this.description, ')');
    }
}
