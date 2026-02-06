package oOOO0O0O.o000oOoO;

import android.os.Bundle;

/* renamed from: oOOO0O0O.o000oOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1667Wja3o2vx62 {
    public final Integer DxDJysLV5r;
    public final Integer HISPj7KHQ7;
    public final Integer Wja3o2vx62;
    public final Integer eyd3OXAZgV;

    public /* synthetic */ C1667Wja3o2vx62(Integer num, Integer num2, Integer num3, Integer num4) {
        this.HISPj7KHQ7 = num;
        this.Wja3o2vx62 = num2;
        this.eyd3OXAZgV = num3;
        this.DxDJysLV5r = num4;
    }

    public Bundle HISPj7KHQ7() {
        Bundle bundle = new Bundle();
        Integer num = this.HISPj7KHQ7;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.Wja3o2vx62;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.eyd3OXAZgV;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.DxDJysLV5r;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
