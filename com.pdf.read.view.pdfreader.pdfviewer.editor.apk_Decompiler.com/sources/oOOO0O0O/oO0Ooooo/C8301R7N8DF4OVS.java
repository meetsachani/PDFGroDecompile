package oOOO0O0O.oO0oOOoO;

import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOoO.R7N8DF4OVS  reason: case insensitive filesystem */
public class C8301R7N8DF4OVS implements Iterable, C8271HISPj7KHQ7 {
    private final int first;
    private final int last;
    private final int step;

    public C8301R7N8DF4OVS(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.first = i;
            this.last = SJowARcXwM.OooOOOo(i, i2, i3);
            this.step = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final int BsUTWEAMAI() {
        return this.step;
    }

    public final int DxDJysLV5r() {
        return this.last;
    }

    public final int HISPj7KHQ7() {
        return this.first;
    }

    /* renamed from: R7N8DF4OVS */
    public final C8304cWbN6pumKk iterator() {
        return new C8304cWbN6pumKk(this.first, this.last, this.step);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C8301R7N8DF4OVS) {
            if (!isEmpty() || !((C8301R7N8DF4OVS) obj).isEmpty()) {
                C8301R7N8DF4OVS r7n8df4ovs = (C8301R7N8DF4OVS) obj;
                if (!(this.first == r7n8df4ovs.first && this.last == r7n8df4ovs.last && this.step == r7n8df4ovs.step)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.first * 31) + this.last) * 31) + this.step;
    }

    public boolean isEmpty() {
        if (this.step > 0) {
            if (this.first <= this.last) {
                return false;
            }
        } else if (this.first >= this.last) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.step > 0) {
            sb = new StringBuilder();
            sb.append(this.first);
            sb.append("..");
            sb.append(this.last);
            sb.append(" step ");
            i = this.step;
        } else {
            sb = new StringBuilder();
            sb.append(this.first);
            sb.append(" downTo ");
            sb.append(this.last);
            sb.append(" step ");
            i = -this.step;
        }
        sb.append(i);
        return sb.toString();
    }
}
