package oOOO0O0O.OoooO0;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import oOOO0O0O.Oooo.C0572DxDJysLV5r;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.C0747OooO0oo;
import oOOO0O0O.OoooO00.C0749OooOOOo;
import oOOO0O0O.OoooO00.C0754OooOo0O;
import oOOO0O0O.OoooO00.OooO0o;

public final class o0000O00 implements C0749OooOOOo {
    public OooO0o o0000OO;
    public C0744OooO0Oo o0000OO0;
    public final /* synthetic */ Toolbar o0000OOO;

    public o0000O00(Toolbar toolbar) {
        this.o0000OOO = toolbar;
    }

    public final boolean DxDJysLV5r() {
        return false;
    }

    public final boolean OooO00o(OooO0o oooO0o) {
        Toolbar toolbar = this.o0000OOO;
        toolbar.BsUTWEAMAI();
        ViewParent parent = toolbar.o0000OO.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.o0000OO);
            }
            toolbar.addView(toolbar.o0000OO);
        }
        View actionView = oooO0o.getActionView();
        toolbar.o0000OOO = actionView;
        this.o0000OO = oooO0o;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.o0000OOO);
            }
            C0736o0000oo OyIbF7L6XB = Toolbar.OyIbF7L6XB();
            OyIbF7L6XB.HISPj7KHQ7 = (toolbar.o0000OOo & 112) | 8388611;
            OyIbF7L6XB.Wja3o2vx62 = 2;
            toolbar.o0000OOO.setLayoutParams(OyIbF7L6XB);
            toolbar.addView(toolbar.o0000OOO);
        }
        toolbar.OooOOO();
        toolbar.requestLayout();
        oooO0o.OooO0o(true);
        View view = toolbar.o0000OOO;
        if (view instanceof C0572DxDJysLV5r) {
            ((C0747OooO0oo) ((C0572DxDJysLV5r) view)).o0000OO0.onActionViewExpanded();
        }
        toolbar.OooOo0O();
        return true;
    }

    public final boolean OooO0O0(C0754OooOo0O oooOo0O) {
        return false;
    }

    public final void OooO0OO(Context context, C0744OooO0Oo oooO0Oo) {
        OooO0o oooO0o;
        C0744OooO0Oo oooO0Oo2 = this.o0000OO0;
        if (!(oooO0Oo2 == null || (oooO0o = this.o0000OO) == null)) {
            oooO0Oo2.R7N8DF4OVS(oooO0o);
        }
        this.o0000OO0 = oooO0Oo;
    }

    public final Parcelable OyIbF7L6XB() {
        return null;
    }

    public final void SJowARcXwM(Parcelable parcelable) {
    }

    public final void Wja3o2vx62() {
        if (this.o0000OO != null) {
            C0744OooO0Oo oooO0Oo = this.o0000OO0;
            if (oooO0Oo != null) {
                int size = oooO0Oo.size();
                int i = 0;
                while (i < size) {
                    if (this.o0000OO0.getItem(i) != this.o0000OO) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
            cWbN6pumKk(this.o0000OO);
        }
    }

    public final boolean cWbN6pumKk(OooO0o oooO0o) {
        Toolbar toolbar = this.o0000OOO;
        View view = toolbar.o0000OOO;
        if (view instanceof C0572DxDJysLV5r) {
            ((C0747OooO0oo) ((C0572DxDJysLV5r) view)).o0000OO0.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.o0000OOO);
        toolbar.removeView(toolbar.o0000OO);
        toolbar.o0000OOO = null;
        toolbar.HISPj7KHQ7();
        this.o0000OO = null;
        toolbar.requestLayout();
        oooO0o.OooO0o(false);
        toolbar.OooOo0O();
        return true;
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
    }

    public final int getId() {
        return 0;
    }
}
