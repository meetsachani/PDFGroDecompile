package oOOO0O0O.oO00o0oO;

import com.vungle.ads.fpd.MedianHomeValueUSD;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class OooO0OO {
    private OooO0OO() {
    }

    @NotNull
    public final MedianHomeValueUSD fromPrice$vungle_ads_release(int i) {
        MedianHomeValueUSD medianHomeValueUSD;
        MedianHomeValueUSD[] values = MedianHomeValueUSD.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                medianHomeValueUSD = null;
                break;
            }
            medianHomeValueUSD = values[i2];
            C8302SJowARcXwM range = medianHomeValueUSD.getRange();
            int HISPj7KHQ7 = range.HISPj7KHQ7();
            if (i <= range.DxDJysLV5r() && HISPj7KHQ7 <= i) {
                break;
            }
            i2++;
        }
        return medianHomeValueUSD == null ? MedianHomeValueUSD.UNDER_100K : medianHomeValueUSD;
    }

    public /* synthetic */ OooO0OO(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
