package oOOO0O0O.oOOoOOO0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO00Ooo0.C7390Wja3o2vx62;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOOoOOO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9557HISPj7KHQ7 extends C9574Wja3o2vx62 implements Iterable, C9567OooOO0 {
    private boolean needToBeUpdated;
    private final List<C9574Wja3o2vx62> objects = new ArrayList();

    public final Object OooO0O0(C9568OooOO0O oooOO0O) {
        ((C7390Wja3o2vx62) oooOO0O).OooO0oo(this);
        return null;
    }

    public final void OooOOOo(int i, C9574Wja3o2vx62 wja3o2vx62) {
        this.objects.add(i, wja3o2vx62);
    }

    public final void OooOo0o(C7398eyd3OXAZgV eyd3oxazgv) {
        this.objects.add(eyd3oxazgv.DxDJysLV5r());
    }

    public final void OooOoOO(C9574Wja3o2vx62 wja3o2vx62) {
        this.objects.add(wja3o2vx62);
    }

    public final void Oooo000(int i, ArrayList arrayList) {
        this.objects.addAll(i, arrayList);
    }

    public final void Oooo00O(ArrayList arrayList) {
        this.objects.addAll(arrayList);
    }

    public final C9574Wja3o2vx62 Oooo0o0(int i) {
        return this.objects.get(i);
    }

    public final int OoooO00(int i, int i2) {
        if (i >= this.objects.size()) {
            return i2;
        }
        C9574Wja3o2vx62 wja3o2vx62 = this.objects.get(i);
        return wja3o2vx62 instanceof C9561OooO0OO ? ((C9561OooO0OO) wja3o2vx62).OooOoOO() : i2;
    }

    public final C9574Wja3o2vx62 OoooOoO(int i) {
        C9574Wja3o2vx62 wja3o2vx62 = this.objects.get(i);
        if (wja3o2vx62 instanceof C9562OooO0Oo) {
            wja3o2vx62 = ((C9562OooO0Oo) wja3o2vx62).Oooo00O();
        }
        if (wja3o2vx62 instanceof C9560OooO0O0) {
            return null;
        }
        return wja3o2vx62;
    }

    public final boolean Wja3o2vx62() {
        return this.needToBeUpdated;
    }

    public final void clear() {
        this.objects.clear();
    }

    public final Iterator iterator() {
        return this.objects.iterator();
    }

    public final void o000000(int i, C9574Wja3o2vx62 wja3o2vx62) {
        this.objects.set(i, wja3o2vx62);
    }

    public final float[] o00000o0() {
        int size = this.objects.size();
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            C9574Wja3o2vx62 OoooOoO = OoooOoO(i);
            fArr[i] = OoooOoO instanceof C9561OooO0OO ? ((C9561OooO0OO) OoooOoO).OooOOOo() : 0.0f;
        }
        return fArr;
    }

    public final ArrayList o0000oO() {
        return new ArrayList(this.objects);
    }

    public final String o000oOoO(int i) {
        if (i < this.objects.size()) {
            C9574Wja3o2vx62 wja3o2vx62 = this.objects.get(i);
            if (wja3o2vx62 instanceof C9559OooO00o) {
                return ((C9559OooO00o) wja3o2vx62).OooOOOo();
            }
        }
        return null;
    }

    public final int o00ooo(C9574Wja3o2vx62 wja3o2vx62) {
        for (int i = 0; i < this.objects.size(); i++) {
            C9574Wja3o2vx62 Oooo0o0 = Oooo0o0(i);
            if (Oooo0o0 == null) {
                if (Oooo0o0 == wja3o2vx62) {
                    return i;
                }
            } else if (Oooo0o0.equals(wja3o2vx62) || ((Oooo0o0 instanceof C9562OooO0Oo) && ((C9562OooO0Oo) Oooo0o0).Oooo00O().equals(wja3o2vx62))) {
                return i;
            }
        }
        return -1;
    }

    public final boolean o0O0O00(C9574Wja3o2vx62 wja3o2vx62) {
        boolean remove = this.objects.remove(wja3o2vx62);
        if (!remove) {
            for (int i = 0; i < this.objects.size(); i++) {
                C9574Wja3o2vx62 Oooo0o0 = Oooo0o0(i);
                if ((Oooo0o0 instanceof C9562OooO0Oo) && ((C9562OooO0Oo) Oooo0o0).Oooo00O().equals(wja3o2vx62)) {
                    return this.objects.remove(Oooo0o0);
                }
            }
        }
        return remove;
    }

    public final C9574Wja3o2vx62 o0OOO0o(int i) {
        return this.objects.remove(i);
    }

    public final void o0Oo0oo(C9574Wja3o2vx62 wja3o2vx62) {
        this.objects.remove(wja3o2vx62);
    }

    public final int size() {
        return this.objects.size();
    }

    public final String toString() {
        return "COSArray{" + this.objects + "}";
    }
}
