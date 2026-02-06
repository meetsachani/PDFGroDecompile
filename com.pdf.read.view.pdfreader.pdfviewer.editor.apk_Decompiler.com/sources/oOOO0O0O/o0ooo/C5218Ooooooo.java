package oOOO0O0O.o0Ooo;

import com.google.common.collect.ImmutableCollection;
import java.util.Arrays;
import java.util.Collection;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Ooo.Ooooooo  reason: case insensitive filesystem */
public abstract class C5218Ooooooo extends Wja3o2vx62 {
    public Object[] HISPj7KHQ7;
    public int Wja3o2vx62 = 0;
    public boolean eyd3OXAZgV;

    public C5218Ooooooo(int i) {
        C8275HISPj7KHQ7.OooO(i, "initialCapacity");
        this.HISPj7KHQ7 = new Object[i];
    }

    public final void Ooooo0o(Object obj) {
        obj.getClass();
        Oooooo(this.Wja3o2vx62 + 1);
        Object[] objArr = this.HISPj7KHQ7;
        int i = this.Wja3o2vx62;
        this.Wja3o2vx62 = i + 1;
        objArr[i] = obj;
    }

    public void OooooO0(Object obj) {
        Ooooo0o(obj);
    }

    public final void OooooOO(int i, Object[] objArr) {
        eyd3OXAZgV.OooO0OO(i, objArr);
        Oooooo(this.Wja3o2vx62 + i);
        System.arraycopy(objArr, 0, this.HISPj7KHQ7, this.Wja3o2vx62, i);
        this.Wja3o2vx62 += i;
    }

    public final void OooooOo(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            Oooooo(collection.size() + this.Wja3o2vx62);
            if (collection instanceof ImmutableCollection) {
                this.Wja3o2vx62 = ((ImmutableCollection) collection).copyIntoArray(this.HISPj7KHQ7, this.Wja3o2vx62);
                return;
            }
        }
        for (Object OooO00o : iterable) {
            OooO00o(OooO00o);
        }
    }

    public final void Oooooo(int i) {
        Object[] objArr = this.HISPj7KHQ7;
        if (objArr.length < i) {
            this.HISPj7KHQ7 = Arrays.copyOf(objArr, Wja3o2vx62.OooOOo(objArr.length, i));
            this.eyd3OXAZgV = false;
        } else if (this.eyd3OXAZgV) {
            this.HISPj7KHQ7 = (Object[]) objArr.clone();
            this.eyd3OXAZgV = false;
        }
    }

    public void Oooooo0(Iterable iterable) {
        OooooOo(iterable);
    }
}
