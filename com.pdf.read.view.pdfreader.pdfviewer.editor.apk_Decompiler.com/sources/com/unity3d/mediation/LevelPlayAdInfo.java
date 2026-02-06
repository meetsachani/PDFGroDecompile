package com.unity3d.mediation;

import com.ironsource.cn;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.sdk.controller.f;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayAdInfo {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f6899b;
    @NotNull
    private final String c;
    @Nullable
    private final ImpressionData d;
    @Nullable
    private final cn e;
    @Nullable
    private final LevelPlayAdSize f;
    @Nullable
    private final String g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LevelPlayAdInfo(@NotNull LevelPlayAdInfo levelPlayAdInfo, @Nullable String str) {
        this(levelPlayAdInfo.a, levelPlayAdInfo.f6899b, levelPlayAdInfo.c, levelPlayAdInfo.d, levelPlayAdInfo.e, levelPlayAdInfo.f, str);
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
    }

    private final String a() {
        return this.a;
    }

    private final String b() {
        return this.f6899b;
    }

    private final String c() {
        return this.c;
    }

    public static /* synthetic */ LevelPlayAdInfo copy$default(LevelPlayAdInfo levelPlayAdInfo, String str, String str2, String str3, ImpressionData impressionData, cn cnVar, LevelPlayAdSize levelPlayAdSize, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = levelPlayAdInfo.a;
        }
        if ((i & 2) != 0) {
            str2 = levelPlayAdInfo.f6899b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = levelPlayAdInfo.c;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            impressionData = levelPlayAdInfo.d;
        }
        ImpressionData impressionData2 = impressionData;
        if ((i & 16) != 0) {
            cnVar = levelPlayAdInfo.e;
        }
        cn cnVar2 = cnVar;
        if ((i & 32) != 0) {
            levelPlayAdSize = levelPlayAdInfo.f;
        }
        LevelPlayAdSize levelPlayAdSize2 = levelPlayAdSize;
        if ((i & 64) != 0) {
            str4 = levelPlayAdInfo.g;
        }
        return levelPlayAdInfo.copy(str, str5, str6, impressionData2, cnVar2, levelPlayAdSize2, str4);
    }

    private final ImpressionData d() {
        return this.d;
    }

    private final cn e() {
        return this.e;
    }

    private final LevelPlayAdSize f() {
        return this.f;
    }

    private final String g() {
        return this.g;
    }

    @NotNull
    public final LevelPlayAdInfo copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable ImpressionData impressionData, @Nullable cn cnVar, @Nullable LevelPlayAdSize levelPlayAdSize, @Nullable String str4) {
        C8255OooO0o0.OooOOO0(str, f.b.c);
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adFormat");
        return new LevelPlayAdInfo(str, str2, str3, impressionData, cnVar, levelPlayAdSize, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelPlayAdInfo)) {
            return false;
        }
        LevelPlayAdInfo levelPlayAdInfo = (LevelPlayAdInfo) obj;
        return C8255OooO0o0.OooO0o(this.a, levelPlayAdInfo.a) && C8255OooO0o0.OooO0o(this.f6899b, levelPlayAdInfo.f6899b) && C8255OooO0o0.OooO0o(this.c, levelPlayAdInfo.c) && C8255OooO0o0.OooO0o(this.d, levelPlayAdInfo.d) && C8255OooO0o0.OooO0o(this.e, levelPlayAdInfo.e) && C8255OooO0o0.OooO0o(this.f, levelPlayAdInfo.f) && C8255OooO0o0.OooO0o(this.g, levelPlayAdInfo.g);
    }

    @NotNull
    public final String getAb() {
        ImpressionData impressionData = this.d;
        String ab = impressionData != null ? impressionData.getAb() : null;
        return ab == null ? "" : ab;
    }

    @NotNull
    public final String getAdFormat() {
        ImpressionData impressionData = this.d;
        String adFormat = impressionData != null ? impressionData.getAdFormat() : null;
        return adFormat == null ? this.c : adFormat;
    }

    @NotNull
    public final String getAdId() {
        return this.a;
    }

    @NotNull
    public final String getAdNetwork() {
        ImpressionData impressionData = this.d;
        String adNetwork = impressionData != null ? impressionData.getAdNetwork() : null;
        return adNetwork == null ? "" : adNetwork;
    }

    @Nullable
    public final LevelPlayAdSize getAdSize() {
        return this.f;
    }

    @NotNull
    public final String getAdUnitId() {
        ImpressionData impressionData = this.d;
        String mediationAdUnitId = impressionData != null ? impressionData.getMediationAdUnitId() : null;
        return mediationAdUnitId == null ? this.f6899b : mediationAdUnitId;
    }

    @NotNull
    public final String getAdUnitName() {
        ImpressionData impressionData = this.d;
        String mediationAdUnitName = impressionData != null ? impressionData.getMediationAdUnitName() : null;
        return mediationAdUnitName == null ? "" : mediationAdUnitName;
    }

    @NotNull
    public final String getAuctionId() {
        ImpressionData impressionData = this.d;
        String auctionId = impressionData != null ? impressionData.getAuctionId() : null;
        return auctionId == null ? "" : auctionId;
    }

    @NotNull
    public final String getCountry() {
        ImpressionData impressionData = this.d;
        String country = impressionData != null ? impressionData.getCountry() : null;
        return country == null ? "" : country;
    }

    @NotNull
    public final String getCreativeId() {
        ImpressionData impressionData = this.d;
        String creativeId = impressionData != null ? impressionData.getCreativeId() : null;
        return creativeId == null ? "" : creativeId;
    }

    @NotNull
    public final String getEncryptedCPM() {
        ImpressionData impressionData = this.d;
        String encryptedCPM = impressionData != null ? impressionData.getEncryptedCPM() : null;
        return encryptedCPM == null ? "" : encryptedCPM;
    }

    @NotNull
    public final String getInstanceId() {
        ImpressionData impressionData = this.d;
        String instanceId = impressionData != null ? impressionData.getInstanceId() : null;
        return instanceId == null ? "" : instanceId;
    }

    @NotNull
    public final String getInstanceName() {
        ImpressionData impressionData = this.d;
        String instanceName = impressionData != null ? impressionData.getInstanceName() : null;
        return instanceName == null ? "" : instanceName;
    }

    @NotNull
    public final String getPlacementName() {
        String str = this.g;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getPrecision() {
        String c2;
        cn cnVar = this.e;
        if (cnVar != null && (c2 = cnVar.c()) != null) {
            return c2;
        }
        ImpressionData impressionData = this.d;
        String precision = impressionData != null ? impressionData.getPrecision() : null;
        return precision == null ? "" : precision;
    }

    public final double getRevenue() {
        cn cnVar = this.e;
        if (cnVar != null) {
            return cnVar.d();
        }
        ImpressionData impressionData = this.d;
        Double revenue = impressionData != null ? impressionData.getRevenue() : null;
        if (revenue != null) {
            return revenue.doubleValue();
        }
        return 0.0d;
    }

    @NotNull
    public final String getSegmentName() {
        ImpressionData impressionData = this.d;
        String segmentName = impressionData != null ? impressionData.getSegmentName() : null;
        return segmentName == null ? "" : segmentName;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f6899b), 31, this.c);
        ImpressionData impressionData = this.d;
        int i = 0;
        int hashCode = (HISPj7KHQ7 + (impressionData == null ? 0 : impressionData.hashCode())) * 31;
        cn cnVar = this.e;
        int hashCode2 = (hashCode + (cnVar == null ? 0 : cnVar.hashCode())) * 31;
        LevelPlayAdSize levelPlayAdSize = this.f;
        int hashCode3 = (hashCode2 + (levelPlayAdSize == null ? 0 : levelPlayAdSize.hashCode())) * 31;
        String str = this.g;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode3 + i;
    }

    @NotNull
    public String toString() {
        return "adId: " + getAdId() + ", adUnitId: " + getAdUnitId() + ", adUnitName: " + getAdUnitName() + ", adSize: " + this.f + ", adFormat: " + getAdFormat() + ", placementName: " + getPlacementName() + ", auctionId: " + getAuctionId() + ", country: " + getCountry() + ", ab: " + getAb() + ", segmentName: " + getSegmentName() + ", adNetwork: " + getAdNetwork() + ", instanceName: " + getInstanceName() + ", instanceId: " + getInstanceId() + ", revenue: " + getRevenue() + ", precision: " + getPrecision() + ", encryptedCPM: " + getEncryptedCPM() + ", creativeId: " + getCreativeId();
    }

    public LevelPlayAdInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable ImpressionData impressionData, @Nullable cn cnVar, @Nullable LevelPlayAdSize levelPlayAdSize, @Nullable String str4) {
        C8255OooO0o0.OooOOO0(str, f.b.c);
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        C8255OooO0o0.OooOOO0(str3, "adFormat");
        this.a = str;
        this.f6899b = str2;
        this.c = str3;
        this.d = impressionData;
        this.e = cnVar;
        this.f = levelPlayAdSize;
        this.g = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LevelPlayAdInfo(String str, String str2, String str3, ImpressionData impressionData, cn cnVar, LevelPlayAdSize levelPlayAdSize, String str4, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, str3, (i & 8) != 0 ? null : impressionData, (i & 16) != 0 ? null : cnVar, (i & 32) != 0 ? null : levelPlayAdSize, (i & 64) != 0 ? null : str4);
    }
}
