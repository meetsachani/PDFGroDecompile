package oOOO0O0O.OooooOo;

import android.os.Build;
import android.view.View;
import java.util.List;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.C1555OooooO0;
import oOOO0O0O.o000Oooo.C1556OooooOO;
import oOOO0O0O.o000Oooo.C1574ooOO;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooOOoo  reason: case insensitive filesystem */
public final class C0965OooOOoo extends C1556OooooOO implements Runnable, C1526OooOo0o, View.OnAttachStateChangeListener {
    private final C0990OoooO00 composeInsets;
    private boolean prepared;
    private oo0o0Oo savedInsets;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0965OooOOoo(C0990OoooO00 ooooO00) {
        super(ooooO00.DxDJysLV5r() ^ true ? 1 : 0);
        C8255OooO0o0.OooOOO0(ooooO00, "composeInsets");
        this.composeInsets = ooooO00;
    }

    public final C1555OooooO0 BsUTWEAMAI(C1574ooOO oooo, C1555OooooO0 oooooO0) {
        this.prepared = false;
        return oooooO0;
    }

    public final oo0o0Oo DxDJysLV5r(oo0o0Oo oo0o0oo, List list) {
        C8255OooO0o0.OooOOO0(oo0o0oo, "insets");
        C8255OooO0o0.OooOOO0(list, "runningAnimations");
        this.composeInsets.OooO0oo(oo0o0oo, 0);
        if (!this.composeInsets.DxDJysLV5r()) {
            return oo0o0oo;
        }
        oo0o0Oo oo0o0oo2 = oo0o0Oo.HISPj7KHQ7;
        C8255OooO0o0.OooOO0o(oo0o0oo2, "CONSUMED");
        return oo0o0oo2;
    }

    public final oo0o0Oo OooO0o(View view, oo0o0Oo oo0o0oo) {
        C8255OooO0o0.OooOOO0(view, "view");
        if (this.prepared) {
            this.savedInsets = oo0o0oo;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
            return oo0o0oo;
        }
        this.composeInsets.OooO0oo(oo0o0oo, 0);
        if (!this.composeInsets.DxDJysLV5r()) {
            return oo0o0oo;
        }
        oo0o0Oo oo0o0oo2 = oo0o0Oo.HISPj7KHQ7;
        C8255OooO0o0.OooOO0o(oo0o0oo2, "CONSUMED");
        return oo0o0oo2;
    }

    public final void Wja3o2vx62(C1574ooOO oooo) {
        this.prepared = false;
        oo0o0Oo oo0o0oo = this.savedInsets;
        if (!(oooo.HISPj7KHQ7() == 0 || oo0o0oo == null)) {
            this.composeInsets.OooO0oo(oo0o0oo, oooo.eyd3OXAZgV());
        }
        this.savedInsets = null;
    }

    public final void eyd3OXAZgV(C1574ooOO oooo) {
        this.prepared = true;
    }

    public final void onViewAttachedToWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        view.requestApplyInsets();
    }

    public final void onViewDetachedFromWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
    }

    public final void run() {
        if (this.prepared) {
            this.prepared = false;
            oo0o0Oo oo0o0oo = this.savedInsets;
            if (oo0o0oo != null) {
                this.composeInsets.OooO0oo(oo0o0oo, 0);
                this.savedInsets = null;
            }
        }
    }
}
