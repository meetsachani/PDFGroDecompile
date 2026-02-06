package oOOO0O0O.OooOooO;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C0488HISPj7KHQ7 implements C0495OooO0oo {
    private C0494OooO0oO mCallback;
    private int mId;
    private int mItemLayoutRes;
    private int mMenuLayoutRes;
    public C0500cWbN6pumKk o0000OO;
    public Context o0000OO0;
    public final Context o0000OOO;
    public final LayoutInflater o0000OOo;

    public C0488HISPj7KHQ7(Context context, int i, int i2) {
        this.o0000OOO = context;
        this.o0000OOo = LayoutInflater.from(context);
        this.mMenuLayoutRes = i;
        this.mItemLayoutRes = i2;
    }

    public void HISPj7KHQ7(C0500cWbN6pumKk cwbn6pumkk, boolean z) {
        C0494OooO0oO oooO0oO = this.mCallback;
        if (oooO0oO != null) {
            oooO0oO.HISPj7KHQ7(cwbn6pumkk, z);
        }
    }

    public void cWbN6pumKk(ViewGroup viewGroup) {
        C2371HISPj7KHQ7.OooOOo(this.o0000OOo.inflate(this.mMenuLayoutRes, viewGroup, false));
        throw null;
    }

    public void eyd3OXAZgV(C0496OyIbF7L6XB oyIbF7L6XB, View view) {
        C2371HISPj7KHQ7.OooOOo(this.o0000OOo.inflate(this.mItemLayoutRes, (ViewGroup) null, false));
        throw null;
    }
}
