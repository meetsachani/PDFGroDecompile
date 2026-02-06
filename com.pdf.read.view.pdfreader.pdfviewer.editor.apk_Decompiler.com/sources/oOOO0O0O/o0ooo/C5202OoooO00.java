package oOOO0O0O.o0Ooo;

import com.google.common.collect.EnumMultiset;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Ooo.OoooO00  reason: case insensitive filesystem */
public final class C5202OoooO00 implements Iterator {
    public int o0000OO = -1;
    public int o0000OO0 = 0;
    public final /* synthetic */ EnumMultiset o0000OOO;
    public final /* synthetic */ int o0000OOo;
    public final /* synthetic */ EnumMultiset o0000Oo0;

    public C5202OoooO00(EnumMultiset enumMultiset, int i) {
        this.o0000OOo = i;
        this.o0000Oo0 = enumMultiset;
        this.o0000OOO = enumMultiset;
    }

    public final Object HISPj7KHQ7(int i) {
        switch (this.o0000OOo) {
            case 0:
                return this.o0000Oo0.enumConstants[i];
            default:
                return new C5201OoooO0(this, i);
        }
    }

    public final boolean hasNext() {
        while (true) {
            int i = this.o0000OO0;
            EnumMultiset enumMultiset = this.o0000OOO;
            if (i >= enumMultiset.enumConstants.length) {
                return false;
            }
            int[] access$100 = enumMultiset.counts;
            int i2 = this.o0000OO0;
            if (access$100[i2] > 0) {
                return true;
            }
            this.o0000OO0 = i2 + 1;
        }
    }

    public final Object next() {
        if (hasNext()) {
            Object HISPj7KHQ7 = HISPj7KHQ7(this.o0000OO0);
            int i = this.o0000OO0;
            this.o0000OO = i;
            this.o0000OO0 = i + 1;
            return HISPj7KHQ7;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        C8275HISPj7KHQ7.OooOO0o(this.o0000OO >= 0);
        EnumMultiset enumMultiset = this.o0000OOO;
        if (enumMultiset.counts[this.o0000OO] > 0) {
            EnumMultiset.access$210(enumMultiset);
            EnumMultiset.access$322(enumMultiset, (long) enumMultiset.counts[this.o0000OO]);
            enumMultiset.counts[this.o0000OO] = 0;
        }
        this.o0000OO = -1;
    }
}
