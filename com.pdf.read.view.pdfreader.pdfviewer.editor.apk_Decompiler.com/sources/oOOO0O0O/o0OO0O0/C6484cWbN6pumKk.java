package oOOO0O0O.o0oo0O0;

import android.view.View;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o0oo0O0O.C6489OooO00o;
import oOOO0O0O.o0oo0O0O.C6492R7N8DF4OVS;
import oOOO0O0O.o0oo0O0O.C6493SJowARcXwM;

/* renamed from: oOOO0O0O.o0oo0O0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6484cWbN6pumKk extends C6493SJowARcXwM {
    public final void OooO00o(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o) {
        C6489OooO00o oooO00o = (C6489OooO00o) r7n8df4ovs;
        View view = oooOO0o.itemView;
        view.setTranslationY(0.0f);
        view.setTranslationX(0.0f);
    }

    public final /* bridge */ /* synthetic */ void OooO0O0(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o) {
        C6489OooO00o oooO00o = (C6489OooO00o) r7n8df4ovs;
    }

    public final void OooO0OO(C6492R7N8DF4OVS r7n8df4ovs) {
        C6489OooO00o oooO00o = (C6489OooO00o) r7n8df4ovs;
        View view = oooO00o.HISPj7KHQ7.itemView;
        int i = oooO00o.DxDJysLV5r - oooO00o.Wja3o2vx62;
        int i2 = oooO00o.BsUTWEAMAI - oooO00o.eyd3OXAZgV;
        if (i != 0) {
            C1550OoooOo0.Wja3o2vx62(view).OooO0Oo(0.0f);
        }
        if (i2 != 0) {
            C1550OoooOo0.Wja3o2vx62(view).OooO0o0(0.0f);
        }
        C1552OoooOoo Wja3o2vx62 = C1550OoooOo0.Wja3o2vx62(view);
        Wja3o2vx62.cWbN6pumKk(this.HISPj7KHQ7.OooO0O0());
        OooO0o(oooO00o, oooO00o.HISPj7KHQ7, Wja3o2vx62);
    }

    public final boolean OooO0oO(C0372OooOO0o oooOO0o, int i, int i2, int i3, int i4) {
        View view = oooOO0o.itemView;
        int translationX = (int) (view.getTranslationX() + ((float) i));
        int translationY = (int) (oooOO0o.itemView.getTranslationY() + ((float) i2));
        OooO0Oo(oooOO0o);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        C6489OooO00o oooO00o = new C6489OooO00o(oooOO0o, translationX, translationY, i3, i4);
        if (i5 == 0 && i6 == 0) {
            OooO0oo(oooOO0o);
            oooO00o.HISPj7KHQ7(oooO00o.HISPj7KHQ7);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX((float) (-i5));
        }
        if (i6 != 0) {
            view.setTranslationY((float) (-i6));
        }
        this.Wja3o2vx62.add(oooO00o);
        return true;
    }

    public final void OyIbF7L6XB(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o) {
        C6489OooO00o oooO00o = (C6489OooO00o) r7n8df4ovs;
        View view = oooOO0o.itemView;
        int i = oooO00o.DxDJysLV5r - oooO00o.Wja3o2vx62;
        int i2 = oooO00o.BsUTWEAMAI - oooO00o.eyd3OXAZgV;
        if (i != 0) {
            C1550OoooOo0.Wja3o2vx62(view).OooO0Oo(0.0f);
        }
        if (i2 != 0) {
            C1550OoooOo0.Wja3o2vx62(view).OooO0o0(0.0f);
        }
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (i2 != 0) {
            view.setTranslationY(0.0f);
        }
    }
}
