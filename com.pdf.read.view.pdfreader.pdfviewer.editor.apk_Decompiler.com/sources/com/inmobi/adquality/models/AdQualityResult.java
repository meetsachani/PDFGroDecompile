package com.inmobi.adquality.models;

import androidx.annotation.Keep;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdQualityResult {
    @NotNull
    private final String beaconUrl;
    @Nullable
    private String extras;
    @NotNull
    private String imageLocation;
    @Nullable
    private String sdkModelResult;

    public AdQualityResult(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4) {
        C8255OooO0o0.OooOOO0(str, "imageLocation");
        C8255OooO0o0.OooOOO0(str3, "beaconUrl");
        this.imageLocation = str;
        this.sdkModelResult = str2;
        this.beaconUrl = str3;
        this.extras = str4;
    }

    public static /* synthetic */ AdQualityResult copy$default(AdQualityResult adQualityResult, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adQualityResult.imageLocation;
        }
        if ((i & 2) != 0) {
            str2 = adQualityResult.sdkModelResult;
        }
        if ((i & 4) != 0) {
            str3 = adQualityResult.beaconUrl;
        }
        if ((i & 8) != 0) {
            str4 = adQualityResult.extras;
        }
        return adQualityResult.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.imageLocation;
    }

    @Nullable
    public final String component2() {
        return this.sdkModelResult;
    }

    @NotNull
    public final String component3() {
        return this.beaconUrl;
    }

    @Nullable
    public final String component4() {
        return this.extras;
    }

    @NotNull
    public final AdQualityResult copy(@NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4) {
        C8255OooO0o0.OooOOO0(str, "imageLocation");
        C8255OooO0o0.OooOOO0(str3, "beaconUrl");
        return new AdQualityResult(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdQualityResult)) {
            return false;
        }
        AdQualityResult adQualityResult = (AdQualityResult) obj;
        return C8255OooO0o0.OooO0o(this.imageLocation, adQualityResult.imageLocation) && C8255OooO0o0.OooO0o(this.sdkModelResult, adQualityResult.sdkModelResult) && C8255OooO0o0.OooO0o(this.beaconUrl, adQualityResult.beaconUrl) && C8255OooO0o0.OooO0o(this.extras, adQualityResult.extras);
    }

    @NotNull
    public final String getBeaconUrl() {
        return this.beaconUrl;
    }

    @Nullable
    public final String getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getImageLocation() {
        return this.imageLocation;
    }

    @Nullable
    public final String getSdkModelResult() {
        return this.sdkModelResult;
    }

    public int hashCode() {
        int hashCode = this.imageLocation.hashCode() * 31;
        String str = this.sdkModelResult;
        int i = 0;
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.beaconUrl);
        String str2 = this.extras;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return HISPj7KHQ7 + i;
    }

    public final void setExtras(@Nullable String str) {
        this.extras = str;
    }

    public final void setImageLocation(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.imageLocation = str;
    }

    public final void setSdkModelResult(@Nullable String str) {
        this.sdkModelResult = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdQualityResult(imageLocation=");
        sb.append(this.imageLocation);
        sb.append(", sdkModelResult=");
        sb.append(this.sdkModelResult);
        sb.append(", beaconUrl=");
        sb.append(this.beaconUrl);
        sb.append(", extras=");
        return OooOOO0.OooO0OO(sb, this.extras, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AdQualityResult(String str, String str2, String str3, String str4, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4);
    }
}
