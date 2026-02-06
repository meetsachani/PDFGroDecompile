package oOOO0O0O.oO0OOO0O;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.internal.AdInternal;
import kotlin.Pair;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0o.C7509DxDJysLV5r;
import oOOO0O0O.oO00oO0o.C7513eyd3OXAZgV;
import oOOO0O0O.oO0OO00O.OooOo00;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class cWbN6pumKk extends AdInternal {
    @NotNull
    private final C7848OoooOOO adSize;
    @Nullable
    private C7848OoooOOO updatedAdSize;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public cWbN6pumKk(@NotNull Context context, @NotNull C7848OoooOOO ooooOOO) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(ooooOOO, d9.h.O);
        this.adSize = ooooOOO;
    }

    public void adLoadedAndUpdateConfigure$vungle_ads_release(@NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        super.adLoadedAndUpdateConfigure$vungle_ads_release(oooOo0);
        if (this.adSize.isAdaptiveWidth$vungle_ads_release() || this.adSize.isAdaptiveHeight$vungle_ads_release()) {
            Pair<Integer, Integer> deviceWidthAndHeightWithOrientation = OooOo00.INSTANCE.getDeviceWidthAndHeightWithOrientation(getContext(), 0);
            int intValue = deviceWidthAndHeightWithOrientation.component1().intValue();
            int intValue2 = deviceWidthAndHeightWithOrientation.component2().intValue();
            int adWidth = this.adSize.isAdaptiveWidth$vungle_ads_release() ? oooOo0.adWidth() : this.adSize.getWidth();
            int adHeight = this.adSize.isAdaptiveHeight$vungle_ads_release() ? oooOo0.adHeight() : this.adSize.getHeight();
            int min = Math.min(intValue, adWidth);
            int min2 = Math.min(intValue2, adHeight);
            if (this.adSize.isAdaptiveHeight$vungle_ads_release() && this.adSize.getHeight() > 0) {
                min2 = Math.min(this.adSize.getHeight(), min2);
            }
            this.updatedAdSize = new C7848OoooOOO(min, min2);
        }
    }

    @NotNull
    public C7848OoooOOO getAdSizeForAdRequest() {
        return this.adSize;
    }

    @Nullable
    public final C7848OoooOOO getUpdatedAdSize$vungle_ads_release() {
        return this.updatedAdSize;
    }

    public boolean isValidAdSize(@Nullable C7848OoooOOO ooooOOO) {
        if (ooooOOO != null) {
            return ooooOOO.isValidSize$vungle_ads_release();
        }
        return false;
    }

    public boolean isValidAdTypeForPlacement(@NotNull o0000O00 o0000o00) {
        C8255OooO0o0.OooOOO0(o0000o00, "placement");
        return o0000o00.isBanner() || o0000o00.isMREC() || o0000o00.isInline();
    }

    public final void setUpdatedAdSize$vungle_ads_release(@Nullable C7848OoooOOO ooooOOO) {
        this.updatedAdSize = ooooOOO;
    }

    @NotNull
    public final C7509DxDJysLV5r wrapCallback$vungle_ads_release(@NotNull C7513eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adPlayCallback");
        return new R7N8DF4OVS(eyd3oxazgv, this);
    }
}
