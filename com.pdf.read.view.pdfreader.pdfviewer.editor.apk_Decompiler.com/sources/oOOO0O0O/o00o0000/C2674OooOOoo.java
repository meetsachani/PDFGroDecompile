package oOOO0O0O.o00o0000;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0000.OooOOoo  reason: case insensitive filesystem */
public class C2674OooOOoo extends OooOOO {
    private static final int FLAG_CHANGE_EPICENTER = 8;
    private static final int FLAG_CHANGE_INTERPOLATOR = 1;
    private static final int FLAG_CHANGE_PATH_MOTION = 4;
    private static final int FLAG_CHANGE_PROPAGATION = 2;
    private int mChangeFlags = 0;
    private boolean mPlayTogether = true;
    public boolean o0000o = false;
    public ArrayList o0000o0O = new ArrayList();
    public int o0000o0o;

    public final void DxDJysLV5r(C2676OooOo0O oooOo0O) {
        if (OooOOo0(oooOo0O.Wja3o2vx62)) {
            Iterator it2 = this.o0000o0O.iterator();
            while (it2.hasNext()) {
                OooOOO oooOOO = (OooOOO) it2.next();
                if (oooOOO.OooOOo0(oooOo0O.Wja3o2vx62)) {
                    oooOOO.DxDJysLV5r(oooOo0O);
                    oooOo0O.eyd3OXAZgV.add(oooOOO);
                }
            }
        }
    }

    /* renamed from: OooO00o */
    public final OooOOO clone() {
        C2674OooOOoo oooOOoo = (C2674OooOOoo) super.clone();
        oooOOoo.o0000o0O = new ArrayList();
        int size = this.o0000o0O.size();
        for (int i = 0; i < size; i++) {
            OooOOO OooO00o = ((OooOOO) this.o0000o0O.get(i)).clone();
            oooOOoo.o0000o0O.add(OooO00o);
            OooO00o.o0000OOo = oooOOoo;
        }
        return oooOOoo;
    }

    public final void OooO0OO(ViewGroup viewGroup, C2677OooOo0o oooOo0o, C2677OooOo0o oooOo0o2, ArrayList arrayList, ArrayList arrayList2) {
        long OooOO0O = OooOO0O();
        int size = this.o0000o0O.size();
        for (int i = 0; i < size; i++) {
            OooOOO oooOOO = (OooOOO) this.o0000o0O.get(i);
            if (OooOO0O > 0 && (this.mPlayTogether || i == 0)) {
                long OooOO0O2 = oooOOO.OooOO0O();
                if (OooOO0O2 > 0) {
                    oooOOO.OooOooo(OooOO0O2 + OooOO0O);
                } else {
                    oooOOO.OooOooo(OooOO0O);
                }
            }
            oooOOO.OooO0OO(viewGroup, oooOo0o, oooOo0o2, arrayList, arrayList2);
        }
    }

    public final void OooOo(View view) {
        super.OooOo(view);
        int size = this.o0000o0O.size();
        for (int i = 0; i < size; i++) {
            ((OooOOO) this.o0000o0O.get(i)).OooOo(view);
        }
    }

    public final void OooOo00(View view) {
        super.OooOo00(view);
        int size = this.o0000o0O.size();
        for (int i = 0; i < size; i++) {
            ((OooOOO) this.o0000o0O.get(i)).OooOo00(view);
        }
    }

    public final OooOOO OooOo0O(C2670OooOO0o oooOO0o) {
        super.OooOo0O(oooOO0o);
        return this;
    }

    public final void OooOo0o(View view) {
        for (int i = 0; i < this.o0000o0O.size(); i++) {
            ((OooOOO) this.o0000o0O.get(i)).OooOo0o(view);
        }
        this.o0000OOO.remove(view);
    }

    public final void OooOoO(long j) {
        ArrayList arrayList;
        this.o0000OO0 = j;
        if (j >= 0 && (arrayList = this.o0000o0O) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((OooOOO) this.o0000o0O.get(i)).OooOoO(j);
            }
        }
    }

    public final void OooOoO0() {
        if (this.o0000o0O.isEmpty()) {
            Oooo00o();
            OooO0Oo();
            return;
        }
        C2672OooOOo oooOOo = new C2672OooOOo();
        oooOOo.o0000OO = this;
        Iterator it2 = this.o0000o0O.iterator();
        while (it2.hasNext()) {
            ((OooOOO) it2.next()).HISPj7KHQ7(oooOOo);
        }
        this.o0000o0o = this.o0000o0O.size();
        if (!this.mPlayTogether) {
            for (int i = 1; i < this.o0000o0O.size(); i++) {
                ((OooOOO) this.o0000o0O.get(i - 1)).HISPj7KHQ7(new C2672OooOOo((OooOOO) this.o0000o0O.get(i)));
            }
            OooOOO oooOOO = (OooOOO) this.o0000o0O.get(0);
            if (oooOOO != null) {
                oooOOO.OooOoO0();
                return;
            }
            return;
        }
        Iterator it3 = this.o0000o0O.iterator();
        while (it3.hasNext()) {
            ((OooOOO) it3.next()).OooOoO0();
        }
    }

    public final void OooOoOO(OooOO0O oooOO0O) {
        super.OooOoOO(oooOO0O);
        this.mChangeFlags |= 8;
        int size = this.o0000o0O.size();
        for (int i = 0; i < size; i++) {
            ((OooOOO) this.o0000o0O.get(i)).OooOoOO(oooOO0O);
        }
    }

    public final void OooOoo(C2668OooO0oO oooO0oO) {
        super.OooOoo(oooO0oO);
        this.mChangeFlags |= 4;
        if (this.o0000o0O != null) {
            for (int i = 0; i < this.o0000o0O.size(); i++) {
                ((OooOOO) this.o0000o0O.get(i)).OooOoo(oooO0oO);
            }
        }
    }

    public final void OooOoo0(TimeInterpolator timeInterpolator) {
        this.mChangeFlags |= 1;
        ArrayList arrayList = this.o0000o0O;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((OooOOO) this.o0000o0O.get(i)).OooOoo0(timeInterpolator);
            }
        }
        super.OooOoo0(timeInterpolator);
    }

    public final void OooOooO() {
        this.mChangeFlags |= 2;
        int size = this.o0000o0O.size();
        for (int i = 0; i < size; i++) {
            ((OooOOO) this.o0000o0O.get(i)).OooOooO();
        }
    }

    public final String Oooo0(String str) {
        String Oooo0 = super.Oooo0(str);
        for (int i = 0; i < this.o0000o0O.size(); i++) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(Oooo0, "\n");
            OooOO0o.append(((OooOOO) this.o0000o0O.get(i)).Oooo0(str + "  "));
            Oooo0 = OooOO0o.toString();
        }
        return Oooo0;
    }

    public final void Oooo0O0(OooOOO oooOOO) {
        this.o0000o0O.add(oooOOO);
        oooOOO.o0000OOo = this;
        long j = this.o0000OO0;
        if (j >= 0) {
            oooOOO.OooOoO(j);
        }
        if ((this.mChangeFlags & 1) != 0) {
            oooOOO.OooOoo0(OooO0o());
        }
        if ((this.mChangeFlags & 2) != 0) {
            oooOOO.OooOooO();
        }
        if ((this.mChangeFlags & 4) != 0) {
            oooOOO.OooOoo(OooO0oo());
        }
        if ((this.mChangeFlags & 8) != 0) {
            oooOOO.OooOoOO(OooO0o0());
        }
    }

    public final void Oooo0OO() {
        this.mPlayTogether = false;
    }

    public final void R7N8DF4OVS(C2676OooOo0O oooOo0O) {
        int size = this.o0000o0O.size();
        for (int i = 0; i < size; i++) {
            ((OooOOO) this.o0000o0O.get(i)).R7N8DF4OVS(oooOo0O);
        }
    }

    public final void Wja3o2vx62(View view) {
        for (int i = 0; i < this.o0000o0O.size(); i++) {
            ((OooOOO) this.o0000o0O.get(i)).Wja3o2vx62(view);
        }
        this.o0000OOO.add(view);
    }

    public final void cWbN6pumKk(C2676OooOo0O oooOo0O) {
        if (OooOOo0(oooOo0O.Wja3o2vx62)) {
            Iterator it2 = this.o0000o0O.iterator();
            while (it2.hasNext()) {
                OooOOO oooOOO = (OooOOO) it2.next();
                if (oooOOO.OooOOo0(oooOo0O.Wja3o2vx62)) {
                    oooOOO.cWbN6pumKk(oooOo0O);
                    oooOo0O.eyd3OXAZgV.add(oooOOO);
                }
            }
        }
    }

    public final void cancel() {
        super.cancel();
        int size = this.o0000o0O.size();
        for (int i = 0; i < size; i++) {
            ((OooOOO) this.o0000o0O.get(i)).cancel();
        }
    }
}
