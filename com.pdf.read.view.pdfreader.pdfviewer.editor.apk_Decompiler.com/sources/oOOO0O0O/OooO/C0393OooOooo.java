package oOOO0O0O.OooO;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooO.OooOooo  reason: case insensitive filesystem */
public class C0393OooOooo extends C0387OooOoO {
    private ArrayList<C0387OooOoO> j = new ArrayList<>();
    private boolean k = true;
    private int l = 0;
    public int o0000OoO;
    public boolean o0000o0 = false;

    public final void BsUTWEAMAI(TimeInterpolator timeInterpolator) {
        this.l |= 1;
        ArrayList<C0387OooOoO> arrayList = this.j;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.j.get(i).BsUTWEAMAI(timeInterpolator);
            }
        }
        super.BsUTWEAMAI(timeInterpolator);
    }

    public final void DxDJysLV5r(long j2) {
        this.o0000OO0 = j2;
        if (j2 >= 0) {
            int size = this.j.size();
            for (int i = 0; i < size; i++) {
                this.j.get(i).DxDJysLV5r(j2);
            }
        }
    }

    public final void OooO00o(OooOo oooOo) {
        super.OooO00o(oooOo);
        this.l |= 8;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).OooO00o(oooOo);
        }
    }

    public final void OooO0OO(C0394Oooo00O oooo00O) {
        if (OooO0oo(oooo00O.Wja3o2vx62)) {
            Iterator<C0387OooOoO> it2 = this.j.iterator();
            while (it2.hasNext()) {
                C0387OooOoO next = it2.next();
                if (next.OooO0oo(oooo00O.Wja3o2vx62)) {
                    next.OooO0OO(oooo00O);
                    oooo00O.eyd3OXAZgV.add(next);
                }
            }
        }
    }

    public final void OooOO0o() {
        this.l |= 2;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).OooOO0o();
        }
    }

    public final void OooOOOO(View view) {
        for (int i = 0; i < this.j.size(); i++) {
            this.j.get(i).OooOOOO(view);
        }
        this.o0000OOO.add(view);
    }

    public final void OooOOo0(C0394Oooo00O oooo00O) {
        if (OooO0oo(oooo00O.Wja3o2vx62)) {
            Iterator<C0387OooOoO> it2 = this.j.iterator();
            while (it2.hasNext()) {
                C0387OooOoO next = it2.next();
                if (next.OooO0oo(oooo00O.Wja3o2vx62)) {
                    next.OooOOo0(oooo00O);
                    oooo00O.eyd3OXAZgV.add(next);
                }
            }
        }
    }

    public final void OooOo(View view) {
        super.OooOo(view);
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).OooOo(view);
        }
    }

    public final void OooOo00(View view) {
        for (int i = 0; i < this.j.size(); i++) {
            this.j.get(i).OooOo00(view);
        }
        this.o0000OOO.remove(view);
    }

    public final void OooOo0O(C0394Oooo00O oooo00O) {
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).OooOo0O(oooo00O);
        }
    }

    public final void OooOoO(View view) {
        super.OooOoO(view);
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            this.j.get(i).OooOoO(view);
        }
    }

    public final void OooOoO0() {
        if (this.j.isEmpty()) {
            OooOoo();
            OooOooO();
            return;
        }
        C0376OooO0o0 oooO0o0 = new C0376OooO0o0();
        oooO0o0.o0000OO = this;
        Iterator<C0387OooOoO> it2 = this.j.iterator();
        while (it2.hasNext()) {
            it2.next().OooO0O0(oooO0o0);
        }
        this.o0000OoO = this.j.size();
        if (!this.k) {
            for (int i = 1; i < this.j.size(); i++) {
                this.j.get(i - 1).OooO0O0(new C0376OooO0o0(this.j.get(i), 2));
            }
            C0387OooOoO oooOoO = this.j.get(0);
            if (oooOoO != null) {
                oooOoO.OooOoO0();
                return;
            }
            return;
        }
        Iterator<C0387OooOoO> it3 = this.j.iterator();
        while (it3.hasNext()) {
            it3.next().OooOoO0();
        }
    }

    /* renamed from: Oooo0 */
    public final C0387OooOoO clone() {
        C0393OooOooo oooOooo = (C0393OooOooo) super.clone();
        oooOooo.j = new ArrayList<>();
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            oooOooo.Oooo0OO(this.j.get(i).clone());
        }
        return oooOooo;
    }

    public final void Oooo0OO(C0387OooOoO oooOoO) {
        this.j.add(oooOoO);
        oooOoO.o0000OOo = this;
        long j2 = this.o0000OO0;
        if (j2 >= 0) {
            oooOoO.DxDJysLV5r(j2);
        }
        if ((this.l & 1) != 0) {
            oooOoO.BsUTWEAMAI(OooOo0o());
        }
        if ((this.l & 2) != 0) {
            oooOoO.OooOO0o();
        }
        if ((this.l & 4) != 0) {
            oooOoO.OyIbF7L6XB(OooOooo());
        }
        if ((this.l & 8) != 0) {
            oooOoO.OooO00o(Oooo00o());
        }
    }

    public final C0387OooOoO Oooo0o(int i) {
        if (i < 0 || i >= this.j.size()) {
            return null;
        }
        return this.j.get(i);
    }

    public final void Oooo0o0() {
        this.k = false;
    }

    public final int Oooo0oO() {
        return this.j.size();
    }

    public final void OyIbF7L6XB(C0381OooOOo oooOOo) {
        super.OyIbF7L6XB(oooOOo);
        this.l |= 4;
        for (int i = 0; i < this.j.size(); i++) {
            this.j.get(i).OyIbF7L6XB(oooOOo);
        }
    }

    public final String Wja3o2vx62(String str) {
        String Wja3o2vx62 = super.Wja3o2vx62(str);
        for (int i = 0; i < this.j.size(); i++) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(Wja3o2vx62, "\n");
            OooOO0o.append(this.j.get(i).Wja3o2vx62(str + "  "));
            Wja3o2vx62 = OooOO0o.toString();
        }
        return Wja3o2vx62;
    }

    public final void cWbN6pumKk(ViewGroup viewGroup, C0395Oooo00o oooo00o, C0395Oooo00o oooo00o2, ArrayList arrayList, ArrayList arrayList2) {
        long OooOOoo = OooOOoo();
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            C0387OooOoO oooOoO = this.j.get(i);
            if (OooOOoo > 0 && (this.k || i == 0)) {
                long OooOOoo2 = oooOoO.OooOOoo();
                if (OooOOoo2 > 0) {
                    oooOoO.OooOOO(OooOOoo2 + OooOOoo);
                } else {
                    oooOoO.OooOOO(OooOOoo);
                }
            }
            oooOoO.cWbN6pumKk(viewGroup, oooo00o, oooo00o2, arrayList, arrayList2);
        }
    }
}
