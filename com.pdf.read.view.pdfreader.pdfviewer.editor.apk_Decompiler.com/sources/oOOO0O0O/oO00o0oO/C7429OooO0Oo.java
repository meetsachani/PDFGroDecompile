package oOOO0O0O.oO00o0oO;

import com.vungle.ads.fpd.MonthlyHousingCosts;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00o0oO.OooO0Oo  reason: case insensitive filesystem */
public final class C7429OooO0Oo {
    private C7429OooO0Oo() {
    }

    @NotNull
    public final MonthlyHousingCosts fromCost$vungle_ads_release(int i) {
        MonthlyHousingCosts monthlyHousingCosts;
        MonthlyHousingCosts[] values = MonthlyHousingCosts.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                monthlyHousingCosts = null;
                break;
            }
            monthlyHousingCosts = values[i2];
            C8302SJowARcXwM range = monthlyHousingCosts.getRange();
            int HISPj7KHQ7 = range.HISPj7KHQ7();
            if (i <= range.DxDJysLV5r() && HISPj7KHQ7 <= i) {
                break;
            }
            i2++;
        }
        return monthlyHousingCosts == null ? MonthlyHousingCosts.UNDER_500 : monthlyHousingCosts;
    }

    public /* synthetic */ C7429OooO0Oo(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
