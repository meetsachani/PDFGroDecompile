package com.grow.common.utilities.ads.model;

import androidx.annotation.Keep;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdIdModel {
    @NotNull
    private final String backId;
    @NotNull
    private final String firstId;

    public AdIdModel(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "firstId");
        C8255OooO0o0.OooOOO0(str2, "backId");
        this.firstId = str;
        this.backId = str2;
    }

    public static /* synthetic */ AdIdModel copy$default(AdIdModel adIdModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adIdModel.firstId;
        }
        if ((i & 2) != 0) {
            str2 = adIdModel.backId;
        }
        return adIdModel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.firstId;
    }

    @NotNull
    public final String component2() {
        return this.backId;
    }

    @NotNull
    public final AdIdModel copy(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "firstId");
        C8255OooO0o0.OooOOO0(str2, "backId");
        return new AdIdModel(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdIdModel)) {
            return false;
        }
        AdIdModel adIdModel = (AdIdModel) obj;
        return C8255OooO0o0.OooO0o(this.firstId, adIdModel.firstId) && C8255OooO0o0.OooO0o(this.backId, adIdModel.backId);
    }

    @NotNull
    public final String getBackId() {
        return this.backId;
    }

    @NotNull
    public final String getFirstId() {
        return this.firstId;
    }

    public int hashCode() {
        return this.backId.hashCode() + (this.firstId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return C2371HISPj7KHQ7.OooO00o("AdIdModel(firstId=", this.firstId, ", backId=", this.backId, ")");
    }
}
