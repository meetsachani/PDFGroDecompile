package oOOO0O0O.o0OoOooO;

import android.view.View;
import oOOO0O0O.o0OoOO0o.C5038eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OoOooO.OooOOo  reason: case insensitive filesystem */
public final class C5161OooOOo extends C5160OooOOOo {
    public C5161OooOOo(View view) {
        DxDJysLV5r(view);
    }

    private void DxDJysLV5r(View view) {
        view.setOutlineProvider(new C5038eyd3OXAZgV(this, 2));
    }

    public final void HISPj7KHQ7(View view) {
        view.setClipToOutline(!this.HISPj7KHQ7);
        if (this.HISPj7KHQ7) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    public final boolean Wja3o2vx62() {
        return this.HISPj7KHQ7;
    }
}
