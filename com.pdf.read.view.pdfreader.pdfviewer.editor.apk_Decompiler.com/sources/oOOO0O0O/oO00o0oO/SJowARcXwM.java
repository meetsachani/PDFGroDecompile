package oOOO0O0O.oO00o0oO;

import com.vungle.ads.fpd.LengthOfResidence;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM {
    private SJowARcXwM() {
    }

    @NotNull
    public final LengthOfResidence fromYears$vungle_ads_release(int i) {
        LengthOfResidence lengthOfResidence;
        LengthOfResidence[] values = LengthOfResidence.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                lengthOfResidence = null;
                break;
            }
            lengthOfResidence = values[i2];
            C8302SJowARcXwM range = lengthOfResidence.getRange();
            int HISPj7KHQ7 = range.HISPj7KHQ7();
            if (i <= range.DxDJysLV5r() && HISPj7KHQ7 <= i) {
                break;
            }
            i2++;
        }
        return lengthOfResidence == null ? LengthOfResidence.LESS_THAN_ONE_YEAR : lengthOfResidence;
    }

    public /* synthetic */ SJowARcXwM(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
