package oOOO0O0O.oO0O000;

import java.net.SocketAddress;
import java.util.Arrays;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;

public final class OooO0O0 {
    public final String[] HISPj7KHQ7;
    public final int Wja3o2vx62;

    public OooO0O0(C7578OooOoOO oooOoOO) {
        C5505OooOOO0.OoooO0O(oooOoOO, "eag");
        this.HISPj7KHQ7 = new String[oooOoOO.HISPj7KHQ7().size()];
        int i = 0;
        for (SocketAddress obj : oooOoOO.HISPj7KHQ7()) {
            this.HISPj7KHQ7[i] = obj.toString();
            i++;
        }
        Arrays.sort(this.HISPj7KHQ7);
        this.Wja3o2vx62 = Arrays.hashCode(this.HISPj7KHQ7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof OooO0O0)) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        if (oooO0O0.Wja3o2vx62 == this.Wja3o2vx62) {
            String[] strArr = oooO0O0.HISPj7KHQ7;
            int length = strArr.length;
            String[] strArr2 = this.HISPj7KHQ7;
            if (length == strArr2.length) {
                return Arrays.equals(strArr, strArr2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.Wja3o2vx62;
    }

    public final String toString() {
        return Arrays.toString(this.HISPj7KHQ7);
    }
}
