package oOOO0O0O.o000OooO;

import com.ironsource.m5;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000OooO.BsUTWEAMAI  reason: case insensitive filesystem */
public class C1501BsUTWEAMAI implements C1502DxDJysLV5r {
    private final Object[] pool;
    private int poolSize;

    public C1501BsUTWEAMAI(int i) {
        if (i > 0) {
            this.pool = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0".toString());
    }

    public boolean HISPj7KHQ7(Object obj) {
        boolean z;
        C8255OooO0o0.OooOOO0(obj, m5.p);
        int i = this.poolSize;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                z = false;
                break;
            } else if (this.pool[i2] == obj) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if (!z) {
            int i3 = this.poolSize;
            Object[] objArr = this.pool;
            if (i3 >= objArr.length) {
                return false;
            }
            objArr[i3] = obj;
            this.poolSize = i3 + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!".toString());
    }

    public Object Wja3o2vx62() {
        int i = this.poolSize;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object obj = this.pool[i2];
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.pool[i2] = null;
        this.poolSize--;
        return obj;
    }
}
