package oOOO0O0O.Oooo0o0;

import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.Oooo.C0571BsUTWEAMAI;

/* renamed from: oOOO0O0O.Oooo0o0.OooOo0  reason: case insensitive filesystem */
public final class C0628OooOo0 extends ContentFrameLayout {
    public final /* synthetic */ OooOo o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0628OooOo0(OooOo oooOo, C0571BsUTWEAMAI bsUTWEAMAI) {
        super(bsUTWEAMAI, (AttributeSet) null);
        this.o0000OO0 = oooOo;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.o0000OO0.OooOooO(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (x < -5 || y < -5 || x > getWidth() + 5 || y > getHeight() + 5) {
                OooOo oooOo = this.o0000OO0;
                oooOo.OooOoOO(oooOo.Oooo0(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(Wja3o2vx62.OooOoo0(getContext(), i));
    }
}
