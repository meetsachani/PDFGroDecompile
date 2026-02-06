package oOOO0O0O.o0o0O00o;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;

/* renamed from: oOOO0O0O.o0o0O00o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6231eyd3OXAZgV {
    private final List<C6230Wja3o2vx62> cachedGenerators;
    private final C6229HISPj7KHQ7 field;

    public C6231eyd3OXAZgV(C6229HISPj7KHQ7 hISPj7KHQ7) {
        this.field = hISPj7KHQ7;
        ArrayList arrayList = new ArrayList();
        this.cachedGenerators = arrayList;
        arrayList.add(new C6230Wja3o2vx62(hISPj7KHQ7, new int[]{1}));
    }

    public final void HISPj7KHQ7(int i, int[] iArr) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                if (i >= this.cachedGenerators.size()) {
                    C6230Wja3o2vx62 wja3o2vx62 = (C6230Wja3o2vx62) C3038OoooO.OooO00o(1, this.cachedGenerators);
                    for (int size = this.cachedGenerators.size(); size <= i; size++) {
                        C6229HISPj7KHQ7 hISPj7KHQ7 = this.field;
                        wja3o2vx62 = wja3o2vx62.R7N8DF4OVS(new C6230Wja3o2vx62(hISPj7KHQ7, new int[]{1, hISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7.eyd3OXAZgV() + (size - 1))}));
                        this.cachedGenerators.add(wja3o2vx62);
                    }
                }
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] eyd3OXAZgV = new C6230Wja3o2vx62(this.field, iArr2).cWbN6pumKk(i, 1).Wja3o2vx62(this.cachedGenerators.get(i))[1].eyd3OXAZgV();
                int length2 = i - eyd3OXAZgV.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[length + i2] = 0;
                }
                System.arraycopy(eyd3OXAZgV, 0, iArr, length + length2, eyd3OXAZgV.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
