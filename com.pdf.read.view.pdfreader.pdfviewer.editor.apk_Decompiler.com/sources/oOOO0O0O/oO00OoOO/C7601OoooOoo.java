package oOOO0O0O.oO00ooOo;

import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.OoooOoo  reason: case insensitive filesystem */
public final class C7601OoooOoo {
    private final List<C7578OooOoOO> addrs;
    private final C7616eyd3OXAZgV attrs;
    private final Object[][] customOptions;

    public C7601OoooOoo(List list, C7616eyd3OXAZgV eyd3oxazgv, Object[][] objArr) {
        C5505OooOOO0.OoooO0O(list, "addresses are not set");
        this.addrs = list;
        C5505OooOOO0.OoooO0O(eyd3oxazgv, "attrs");
        this.attrs = eyd3oxazgv;
        C5505OooOOO0.OoooO0O(objArr, "customOptions");
        this.customOptions = objArr;
    }

    public final C7599OoooOo0 DxDJysLV5r() {
        C7599OoooOo0 ooooOo0 = new C7599OoooOo0();
        ooooOo0.DxDJysLV5r(this.addrs);
        ooooOo0.BsUTWEAMAI(this.attrs);
        C7599OoooOo0.HISPj7KHQ7(ooooOo0, this.customOptions);
        return ooooOo0;
    }

    public final List HISPj7KHQ7() {
        return this.addrs;
    }

    public final C7616eyd3OXAZgV Wja3o2vx62() {
        return this.attrs;
    }

    public final Object eyd3OXAZgV() {
        C7600OoooOoO ooooOoO = C7629ooOO.Wja3o2vx62;
        int i = 0;
        while (true) {
            Object[][] objArr = this.customOptions;
            if (i >= objArr.length) {
                return C7629ooOO.Wja3o2vx62.defaultValue;
            }
            if (ooooOoO.equals(objArr[i][0])) {
                return this.customOptions[i][1];
            }
            i++;
        }
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(this.addrs, "addrs");
        o000oOoO.eyd3OXAZgV(this.attrs, "attrs");
        o000oOoO.eyd3OXAZgV(Arrays.deepToString(this.customOptions), "customOptions");
        return o000oOoO.toString();
    }
}
