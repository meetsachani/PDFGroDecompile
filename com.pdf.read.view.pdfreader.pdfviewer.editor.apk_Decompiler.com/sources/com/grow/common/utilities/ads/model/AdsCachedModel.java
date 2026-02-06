package com.grow.common.utilities.ads.model;

import androidx.annotation.Keep;
import java.util.ArrayList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdsCachedModel {
    private int adListSize;
    @NotNull
    private ArrayList<AdDataModel> cachedAdList;
    @NotNull
    private String keyFrom;

    public AdsCachedModel(int i, @NotNull String str, @NotNull ArrayList<AdDataModel> arrayList) {
        C8255OooO0o0.OooOOO0(str, "keyFrom");
        C8255OooO0o0.OooOOO0(arrayList, "cachedAdList");
        this.adListSize = i;
        this.keyFrom = str;
        this.cachedAdList = arrayList;
    }

    public static /* synthetic */ AdsCachedModel copy$default(AdsCachedModel adsCachedModel, int i, String str, ArrayList<AdDataModel> arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = adsCachedModel.adListSize;
        }
        if ((i2 & 2) != 0) {
            str = adsCachedModel.keyFrom;
        }
        if ((i2 & 4) != 0) {
            arrayList = adsCachedModel.cachedAdList;
        }
        return adsCachedModel.copy(i, str, arrayList);
    }

    public final int component1() {
        return this.adListSize;
    }

    @NotNull
    public final String component2() {
        return this.keyFrom;
    }

    @NotNull
    public final ArrayList<AdDataModel> component3() {
        return this.cachedAdList;
    }

    @NotNull
    public final AdsCachedModel copy(int i, @NotNull String str, @NotNull ArrayList<AdDataModel> arrayList) {
        C8255OooO0o0.OooOOO0(str, "keyFrom");
        C8255OooO0o0.OooOOO0(arrayList, "cachedAdList");
        return new AdsCachedModel(i, str, arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdsCachedModel)) {
            return false;
        }
        AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
        return this.adListSize == adsCachedModel.adListSize && C8255OooO0o0.OooO0o(this.keyFrom, adsCachedModel.keyFrom) && C8255OooO0o0.OooO0o(this.cachedAdList, adsCachedModel.cachedAdList);
    }

    public final int getAdListSize() {
        return this.adListSize;
    }

    @NotNull
    public final ArrayList<AdDataModel> getCachedAdList() {
        return this.cachedAdList;
    }

    @NotNull
    public final String getKeyFrom() {
        return this.keyFrom;
    }

    public int hashCode() {
        return this.cachedAdList.hashCode() + OooOOO0.HISPj7KHQ7(Integer.hashCode(this.adListSize) * 31, 31, this.keyFrom);
    }

    public final void setAdListSize(int i) {
        this.adListSize = i;
    }

    public final void setCachedAdList(@NotNull ArrayList<AdDataModel> arrayList) {
        C8255OooO0o0.OooOOO0(arrayList, "<set-?>");
        this.cachedAdList = arrayList;
    }

    public final void setKeyFrom(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.keyFrom = str;
    }

    @NotNull
    public String toString() {
        int i = this.adListSize;
        String str = this.keyFrom;
        ArrayList<AdDataModel> arrayList = this.cachedAdList;
        return "AdsCachedModel(adListSize=" + i + ", keyFrom=" + str + ", cachedAdList=" + arrayList + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AdsCachedModel(int i, String str, ArrayList arrayList, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? 0 : i, str, (i2 & 4) != 0 ? new ArrayList() : arrayList);
    }
}
