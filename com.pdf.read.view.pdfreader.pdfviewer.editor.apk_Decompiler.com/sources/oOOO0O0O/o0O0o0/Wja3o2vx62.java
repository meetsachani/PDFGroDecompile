package oOOO0O0O.o0O0o0;

import com.d.a.g;
import com.google.common.collect.o0000Ooo;
import com.ping.comed.collect.C7011o00oO0o;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0Ooo.C5253o000Oo00;
import oOOO0O0O.oOo00Oo0.C9841o000OO0o;
import oOOO0O0O.oOo00Oo0.OooO;

public final class Wja3o2vx62 implements Iterator {
    public final /* synthetic */ Iterator o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ Wja3o2vx62(Object obj, Iterator it2, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = it2;
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.hasNext();
            case 1:
                return this.o0000OO.hasNext();
            default:
                return this.o0000OO.hasNext();
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                return new DxDJysLV5r((String) this.o0000OO.next(), (g) ((Iterator) this.o0000OOO).next());
            case 1:
                ((o0000Ooo) this.o0000OOO).getClass();
                return new C5253o000Oo00((Map.Entry) this.o0000OO.next(), 1);
            default:
                return new C9841o000OO0o((Map.Entry) this.o0000OO.next());
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                this.o0000OO.remove();
                ((o0000Ooo) this.o0000OOO).BsUTWEAMAI();
                return;
            default:
                this.o0000OO.remove();
                ((C7011o00oO0o) ((OooO) this.o0000OOO).o0000OOo).SJowARcXwM();
                return;
        }
    }

    public Wja3o2vx62(Iterator it2, Iterator it3) {
        this.o0000OO0 = 0;
        this.o0000OO = it2;
        this.o0000OOO = it3;
    }
}
