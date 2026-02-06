package com.facebook.gamingservices.model;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CustomUpdateMediaInfo {
    @NotNull
    private final String url;

    public CustomUpdateMediaInfo(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        this.url = str;
    }

    public static /* synthetic */ CustomUpdateMediaInfo copy$default(CustomUpdateMediaInfo customUpdateMediaInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customUpdateMediaInfo.url;
        }
        return customUpdateMediaInfo.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final CustomUpdateMediaInfo copy(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        return new CustomUpdateMediaInfo(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CustomUpdateMediaInfo) && C8255OooO0o0.OooO0o(this.url, ((CustomUpdateMediaInfo) obj).url);
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("CustomUpdateMediaInfo(url="), this.url, ')');
    }
}
