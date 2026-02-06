package oOOO0O0O.oOO00OO0;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class Wja3o2vx62 extends C8817OooO0o {
    private C8829OooOOo0 values;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOO00OO0.Wja3o2vx62, java.lang.Object] */
    public static Wja3o2vx62 OooO0O0(Object obj) {
        if (obj instanceof Wja3o2vx62) {
            return (Wja3o2vx62) obj;
        }
        if (obj == null) {
            return null;
        }
        C8829OooOOo0 OooOO0o = C8829OooOOo0.OooOO0o(obj);
        ? obj2 = new Object();
        obj2.values = OooOO0o;
        return obj2;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.values;
    }

    public final HISPj7KHQ7 OooO00o() {
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.values.o0000OO0;
        if (cwbn6pumkkArr.length == 0) {
            return null;
        }
        return HISPj7KHQ7.OooO00o(cwbn6pumkkArr[0]);
    }

    public final HISPj7KHQ7[] OooO0OO() {
        int length = this.values.o0000OO0.length;
        HISPj7KHQ7[] hISPj7KHQ7Arr = new HISPj7KHQ7[length];
        for (int i = 0; i != length; i++) {
            hISPj7KHQ7Arr[i] = HISPj7KHQ7.OooO00o(this.values.o0000OO0[i]);
        }
        return hISPj7KHQ7Arr;
    }

    public final boolean OooO0Oo() {
        return this.values.o0000OO0.length > 1;
    }

    public final int size() {
        return this.values.o0000OO0.length;
    }
}
