package oOOO0O0O.o00oO0o;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0;

/* renamed from: oOOO0O0O.o00oO0o.OoooOO0  reason: case insensitive filesystem */
public final class C3042OoooOO0 {
    private final List<Integer> list = new ArrayList();

    public final int DxDJysLV5r() {
        int intValue;
        if (this.list.size() > 0) {
            int intValue2 = this.list.get(0).intValue();
            while ((!this.list.isEmpty()) && this.list.get(0).intValue() == intValue2) {
                List<Integer> list2 = this.list;
                list2.set(0, OooOO0.o000OO(list2));
                List<Integer> list3 = this.list;
                list3.remove(list3.size() - 1);
                int size = this.list.size();
                int size2 = this.list.size() >>> 1;
                int i = 0;
                while (i < size2) {
                    int intValue3 = this.list.get(i).intValue();
                    int i2 = (i + 1) * 2;
                    int i3 = i2 - 1;
                    int intValue4 = this.list.get(i3).intValue();
                    if (i2 < size && (intValue = this.list.get(i2).intValue()) > intValue4) {
                        if (intValue <= intValue3) {
                            break;
                        }
                        this.list.set(i, Integer.valueOf(intValue));
                        this.list.set(i2, Integer.valueOf(intValue3));
                        i = i2;
                    } else if (intValue4 <= intValue3) {
                        break;
                    } else {
                        this.list.set(i, Integer.valueOf(intValue4));
                        this.list.set(i3, Integer.valueOf(intValue3));
                        i = i3;
                    }
                }
            }
            return intValue2;
        }
        C3000OooO0O0.DxDJysLV5r("Set is empty");
        throw null;
    }

    public final void HISPj7KHQ7(int i) {
        if (!(!this.list.isEmpty()) || !(this.list.get(0).intValue() == i || ((Number) C3038OoooO.OooO00o(1, this.list)).intValue() == i)) {
            int size = this.list.size();
            this.list.add(Integer.valueOf(i));
            while (size > 0) {
                int i2 = ((size + 1) >>> 1) - 1;
                int intValue = this.list.get(i2).intValue();
                if (i <= intValue) {
                    break;
                }
                this.list.set(size, Integer.valueOf(intValue));
                size = i2;
            }
            this.list.set(size, Integer.valueOf(i));
        }
    }

    public final boolean Wja3o2vx62() {
        return !this.list.isEmpty();
    }

    public final int eyd3OXAZgV() {
        return ((Number) OooOO0.o00000oO(this.list)).intValue();
    }
}
