package oOOO0O0O.oO00o0oO;

import com.vungle.ads.fpd.AgeRange;
import com.vungle.ads.fpd.LengthOfResidence;
import com.vungle.ads.fpd.MedianHomeValueUSD;
import com.vungle.ads.fpd.MonthlyHousingCosts;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo000;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00o0oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7427DxDJysLV5r {
    @NotNull
    public static final C7435eyd3OXAZgV Companion = new C7435eyd3OXAZgV((C8263OyIbF7L6XB) null);
    @Nullable
    private Integer ageRange;
    @Nullable
    private Integer lengthOfResidence;
    @Nullable
    private Integer medianHomeValueUSD;
    @Nullable
    private Integer monthlyHousingPaymentUSD;

    public C7427DxDJysLV5r() {
    }

    private static /* synthetic */ void getAgeRange$annotations() {
    }

    private static /* synthetic */ void getLengthOfResidence$annotations() {
    }

    private static /* synthetic */ void getMedianHomeValueUSD$annotations() {
    }

    private static /* synthetic */ void getMonthlyHousingPaymentUSD$annotations() {
    }

    public static final void write$Self(@NotNull C7427DxDJysLV5r dxDJysLV5r, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || dxDJysLV5r.ageRange != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, Oooo000.HISPj7KHQ7, dxDJysLV5r.ageRange);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || dxDJysLV5r.lengthOfResidence != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, Oooo000.HISPj7KHQ7, dxDJysLV5r.lengthOfResidence);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || dxDJysLV5r.medianHomeValueUSD != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, Oooo000.HISPj7KHQ7, dxDJysLV5r.medianHomeValueUSD);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || dxDJysLV5r.monthlyHousingPaymentUSD != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, Oooo000.HISPj7KHQ7, dxDJysLV5r.monthlyHousingPaymentUSD);
        }
    }

    @NotNull
    public final C7427DxDJysLV5r setAgeRange(int i) {
        this.ageRange = Integer.valueOf(AgeRange.Companion.fromAge$vungle_ads_release(i).getId());
        return this;
    }

    @NotNull
    public final C7427DxDJysLV5r setLengthOfResidence(int i) {
        this.lengthOfResidence = Integer.valueOf(LengthOfResidence.Companion.fromYears$vungle_ads_release(i).getId());
        return this;
    }

    @NotNull
    public final C7427DxDJysLV5r setMedianHomeValueUSD(int i) {
        this.medianHomeValueUSD = Integer.valueOf(MedianHomeValueUSD.Companion.fromPrice$vungle_ads_release(i).getId());
        return this;
    }

    @NotNull
    public final C7427DxDJysLV5r setMonthlyHousingCosts(int i) {
        this.monthlyHousingPaymentUSD = Integer.valueOf(MonthlyHousingCosts.Companion.fromCost$vungle_ads_release(i).getId());
        return this;
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7427DxDJysLV5r(int i, Integer num, Integer num2, Integer num3, Integer num4, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.ageRange = null;
        } else {
            this.ageRange = num;
        }
        if ((i & 2) == 0) {
            this.lengthOfResidence = null;
        } else {
            this.lengthOfResidence = num2;
        }
        if ((i & 4) == 0) {
            this.medianHomeValueUSD = null;
        } else {
            this.medianHomeValueUSD = num3;
        }
        if ((i & 8) == 0) {
            this.monthlyHousingPaymentUSD = null;
        } else {
            this.monthlyHousingPaymentUSD = num4;
        }
    }
}
