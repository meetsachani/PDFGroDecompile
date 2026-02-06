package oOOO0O0O.OoooO0;

import android.view.View;
import oOOO0O0O.o000Oooo.C1553Ooooo00;

/* renamed from: oOOO0O0O.OoooO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0662HISPj7KHQ7 implements C1553Ooooo00 {
    public int HISPj7KHQ7;
    public final /* synthetic */ C0725Wja3o2vx62 Wja3o2vx62;
    private boolean mCanceled = false;

    public C0662HISPj7KHQ7(C0725Wja3o2vx62 wja3o2vx62) {
        this.Wja3o2vx62 = wja3o2vx62;
    }

    public final void HISPj7KHQ7() {
        C0662HISPj7KHQ7.super.setVisibility(0);
        this.mCanceled = false;
    }

    public final void Wja3o2vx62() {
        this.mCanceled = true;
    }

    public final void eyd3OXAZgV(View view) {
        if (!this.mCanceled) {
            C0725Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
            wja3o2vx62.o0000Oo = null;
            C0662HISPj7KHQ7.super.setVisibility(this.HISPj7KHQ7);
        }
    }
}
