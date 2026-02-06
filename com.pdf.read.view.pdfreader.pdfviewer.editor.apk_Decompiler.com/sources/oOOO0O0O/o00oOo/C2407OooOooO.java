package oOOO0O0O.o00OoO;

import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o00OoO.OooOooO  reason: case insensitive filesystem */
public final class C2407OooOooO extends C2412Oooo00O {
    public final /* synthetic */ int o0000oOO;
    public final /* synthetic */ C0372OooOO0o o0000oOo;
    public final /* synthetic */ C2410Oooo0 o0000oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2407OooOooO(C2410Oooo0 oooo0, C0372OooOO0o oooOO0o, int i, int i2, float f, float f2, float f3, float f4, int i3, C0372OooOO0o oooOO0o2) {
        super(oooOO0o, i2, f, f2, f3, f4);
        this.o0000oo0 = oooo0;
        this.o0000oOO = i3;
        this.o0000oOo = oooOO0o2;
    }

    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        if (!this.o0000o) {
            int i = this.o0000oOO;
            C0372OooOO0o oooOO0o = this.o0000oOo;
            C2410Oooo0 oooo0 = this.o0000oo0;
            if (i <= 0) {
                oooo0.SJowARcXwM.HISPj7KHQ7(oooo0.OooO0O0, oooOO0o);
            } else {
                oooo0.HISPj7KHQ7.add(oooOO0o.itemView);
                this.o0000o0 = true;
                if (i > 0) {
                    oooo0.OooO0O0.post(new R7N8DF4OVS(oooo0, (C2412Oooo00O) this, i));
                }
            }
            View view = oooo0.OooO0o0;
            View view2 = oooOO0o.itemView;
            if (view == view2) {
                oooo0.OooO0o(view2);
            }
        }
    }
}
