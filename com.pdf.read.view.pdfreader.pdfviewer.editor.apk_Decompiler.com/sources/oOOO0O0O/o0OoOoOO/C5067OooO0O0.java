package oOOO0O0O.o0OoOOoO;

import android.view.View;
import com.google.android.material.datepicker.OooO00o;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoOOoO.OooO0O0  reason: case insensitive filesystem */
public final class C5067OooO0O0 implements View.OnClickListener {
    public final /* synthetic */ OooO00o o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5067OooO0O0(OooO00o oooO00o, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO00o;
    }

    public final void onClick(View view) {
        switch (this.o0000OO0) {
            case 0:
                OooO00o oooO00o = this.o0000OO;
                Iterator it2 = oooO00o.onPositiveButtonClickListeners.iterator();
                if (!it2.hasNext()) {
                    oooO00o.dismiss();
                    return;
                }
                C2371HISPj7KHQ7.OooOo00(it2.next());
                oooO00o.OyIbF7L6XB().getClass();
                throw null;
            default:
                OooO00o oooO00o2 = this.o0000OO;
                Iterator it3 = oooO00o2.onNegativeButtonClickListeners.iterator();
                while (it3.hasNext()) {
                    ((View.OnClickListener) it3.next()).onClick(view);
                }
                oooO00o2.dismiss();
                return;
        }
    }
}
