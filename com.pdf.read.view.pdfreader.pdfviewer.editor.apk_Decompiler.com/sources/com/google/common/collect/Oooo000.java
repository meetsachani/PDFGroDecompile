package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5291o00ooo;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public class Oooo000 {
    public Object[] HISPj7KHQ7;
    public int Wja3o2vx62 = 0;
    public C5291o00ooo eyd3OXAZgV;

    public Oooo000(int i) {
        this.HISPj7KHQ7 = new Object[(i * 2)];
    }

    public final void BsUTWEAMAI(int i) {
        int i2 = i * 2;
        Object[] objArr = this.HISPj7KHQ7;
        if (i2 > objArr.length) {
            this.HISPj7KHQ7 = Arrays.copyOf(objArr, Wja3o2vx62.OooOOo(objArr.length, i2));
        }
    }

    public Oooo000 DxDJysLV5r(Oooo000 oooo000) {
        oooo000.getClass();
        BsUTWEAMAI(this.Wja3o2vx62 + oooo000.Wja3o2vx62);
        System.arraycopy(oooo000.HISPj7KHQ7, 0, this.HISPj7KHQ7, this.Wja3o2vx62 * 2, oooo000.Wja3o2vx62 * 2);
        this.Wja3o2vx62 += oooo000.Wja3o2vx62;
        return this;
    }

    public final ImmutableMap HISPj7KHQ7(boolean z) {
        C5291o00ooo o00ooo;
        C5291o00ooo o00ooo2;
        if (!z || (o00ooo2 = this.eyd3OXAZgV) == null) {
            RegularImmutableMap create = RegularImmutableMap.create(this.Wja3o2vx62, this.HISPj7KHQ7, this);
            if (!z || (o00ooo = this.eyd3OXAZgV) == null) {
                return create;
            }
            throw o00ooo.HISPj7KHQ7();
        }
        throw o00ooo2.HISPj7KHQ7();
    }

    public Oooo000 OyIbF7L6XB(Map map) {
        return SJowARcXwM(map.entrySet());
    }

    public Oooo000 R7N8DF4OVS(Object obj, Object obj2) {
        BsUTWEAMAI(this.Wja3o2vx62 + 1);
        C8275HISPj7KHQ7.OooO0oo(obj, obj2);
        Object[] objArr = this.HISPj7KHQ7;
        int i = this.Wja3o2vx62;
        objArr[i * 2] = obj;
        objArr[(i * 2) + 1] = obj2;
        this.Wja3o2vx62 = i + 1;
        return this;
    }

    public Oooo000 SJowARcXwM(Iterable iterable) {
        if (iterable instanceof Collection) {
            BsUTWEAMAI(((Collection) iterable).size() + this.Wja3o2vx62);
        }
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            cWbN6pumKk((Map.Entry) it2.next());
        }
        return this;
    }

    public ImmutableMap Wja3o2vx62() {
        return HISPj7KHQ7(false);
    }

    public void cWbN6pumKk(Map.Entry entry) {
        R7N8DF4OVS(entry.getKey(), entry.getValue());
    }

    public ImmutableMap eyd3OXAZgV() {
        return HISPj7KHQ7(true);
    }
}
