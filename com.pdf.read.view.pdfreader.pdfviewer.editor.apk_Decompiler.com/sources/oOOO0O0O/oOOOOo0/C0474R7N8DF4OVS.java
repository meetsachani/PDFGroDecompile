package oOOO0O0O.OooOoO0;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import com.artifex.sonui.editor.SOEditText;
import oOOO0O0O.OooOooO.C0487DxDJysLV5r;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOoO0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C0474R7N8DF4OVS {
    private final C0475Wja3o2vx62 P;
    private final int mTheme;

    public C0474R7N8DF4OVS(Context context) {
        int BsUTWEAMAI = C0476cWbN6pumKk.BsUTWEAMAI(0, context);
        this.P = new C0475Wja3o2vx62(new ContextThemeWrapper(context, C0476cWbN6pumKk.BsUTWEAMAI(BsUTWEAMAI, context)));
        this.mTheme = BsUTWEAMAI;
    }

    public final void BsUTWEAMAI(Drawable drawable) {
        this.P.DxDJysLV5r = drawable;
    }

    public final void DxDJysLV5r(View view) {
        this.P.eyd3OXAZgV = view;
    }

    public final C0476cWbN6pumKk HISPj7KHQ7() {
        C0476cWbN6pumKk cwbn6pumkk = new C0476cWbN6pumKk((ContextThemeWrapper) this.P.Wja3o2vx62, this.mTheme);
        C0475Wja3o2vx62 wja3o2vx62 = this.P;
        View view = wja3o2vx62.eyd3OXAZgV;
        C0461BsUTWEAMAI bsUTWEAMAI = cwbn6pumkk.o0000OO0;
        if (view != null) {
            bsUTWEAMAI.BsUTWEAMAI(view);
        } else {
            CharSequence charSequence = wja3o2vx62.OooO0Oo;
            if (charSequence != null) {
                bsUTWEAMAI.SJowARcXwM(charSequence);
            }
            Drawable drawable = wja3o2vx62.DxDJysLV5r;
            if (drawable != null) {
                bsUTWEAMAI.R7N8DF4OVS(drawable);
            }
        }
        CharSequence charSequence2 = wja3o2vx62.R7N8DF4OVS;
        if (charSequence2 != null) {
            bsUTWEAMAI.cWbN6pumKk(charSequence2);
        }
        CharSequence charSequence3 = wja3o2vx62.OooO0OO;
        if (charSequence3 != null) {
            bsUTWEAMAI.DxDJysLV5r(-1, charSequence3, wja3o2vx62.OooO0O0);
        }
        CharSequence charSequence4 = wja3o2vx62.SJowARcXwM;
        if (charSequence4 != null) {
            bsUTWEAMAI.DxDJysLV5r(-2, charSequence4, wja3o2vx62.cWbN6pumKk);
        }
        if (wja3o2vx62.HISPj7KHQ7 != null) {
            C2371HISPj7KHQ7.OooOOo(wja3o2vx62.BsUTWEAMAI.inflate(bsUTWEAMAI.cWbN6pumKk, (ViewGroup) null));
            if (wja3o2vx62.HISPj7KHQ7 == null) {
                new C0462DxDJysLV5r(wja3o2vx62.Wja3o2vx62, bsUTWEAMAI.R7N8DF4OVS, 16908308, (Object[]) null, 0);
            }
            if (wja3o2vx62.OyIbF7L6XB != null) {
                throw null;
            }
        }
        View view2 = wja3o2vx62.OooO0o0;
        if (view2 != null) {
            bsUTWEAMAI.OyIbF7L6XB((SOEditText) view2);
        }
        this.P.getClass();
        cwbn6pumkk.setCancelable(true);
        this.P.getClass();
        cwbn6pumkk.setCanceledOnTouchOutside(true);
        this.P.getClass();
        cwbn6pumkk.setOnCancelListener((DialogInterface.OnCancelListener) null);
        this.P.getClass();
        cwbn6pumkk.setOnDismissListener((DialogInterface.OnDismissListener) null);
        DialogInterface.OnKeyListener onKeyListener = this.P.OooO00o;
        if (onKeyListener != null) {
            cwbn6pumkk.setOnKeyListener(onKeyListener);
        }
        return cwbn6pumkk;
    }

    public final void OooO00o(CharSequence charSequence) {
        this.P.OooO0Oo = charSequence;
    }

    public final void OooO0O0(SOEditText sOEditText) {
        this.P.OooO0o0 = sOEditText;
    }

    public final void OyIbF7L6XB(String str, DialogInterface.OnClickListener onClickListener) {
        C0475Wja3o2vx62 wja3o2vx62 = this.P;
        wja3o2vx62.OooO0OO = str;
        wja3o2vx62.OooO0O0 = onClickListener;
    }

    public final void R7N8DF4OVS(String str) {
        this.P.R7N8DF4OVS = str;
    }

    public final void SJowARcXwM(DialogInterface.OnKeyListener onKeyListener) {
        this.P.OooO00o = onKeyListener;
    }

    public final Context Wja3o2vx62() {
        return this.P.Wja3o2vx62;
    }

    public final void cWbN6pumKk(String str, DialogInterface.OnClickListener onClickListener) {
        C0475Wja3o2vx62 wja3o2vx62 = this.P;
        wja3o2vx62.SJowARcXwM = str;
        wja3o2vx62.cWbN6pumKk = onClickListener;
    }

    public final void eyd3OXAZgV(C0487DxDJysLV5r dxDJysLV5r, DialogInterface.OnClickListener onClickListener) {
        C0475Wja3o2vx62 wja3o2vx62 = this.P;
        wja3o2vx62.HISPj7KHQ7 = dxDJysLV5r;
        wja3o2vx62.OyIbF7L6XB = onClickListener;
    }
}
