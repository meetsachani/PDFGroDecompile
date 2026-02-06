package oOOO0O0O.Oooo0o0;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import oOOO0O0O.OooOoO0.C0462DxDJysLV5r;
import oOOO0O0O.OoooO00.SJowARcXwM;

/* renamed from: oOOO0O0O.Oooo0o0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C0650cWbN6pumKk {
    private final C0617DxDJysLV5r P;
    private final int mTheme;

    public C0650cWbN6pumKk(Context context) {
        this(context, C0648SJowARcXwM.cWbN6pumKk(0, context));
    }

    public final void BsUTWEAMAI(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        C0617DxDJysLV5r dxDJysLV5r = this.P;
        dxDJysLV5r.OooO0O0 = listAdapter;
        dxDJysLV5r.OooO0OO = onClickListener;
        dxDJysLV5r.OooO0o = i;
        dxDJysLV5r.OooO0o0 = true;
    }

    public final void DxDJysLV5r(DialogInterface.OnKeyListener onKeyListener) {
        this.P.OooO00o = onKeyListener;
    }

    public final void HISPj7KHQ7(SJowARcXwM sJowARcXwM, DialogInterface.OnClickListener onClickListener) {
        C0617DxDJysLV5r dxDJysLV5r = this.P;
        dxDJysLV5r.OooO0O0 = sJowARcXwM;
        dxDJysLV5r.OooO0OO = onClickListener;
    }

    public final void Wja3o2vx62(View view) {
        this.P.BsUTWEAMAI = view;
    }

    public C0648SJowARcXwM create() {
        C0648SJowARcXwM sJowARcXwM = new C0648SJowARcXwM((ContextThemeWrapper) this.P.HISPj7KHQ7, this.mTheme);
        C0617DxDJysLV5r dxDJysLV5r = this.P;
        View view = dxDJysLV5r.BsUTWEAMAI;
        C0647R7N8DF4OVS r7n8df4ovs = sJowARcXwM.o0000OO0;
        if (view != null) {
            r7n8df4ovs.BsUTWEAMAI(view);
        } else {
            CharSequence charSequence = dxDJysLV5r.DxDJysLV5r;
            if (charSequence != null) {
                r7n8df4ovs.SJowARcXwM(charSequence);
            }
            Drawable drawable = dxDJysLV5r.eyd3OXAZgV;
            if (drawable != null) {
                r7n8df4ovs.R7N8DF4OVS(drawable);
            }
        }
        dxDJysLV5r.getClass();
        CharSequence charSequence2 = dxDJysLV5r.R7N8DF4OVS;
        if (charSequence2 != null) {
            r7n8df4ovs.DxDJysLV5r(-1, charSequence2, dxDJysLV5r.cWbN6pumKk);
        }
        CharSequence charSequence3 = dxDJysLV5r.SJowARcXwM;
        if (charSequence3 != null) {
            r7n8df4ovs.DxDJysLV5r(-2, charSequence3, dxDJysLV5r.OyIbF7L6XB);
        }
        if (dxDJysLV5r.OooO0O0 != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) dxDJysLV5r.Wja3o2vx62.inflate(r7n8df4ovs.OooO0OO, (ViewGroup) null);
            int i = dxDJysLV5r.OooO0o0 ? r7n8df4ovs.OooO0Oo : r7n8df4ovs.OooO0o0;
            ListAdapter listAdapter = dxDJysLV5r.OooO0O0;
            if (listAdapter == null) {
                listAdapter = new C0462DxDJysLV5r(dxDJysLV5r.HISPj7KHQ7, i, 16908308, (Object[]) null, 1);
            }
            r7n8df4ovs.OooO00o = listAdapter;
            r7n8df4ovs.OooO0O0 = dxDJysLV5r.OooO0o;
            if (dxDJysLV5r.OooO0OO != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0651eyd3OXAZgV(dxDJysLV5r, r7n8df4ovs));
            }
            if (dxDJysLV5r.OooO0o0) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            r7n8df4ovs.Wja3o2vx62 = alertController$RecycleListView;
        }
        View view2 = dxDJysLV5r.OooO0Oo;
        if (view2 != null) {
            r7n8df4ovs.OyIbF7L6XB(view2);
        }
        this.P.getClass();
        sJowARcXwM.setCancelable(true);
        this.P.getClass();
        sJowARcXwM.setCanceledOnTouchOutside(true);
        this.P.getClass();
        sJowARcXwM.setOnCancelListener((DialogInterface.OnCancelListener) null);
        this.P.getClass();
        sJowARcXwM.setOnDismissListener((DialogInterface.OnDismissListener) null);
        DialogInterface.OnKeyListener onKeyListener = this.P.OooO00o;
        if (onKeyListener != null) {
            sJowARcXwM.setOnKeyListener(onKeyListener);
        }
        return sJowARcXwM;
    }

    public final void eyd3OXAZgV(Drawable drawable) {
        this.P.eyd3OXAZgV = drawable;
    }

    public Context getContext() {
        return this.P.HISPj7KHQ7;
    }

    public C0650cWbN6pumKk setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        C0617DxDJysLV5r dxDJysLV5r = this.P;
        dxDJysLV5r.SJowARcXwM = dxDJysLV5r.HISPj7KHQ7.getText(i);
        this.P.OyIbF7L6XB = onClickListener;
        return this;
    }

    public C0650cWbN6pumKk setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        C0617DxDJysLV5r dxDJysLV5r = this.P;
        dxDJysLV5r.R7N8DF4OVS = dxDJysLV5r.HISPj7KHQ7.getText(i);
        this.P.cWbN6pumKk = onClickListener;
        return this;
    }

    public C0650cWbN6pumKk setTitle(CharSequence charSequence) {
        this.P.DxDJysLV5r = charSequence;
        return this;
    }

    public C0650cWbN6pumKk setView(View view) {
        this.P.OooO0Oo = view;
        return this;
    }

    public C0650cWbN6pumKk(Context context, int i) {
        this.P = new C0617DxDJysLV5r(new ContextThemeWrapper(context, C0648SJowARcXwM.cWbN6pumKk(i, context)));
        this.mTheme = i;
    }
}
