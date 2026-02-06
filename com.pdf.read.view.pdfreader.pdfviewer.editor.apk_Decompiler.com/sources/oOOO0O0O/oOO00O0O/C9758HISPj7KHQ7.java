package oOOO0O0O.oOo00O0O;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo00O0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9758HISPj7KHQ7 {
    private static final String DELTA_END = "]";
    private static final String DELTA_START = "[";
    private static final String ELLIPSIS = "...";
    private String fActual;
    private int fContextLength = 20;
    private String fExpected;
    private int fPrefix;
    private int fSuffix;

    public C9758HISPj7KHQ7(String str, String str2) {
        this.fExpected = str;
        this.fActual = str2;
    }

    public final String HISPj7KHQ7(String str) {
        String str2;
        String str3 = this.fExpected;
        if (str3 == null || (str2 = this.fActual) == null || str3.equals(str2)) {
            return C6887OooO0oo.OooOoO(str, this.fExpected, this.fActual);
        }
        this.fPrefix = 0;
        int min = Math.min(this.fExpected.length(), this.fActual.length());
        while (true) {
            int i = this.fPrefix;
            if (i >= min || this.fExpected.charAt(i) != this.fActual.charAt(this.fPrefix)) {
                int length = this.fExpected.length() - 1;
                int length2 = this.fActual.length() - 1;
            } else {
                this.fPrefix++;
            }
        }
        int length3 = this.fExpected.length() - 1;
        int length22 = this.fActual.length() - 1;
        while (true) {
            int i2 = this.fPrefix;
            if (length22 < i2 || length3 < i2 || this.fExpected.charAt(length3) != this.fActual.charAt(length22)) {
                this.fSuffix = this.fExpected.length() - length3;
            } else {
                length22--;
                length3--;
            }
        }
        this.fSuffix = this.fExpected.length() - length3;
        return C6887OooO0oo.OooOoO(str, Wja3o2vx62(this.fExpected), Wja3o2vx62(this.fActual));
    }

    public final String Wja3o2vx62(String str) {
        String OooO0oO = C2371HISPj7KHQ7.OooO0oO(new StringBuilder("["), str.substring(this.fPrefix, (str.length() - this.fSuffix) + 1), "]");
        String str2 = "";
        if (this.fPrefix > 0) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.fPrefix > this.fContextLength ? ELLIPSIS : str2);
            sb2.append(this.fExpected.substring(Math.max(0, this.fPrefix - this.fContextLength), this.fPrefix));
            sb.append(sb2.toString());
            sb.append(OooO0oO);
            OooO0oO = sb.toString();
        }
        if (this.fSuffix <= 0) {
            return OooO0oO;
        }
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(OooO0oO);
        int min = Math.min((this.fExpected.length() - this.fSuffix) + 1 + this.fContextLength, this.fExpected.length());
        StringBuilder sb3 = new StringBuilder();
        String str3 = this.fExpected;
        sb3.append(str3.substring((str3.length() - this.fSuffix) + 1, min));
        if ((this.fExpected.length() - this.fSuffix) + 1 < this.fExpected.length() - this.fContextLength) {
            str2 = ELLIPSIS;
        }
        sb3.append(str2);
        OooOO0O.append(sb3.toString());
        return OooOO0O.toString();
    }
}
