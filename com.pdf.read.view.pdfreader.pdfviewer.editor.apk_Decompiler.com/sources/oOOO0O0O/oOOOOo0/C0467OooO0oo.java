package oOOO0O0O.OooOoO0;

import android.view.KeyEvent;
import android.view.MotionEvent;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;
import oOOO0O0O.OooOoo.C0480DxDJysLV5r;
import oOOO0O0O.OooOooo.C0530OooOooo;

/* renamed from: oOOO0O0O.OooOoO0.OooO0oo  reason: case insensitive filesystem */
public final class C0467OooO0oo extends C0530OooOooo {
    public final /* synthetic */ OooOO0O o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0467OooO0oo(OooOO0O oooOO0O, C0480DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
        this.o0000OO0 = oooOO0O;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.o0000OO0.OooOOO0(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                OooOO0O oooOO0O = this.o0000OO0;
                oooOO0O.OooOO0(oooOO0O.OooOOo0(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(C0460HISPj7KHQ7.Wja3o2vx62(getContext(), i));
    }
}
