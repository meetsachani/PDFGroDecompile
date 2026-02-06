package oOOO0O0O.oO0OOOo0;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.internal.ConfigManager;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO0OO00O.OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class o000oOoO {
    private o000oOoO() {
    }

    @NotNull
    public final C7848OoooOOO getAdSizeWithWidth(@NotNull Context context, int i) {
        C8255OooO0o0.OooOOO0(context, "context");
        int intValue = OooOo00.INSTANCE.getDeviceWidthAndHeightWithOrientation(context, 0).component2().intValue();
        if (i < 0) {
            i = 0;
        }
        C7848OoooOOO ooooOOO = new C7848OoooOOO(i, intValue);
        if (ooooOOO.getWidth() == 0) {
            ooooOOO.setAdaptiveWidth$vungle_ads_release(true);
        }
        ooooOOO.setAdaptiveHeight$vungle_ads_release(true);
        return ooooOOO;
    }

    @NotNull
    public final C7848OoooOOO getAdSizeWithWidthAndHeight(int i, int i2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        C7848OoooOOO ooooOOO = new C7848OoooOOO(i, i2);
        if (ooooOOO.getWidth() == 0) {
            ooooOOO.setAdaptiveWidth$vungle_ads_release(true);
        }
        if (ooooOOO.getHeight() == 0) {
            ooooOOO.setAdaptiveHeight$vungle_ads_release(true);
        }
        return ooooOOO;
    }

    @NotNull
    public final C7848OoooOOO getValidAdSizeFromSize(int i, int i2, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, d9.j);
        o0000O00 placement = ConfigManager.INSTANCE.getPlacement(str);
        if (placement != null) {
            if (!placement.isInline()) {
                placement = null;
            }
            if (placement != null) {
                return C7848OoooOOO.Companion.getAdSizeWithWidthAndHeight(i, i2);
            }
        }
        C7848OoooOOO ooooOOO = C7848OoooOOO.MREC;
        if (i >= ooooOOO.getWidth() && i2 >= ooooOOO.getHeight()) {
            return ooooOOO;
        }
        C7848OoooOOO ooooOOO2 = C7848OoooOOO.BANNER_LEADERBOARD;
        if (i >= ooooOOO2.getWidth() && i2 >= ooooOOO2.getHeight()) {
            return ooooOOO2;
        }
        C7848OoooOOO ooooOOO3 = C7848OoooOOO.BANNER;
        if (i >= ooooOOO3.getWidth() && i2 >= ooooOOO3.getHeight()) {
            return ooooOOO3;
        }
        C7848OoooOOO ooooOOO4 = C7848OoooOOO.BANNER_SHORT;
        return (i < ooooOOO4.getWidth() || i2 < ooooOOO4.getHeight()) ? getAdSizeWithWidthAndHeight(i, i2) : ooooOOO4;
    }

    public /* synthetic */ o000oOoO(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
