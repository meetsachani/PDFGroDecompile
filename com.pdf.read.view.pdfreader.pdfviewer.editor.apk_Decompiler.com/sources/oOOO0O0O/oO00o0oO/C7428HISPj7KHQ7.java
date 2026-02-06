package oOOO0O0O.oO00o0oO;

import com.vungle.ads.fpd.AgeRange;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00o0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7428HISPj7KHQ7 {
    private C7428HISPj7KHQ7() {
    }

    @NotNull
    public final AgeRange fromAge$vungle_ads_release(int i) {
        AgeRange ageRange;
        AgeRange[] values = AgeRange.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                ageRange = null;
                break;
            }
            ageRange = values[i2];
            C8302SJowARcXwM range = ageRange.getRange();
            int HISPj7KHQ7 = range.HISPj7KHQ7();
            if (i <= range.DxDJysLV5r() && HISPj7KHQ7 <= i) {
                break;
            }
            i2++;
        }
        return ageRange == null ? AgeRange.OTHERS : ageRange;
    }

    public /* synthetic */ C7428HISPj7KHQ7(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
