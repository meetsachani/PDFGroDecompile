package oOOO0O0O.oO00OOO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Arrays;

public final class R7N8DF4OVS extends cWbN6pumKk {
    private final char[] rangeEnds;
    private final char[] rangeStarts;

    public R7N8DF4OVS(String str, char[] cArr, char[] cArr2) {
        super(str);
        this.rangeStarts = cArr;
        this.rangeEnds = cArr2;
        C6887OooO0oo.OooO(cArr.length == cArr2.length);
        int i = 0;
        while (i < cArr.length) {
            C6887OooO0oo.OooO(cArr[i] <= cArr2[i]);
            int i2 = i + 1;
            if (i2 < cArr.length) {
                C6887OooO0oo.OooO(cArr2[i] < cArr[i2]);
            }
            i = i2;
        }
    }

    public final boolean BsUTWEAMAI(char c) {
        int binarySearch = Arrays.binarySearch(this.rangeStarts, c);
        if (binarySearch >= 0) {
            return true;
        }
        int i = binarySearch - 1;
        return i >= 0 && c <= this.rangeEnds[i];
    }
}
