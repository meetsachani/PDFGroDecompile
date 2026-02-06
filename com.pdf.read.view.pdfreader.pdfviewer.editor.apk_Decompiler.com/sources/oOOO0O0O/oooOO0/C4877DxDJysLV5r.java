package oOOO0O0O.oooOO0;

import com.dropbox.core.e.c.b$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.oooOO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4877DxDJysLV5r {
    public static final C4877DxDJysLV5r HISPj7KHQ7;
    public static final C4877DxDJysLV5r Wja3o2vx62;
    private b$b c;
    /* access modifiers changed from: private */
    public C4879R7N8DF4OVS d;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oooOO0.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oooOO0.DxDJysLV5r, java.lang.Object] */
    static {
        b$b b_b = b$b.NO_PERMISSION;
        ? obj = new Object();
        obj.c = b_b;
        HISPj7KHQ7 = obj;
        b$b b_b2 = b$b.OTHER;
        ? obj2 = new Object();
        obj2.c = b_b2;
        Wja3o2vx62 = obj2;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oooOO0.DxDJysLV5r, java.lang.Object] */
    public static C4877DxDJysLV5r Wja3o2vx62(C4879R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs != null) {
            b$b b_b = b$b.INVALID_ROOT;
            ? obj = new Object();
            obj.c = b_b;
            obj.d = r7n8df4ovs;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final b$b HISPj7KHQ7() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C4877DxDJysLV5r)) {
            return false;
        }
        C4877DxDJysLV5r dxDJysLV5r = (C4877DxDJysLV5r) obj;
        b$b b_b = this.c;
        if (b_b != dxDJysLV5r.c) {
            return false;
        }
        int i = C4881Wja3o2vx62.HISPj7KHQ7[b_b.ordinal()];
        if (i != 1) {
            return i == 2 || i == 3;
        }
        C4879R7N8DF4OVS r7n8df4ovs = this.d;
        C4879R7N8DF4OVS r7n8df4ovs2 = dxDJysLV5r.d;
        return r7n8df4ovs == r7n8df4ovs2 || r7n8df4ovs.equals(r7n8df4ovs2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.d});
    }

    public final String toString() {
        return C4883eyd3OXAZgV.HISPj7KHQ7.eyd3OXAZgV(this, false);
    }
}
