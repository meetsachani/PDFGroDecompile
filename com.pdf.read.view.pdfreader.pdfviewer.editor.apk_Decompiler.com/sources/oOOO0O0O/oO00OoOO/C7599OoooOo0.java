package oOOO0O0O.oO00ooOo;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.OoooOo0  reason: case insensitive filesystem */
public final class C7599OoooOo0 {
    private List<C7578OooOoOO> addrs;
    private C7616eyd3OXAZgV attrs = C7616eyd3OXAZgV.HISPj7KHQ7;
    private Object[][] customOptions;

    public C7599OoooOo0() {
        int[] iArr = new int[2];
        iArr[1] = 2;
        iArr[0] = 0;
        this.customOptions = (Object[][]) Array.newInstance(Object.class, iArr);
    }

    public static void HISPj7KHQ7(C7599OoooOo0 ooooOo0, Object[][] objArr) {
        int length = objArr.length;
        int[] iArr = new int[2];
        iArr[1] = 2;
        iArr[0] = length;
        Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, iArr);
        ooooOo0.customOptions = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
    }

    public final void BsUTWEAMAI(C7616eyd3OXAZgV eyd3oxazgv) {
        C5505OooOOO0.OoooO0O(eyd3oxazgv, "attrs");
        this.attrs = eyd3oxazgv;
    }

    public final void DxDJysLV5r(List list) {
        C5505OooOOO0.Oooo0oO(!list.isEmpty(), "addrs is empty");
        this.addrs = Collections.unmodifiableList(new ArrayList(list));
    }

    public final void Wja3o2vx62(o0OoOo0 o0oooo0) {
        C7600OoooOoO ooooOoO = C7629ooOO.Wja3o2vx62;
        int i = 0;
        while (true) {
            Object[][] objArr = this.customOptions;
            if (i >= objArr.length) {
                i = -1;
                break;
            } else if (ooooOoO.equals(objArr[i][0])) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            int[] iArr = new int[2];
            iArr[1] = 2;
            iArr[0] = this.customOptions.length + 1;
            Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, iArr);
            Object[][] objArr3 = this.customOptions;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.customOptions = objArr2;
            i = objArr2.length - 1;
        }
        this.customOptions[i] = new Object[]{ooooOoO, o0oooo0};
    }

    public final C7601OoooOoo eyd3OXAZgV() {
        return new C7601OoooOoo(this.addrs, this.attrs, this.customOptions);
    }
}
