package oOOO0O0O.o0OoOOoO;

import androidx.fragment.app.Fragment;
import com.google.android.material.datepicker.OooO00o;
import java.util.Iterator;

/* renamed from: oOOO0O0O.o0OoOOoO.OooO0OO  reason: case insensitive filesystem */
public final class C5068OooO0OO {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Fragment Wja3o2vx62;

    public /* synthetic */ C5068OooO0OO(Fragment fragment, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = fragment;
    }

    public final void HISPj7KHQ7() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((OooO00o) this.Wja3o2vx62).confirmButton.setEnabled(false);
                return;
            default:
                Iterator it2 = ((C5069OooO0Oo) this.Wja3o2vx62).o0000OO0.iterator();
                while (it2.hasNext()) {
                    ((C5068OooO0OO) it2.next()).HISPj7KHQ7();
                }
                return;
        }
    }

    public final void Wja3o2vx62(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                OooO00o oooO00o = (OooO00o) this.Wja3o2vx62;
                oooO00o.OooO0Oo(oooO00o.OyIbF7L6XB().OooOo0o(oooO00o.getContext()));
                oooO00o.confirmButton.setEnabled(oooO00o.OyIbF7L6XB().o000oOoO());
                return;
            default:
                Iterator it2 = ((C5069OooO0Oo) this.Wja3o2vx62).o0000OO0.iterator();
                while (it2.hasNext()) {
                    ((C5068OooO0OO) it2.next()).Wja3o2vx62(obj);
                }
                return;
        }
    }
}
