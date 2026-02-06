package oOOO0O0O.OooOo0;

import com.ironsource.d9;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooOo0.OooO0O0  reason: case insensitive filesystem */
public final class C0440OooO0O0 implements Iterator, Map.Entry {
    public int o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public int o0000OOO;
    public boolean o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public C0440OooO0O0(C0442OooO0Oo oooO0Oo) {
        this.o0000Oo0 = oooO0Oo;
        this.o0000OOo = false;
        this.o0000OO = oooO0Oo.DxDJysLV5r() - 1;
        this.o0000OOO = -1;
    }

    public final boolean equals(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                if (!this.o0000OOo) {
                    throw new IllegalStateException("This container does not support retaining Map.Entry objects");
                } else if (!(obj instanceof Map.Entry)) {
                    return false;
                } else {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    int i = this.o0000OOO;
                    C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000Oo0;
                    Object Wja3o2vx62 = oooO0Oo.Wja3o2vx62(i, 0);
                    if (key != Wja3o2vx62 && (key == null || !key.equals(Wja3o2vx62))) {
                        return false;
                    }
                    Object value = entry.getValue();
                    Object Wja3o2vx622 = oooO0Oo.Wja3o2vx62(this.o0000OOO, 1);
                    return value == Wja3o2vx622 || (value != null && value.equals(Wja3o2vx622));
                }
            default:
                if (!this.o0000OOo) {
                    throw new IllegalStateException("This container does not support retaining Map.Entry objects");
                } else if (!(obj instanceof Map.Entry)) {
                    return false;
                } else {
                    Map.Entry entry2 = (Map.Entry) obj;
                    Object key2 = entry2.getKey();
                    int i2 = this.o0000OOO;
                    C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000Oo0;
                    return C8255OooO0o0.OooO0o(key2, eyd3oxazgv.SJowARcXwM(i2)) && C8255OooO0o0.OooO0o(entry2.getValue(), eyd3oxazgv.OooO0OO(this.o0000OOO));
                }
        }
    }

    public final Object getKey() {
        switch (this.o0000OO0) {
            case 0:
                if (this.o0000OOo) {
                    return ((C0442OooO0Oo) this.o0000Oo0).Wja3o2vx62(this.o0000OOO, 0);
                }
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            default:
                if (this.o0000OOo) {
                    return ((C0798eyd3OXAZgV) this.o0000Oo0).SJowARcXwM(this.o0000OOO);
                }
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
    }

    public final Object getValue() {
        switch (this.o0000OO0) {
            case 0:
                if (this.o0000OOo) {
                    return ((C0442OooO0Oo) this.o0000Oo0).Wja3o2vx62(this.o0000OOO, 1);
                }
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            default:
                if (this.o0000OOo) {
                    return ((C0798eyd3OXAZgV) this.o0000Oo0).OooO0OO(this.o0000OOO);
                }
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
    }

    public final boolean hasNext() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO < this.o0000OO;
            default:
                return this.o0000OOO < this.o0000OO;
        }
    }

    public final int hashCode() {
        switch (this.o0000OO0) {
            case 0:
                if (this.o0000OOo) {
                    int i = this.o0000OOO;
                    C0442OooO0Oo oooO0Oo = (C0442OooO0Oo) this.o0000Oo0;
                    int i2 = 0;
                    Object Wja3o2vx62 = oooO0Oo.Wja3o2vx62(i, 0);
                    Object Wja3o2vx622 = oooO0Oo.Wja3o2vx62(this.o0000OOO, 1);
                    int hashCode = Wja3o2vx62 == null ? 0 : Wja3o2vx62.hashCode();
                    if (Wja3o2vx622 != null) {
                        i2 = Wja3o2vx622.hashCode();
                    }
                    return hashCode ^ i2;
                }
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            default:
                if (this.o0000OOo) {
                    int i3 = this.o0000OOO;
                    C0798eyd3OXAZgV eyd3oxazgv = (C0798eyd3OXAZgV) this.o0000Oo0;
                    Object SJowARcXwM = eyd3oxazgv.SJowARcXwM(i3);
                    Object OooO0OO = eyd3oxazgv.OooO0OO(this.o0000OOO);
                    int i4 = 0;
                    int hashCode2 = SJowARcXwM == null ? 0 : SJowARcXwM.hashCode();
                    if (OooO0OO != null) {
                        i4 = OooO0OO.hashCode();
                    }
                    return hashCode2 ^ i4;
                }
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
    }

    public final Object next() {
        switch (this.o0000OO0) {
            case 0:
                if (hasNext()) {
                    this.o0000OOO++;
                    this.o0000OOo = true;
                    return this;
                }
                throw new NoSuchElementException();
            default:
                if (hasNext()) {
                    this.o0000OOO++;
                    this.o0000OOo = true;
                    return this;
                }
                throw new NoSuchElementException();
        }
    }

    public final void remove() {
        switch (this.o0000OO0) {
            case 0:
                if (this.o0000OOo) {
                    ((C0442OooO0Oo) this.o0000Oo0).SJowARcXwM(this.o0000OOO);
                    this.o0000OOO--;
                    this.o0000OO--;
                    this.o0000OOo = false;
                    return;
                }
                throw new IllegalStateException();
            default:
                if (this.o0000OOo) {
                    ((C0798eyd3OXAZgV) this.o0000Oo0).OooO00o(this.o0000OOO);
                    this.o0000OOO--;
                    this.o0000OO--;
                    this.o0000OOo = false;
                    return;
                }
                throw new IllegalStateException();
        }
    }

    public final Object setValue(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                if (this.o0000OOo) {
                    return ((C0442OooO0Oo) this.o0000Oo0).OyIbF7L6XB(this.o0000OOO, obj);
                }
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            default:
                if (this.o0000OOo) {
                    return ((C0798eyd3OXAZgV) this.o0000Oo0).OooO0O0(this.o0000OOO, obj);
                }
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
    }

    public final String toString() {
        switch (this.o0000OO0) {
            case 0:
                return getKey() + d9.i.f4696b + getValue();
            default:
                return getKey() + d9.i.f4696b + getValue();
        }
    }

    public C0440OooO0O0(C0798eyd3OXAZgV eyd3oxazgv) {
        this.o0000Oo0 = eyd3oxazgv;
        this.o0000OO = eyd3oxazgv.size() - 1;
        this.o0000OOO = -1;
    }
}
