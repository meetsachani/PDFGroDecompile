package oOOO0O0O.o0OoO0o0;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000Oooo.C1555OooooO0;
import oOOO0O0O.o000Oooo.C1556OooooOO;
import oOOO0O0O.o000Oooo.C1574ooOO;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoO0o0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5018OyIbF7L6XB extends C1556OooooOO {
    private int startTranslationY;
    private int startY;
    private final int[] tmpLocation = new int[2];
    private final View view;

    public C5018OyIbF7L6XB(View view2) {
        super(0);
        this.view = view2;
    }

    public final C1555OooooO0 BsUTWEAMAI(C1574ooOO oooo, C1555OooooO0 oooooO0) {
        this.view.getLocationOnScreen(this.tmpLocation);
        int i = this.startY - this.tmpLocation[1];
        this.startTranslationY = i;
        this.view.setTranslationY((float) i);
        return oooooO0;
    }

    public final oo0o0Oo DxDJysLV5r(oo0o0Oo oo0o0oo, List list) {
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C1574ooOO oooo = (C1574ooOO) it2.next();
            if ((oooo.eyd3OXAZgV() & 8) != 0) {
                int i = this.startTranslationY;
                this.view.setTranslationY((float) C5010HISPj7KHQ7.eyd3OXAZgV(oooo.Wja3o2vx62(), i, 0));
                break;
            }
        }
        return oo0o0oo;
    }

    public final void Wja3o2vx62(C1574ooOO oooo) {
        this.view.setTranslationY(0.0f);
    }

    public final void eyd3OXAZgV(C1574ooOO oooo) {
        this.view.getLocationOnScreen(this.tmpLocation);
        this.startY = this.tmpLocation[1];
    }
}
