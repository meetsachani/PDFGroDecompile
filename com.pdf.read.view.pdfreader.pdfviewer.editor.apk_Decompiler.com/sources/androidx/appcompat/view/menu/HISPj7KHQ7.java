package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.C0749OooOOOo;
import oOOO0O0O.OoooO00.C0750OooOOo;
import oOOO0O0O.OoooO00.C0751OooOOo0;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.OoooO00.OooOOOO;

public abstract class HISPj7KHQ7 implements C0749OooOOOo {
    private OooOOOO mCallback;
    private int mId;
    private int mItemLayoutRes = R.layout.abc_action_menu_item_layout;
    private int mMenuLayoutRes = R.layout.abc_action_menu_layout;
    public Context o0000OO;
    public final Context o0000OO0;
    public C0744OooO0Oo o0000OOO;
    public final LayoutInflater o0000OOo;
    public C0750OooOOo o0000Oo0;

    public HISPj7KHQ7(Context context) {
        this.o0000OO0 = context;
        this.o0000OOo = LayoutInflater.from(context);
    }

    public final OooOOOO BsUTWEAMAI() {
        return this.mCallback;
    }

    public abstract void HISPj7KHQ7(OooO0o oooO0o, C0751OooOOo0 oooOOo0);

    public final boolean OooO00o(OooO0o oooO0o) {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean OooO0O0(oOOO0O0O.OoooO00.C0754OooOo0O r2) {
        /*
            r1 = this;
            oOOO0O0O.OoooO00.OooOOOO r0 = r1.mCallback
            if (r0 == 0) goto L_0x000e
            if (r2 == 0) goto L_0x0007
            goto L_0x0009
        L_0x0007:
            oOOO0O0O.OoooO00.OooO0Oo r2 = r1.o0000OOO
        L_0x0009:
            boolean r2 = r0.BsUTWEAMAI(r2)
            return r2
        L_0x000e:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.HISPj7KHQ7.OooO0O0(oOOO0O0O.OoooO00.OooOo0O):boolean");
    }

    public View OooO0Oo(OooO0o oooO0o, View view, ViewGroup viewGroup) {
        C0751OooOOo0 oooOOo0;
        if (view instanceof C0751OooOOo0) {
            oooOOo0 = (C0751OooOOo0) view;
        } else {
            oooOOo0 = (C0751OooOOo0) this.o0000OOo.inflate(this.mItemLayoutRes, viewGroup, false);
        }
        HISPj7KHQ7(oooO0o, oooOOo0);
        return (View) oooOOo0;
    }

    public final void OooO0o() {
        this.mId = R.id.action_menu_presenter;
    }

    public C0750OooOOo OooO0o0(ViewGroup viewGroup) {
        if (this.o0000Oo0 == null) {
            C0750OooOOo oooOOo = (C0750OooOOo) this.o0000OOo.inflate(this.mMenuLayoutRes, viewGroup, false);
            this.o0000Oo0 = oooOOo;
            oooOOo.Wja3o2vx62(this.o0000OOO);
            Wja3o2vx62();
        }
        return this.o0000Oo0;
    }

    public final void R7N8DF4OVS(OooOOOO oooOOOO) {
        this.mCallback = oooOOOO;
    }

    public final boolean cWbN6pumKk(OooO0o oooO0o) {
        return false;
    }

    public void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        OooOOOO oooOOOO = this.mCallback;
        if (oooOOOO != null) {
            oooOOOO.eyd3OXAZgV(oooO0Oo, z);
        }
    }

    public final int getId() {
        return this.mId;
    }
}
